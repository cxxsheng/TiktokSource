package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.LandscapeCameraLinkRoomDialog;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitVerticalMultiCameraLinkRoomDialog;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.util.VSCameraApi;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07JK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07JK implements InterfaceC1876007Gh, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1876007Gh
    public final MultiCameraLinkedRoomContext LIZJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new MultiCameraLinkedRoomContext(dataCenter);
    }

    @Override // X.InterfaceC1876007Gh
    public final Observable<C941030aUE<C262810ABo>> LIZIZ(long j, long j2) {
        return ((VSCameraApi) AnonymousClass0701.LJIILIIL().getService(VSCameraApi.class)).getCameraInfo(j, j2);
    }

    @Override // X.InterfaceC1876007Gh
    public final void LIZ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        boolean zLIZLLL = DataCenterExtensionsKt.LIZLLL(dataCenter, true);
        if (!PadConfigUtils.LIZJ() && !zLIZLLL) {
            LandscapeCameraLinkRoomDialog.Companion.getClass();
            if (context instanceof FragmentActivity) {
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (supportFragmentManager.findFragmentByTag("MatchRoomMultiCameraDialog") instanceof LandscapeCameraLinkRoomDialog) {
                    Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MatchRoomMultiCameraDialog");
                    Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.LandscapeCameraLinkRoomDialog");
                    LandscapeCameraLinkRoomDialog landscapeCameraLinkRoomDialog = (LandscapeCameraLinkRoomDialog) fragmentFindFragmentByTag;
                    landscapeCameraLinkRoomDialog.setMContext(context);
                    landscapeCameraLinkRoomDialog.setMDataCenter(dataCenter);
                    landscapeCameraLinkRoomDialog.showNow(supportFragmentManager, "MatchRoomMultiCameraDialog");
                    return;
                }
                LandscapeCameraLinkRoomDialog landscapeCameraLinkRoomDialog2 = new LandscapeCameraLinkRoomDialog();
                landscapeCameraLinkRoomDialog2.setMContext(context);
                landscapeCameraLinkRoomDialog2.setMDataCenter(dataCenter);
                landscapeCameraLinkRoomDialog2.showNow(supportFragmentManager, "MatchRoomMultiCameraDialog");
                return;
            }
            return;
        }
        PortraitVerticalMultiCameraLinkRoomDialog.Companion.getClass();
        C07JN.LIZ(context, dataCenter);
    }
}

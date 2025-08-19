package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitVerticalMultiCameraLinkRoomDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07JN, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07JN {
    @JvmStatic
    public static void LIZ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("PadMatchRoomMultiCameraDialog") instanceof PortraitVerticalMultiCameraLinkRoomDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("PadMatchRoomMultiCameraDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.PortraitVerticalMultiCameraLinkRoomDialog");
                PortraitVerticalMultiCameraLinkRoomDialog portraitVerticalMultiCameraLinkRoomDialog = (PortraitVerticalMultiCameraLinkRoomDialog) fragmentFindFragmentByTag;
                portraitVerticalMultiCameraLinkRoomDialog.setMContext(context);
                portraitVerticalMultiCameraLinkRoomDialog.setMDataCenter(dataCenter);
                portraitVerticalMultiCameraLinkRoomDialog.showNow(supportFragmentManager, "PadMatchRoomMultiCameraDialog");
                return;
            }
            PortraitVerticalMultiCameraLinkRoomDialog portraitVerticalMultiCameraLinkRoomDialog2 = new PortraitVerticalMultiCameraLinkRoomDialog();
            portraitVerticalMultiCameraLinkRoomDialog2.setMContext(context);
            portraitVerticalMultiCameraLinkRoomDialog2.setMDataCenter(dataCenter);
            portraitVerticalMultiCameraLinkRoomDialog2.showNow(supportFragmentManager, "PadMatchRoomMultiCameraDialog");
        }
    }
}

package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.preview.logic.FormatLivePreviewEngineServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277411DyK implements InterfaceC2277881Dz5 {
    public final /* synthetic */ FormatLivePreviewEngineServiceLogic LIZ;

    @Override // X.InterfaceC2277881Dz5
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2277881Dz5
    public final void LJFF() {
        EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.RESUME_ERROR));
    }

    @Override // X.InterfaceC2277881Dz5
    public final void LIZ() {
        Fragment fragment;
        EventBusWrapper.post(new C2277441DyN());
        Object obj = this.LIZ.getInjectionAware().get(Fragment.class, null);
        if ((obj instanceof FormatLiveFragment) && (fragment = (Fragment) obj) != null) {
            ALogger.i("FormatLiveFragment", "finish");
            FormatLiveFragment.e = false;
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    public C2277411DyK(FormatLivePreviewEngineServiceLogic formatLivePreviewEngineServiceLogic) {
        this.LIZ = formatLivePreviewEngineServiceLogic;
    }

    @Override // X.InterfaceC2277881Dz5
    public final void LIZJ(FormatLiveRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        EventBusWrapper.post(new C2277421DyL(room));
    }

    @Override // X.InterfaceC2277881Dz5
    public final void LIZLLL(FormatLiveRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        EventBusWrapper.post(new C2277431DyM(room));
    }

    @Override // X.InterfaceC2277881Dz5
    public final void LJ(FormatLivePlayInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        EventBusWrapper.post(new C2277201Dxz(info));
    }
}

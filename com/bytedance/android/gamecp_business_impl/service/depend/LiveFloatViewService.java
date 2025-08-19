package com.bytedance.android.gamecp_business_impl.service.depend;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewStatusObserver;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LiveFloatViewService implements ILiveFloatViewService {
    public final HashMap<ILiveFloatViewStatusObserver, IVideoFloatManager.VideoFloatManagerListener> LIZ = new HashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(169));

    public final boolean LIZLLL() {
        return ((Boolean) this.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void LIZ() {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.LIZ();
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.LIZ();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void LIZIZ() {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.LIZIZ();
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.LIZIZ();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final String getCurResolution() {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF == null || (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) == null || (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) == null) {
                return null;
            }
            return liveFloatViewService2.getCurResolution();
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 == null || (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) == null) {
            return null;
        }
        return liveFloatViewService.getCurResolution();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void pauseLiveStream() {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.pauseLiveStream();
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.pauseLiveStream();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void stopFloatView() {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.stopFloatView();
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.stopFloatView();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final boolean isFloatViewShowing() {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null && liveFloatViewService2.isFloatViewShowing()) {
                return true;
            }
            return false;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null && liveFloatViewService.isFloatViewShowing()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void setResolution(String resolution) {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.setResolution(resolution);
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.setResolution(resolution);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void toggleLiveAudio(boolean z) {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.toggleLiveAudio(z);
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.toggleLiveAudio(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0cUe, java.lang.Object] */
    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void addFloatViewStatusObserver(final ILiveFloatViewStatusObserver observer) {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        ?? r1 = new IVideoFloatManager.VideoFloatManagerListener() { // from class: X.0cUe
            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LJI() {
                IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewReleased(this);
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onClick() {
                observer.onClick();
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onReturnClick() {
                observer.onReturnClick();
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onShow() {
                observer.onShow();
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onClose(boolean z) {
                observer.onClose(z);
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
                observer.onMuteButtonClick(z);
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LIZIZ(int i, int i2, int i3, int i4) {
                IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onShow(this, i, i2, i3, i4);
            }

            @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.VideoFloatManagerListener
            public final void LJJIJLIJ(int i, int i2, int i3, int i4) {
                IVideoFloatManager.VideoFloatManagerListener.DefaultImpls.onViewPositionChanged(this, i, i2, i3, i4);
            }
        };
        this.LIZ.put(observer, r1);
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != 0) {
                liveFloatViewService2.LJ(r1);
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != 0) {
            liveFloatViewService.LJ(r1);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void removeFloatViewStatusObserver(ILiveFloatViewStatusObserver observer) {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (LIZLLL()) {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = this.LIZ.get(observer);
            if (videoFloatManagerListener == null) {
                return;
            }
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.LIZJ(videoFloatManagerListener);
            }
            this.LIZ.remove(observer);
            return;
        }
        IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener2 = this.LIZ.get(observer);
        if (videoFloatManagerListener2 == null) {
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.LIZJ(videoFloatManagerListener2);
        }
        this.LIZ.remove(observer);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void showFloatViewNow(Context context, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2) {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.showFloatViewNow(context, l, z, z2, map, map2);
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.showFloatViewNow(context, l, z, z2, map, map2);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void LIZJ(Context ctx, long j, boolean z, boolean z2, boolean z3, RelativeLayout.LayoutParams layoutParams) {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.LIZLLL(ctx, j, z, z3, layoutParams);
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.LIZLLL(ctx, j, z, z3, layoutParams);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService
    public final void showFloatViewNow(DialogFragment fragment, FrameLayout rootView, Long l, boolean z, boolean z2, HashMap<String, String> map, HashMap<String, String> map2) {
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService;
        IGamecpDependService iGamecpDependServiceGamecpDependService;
        com.bytedance.android.livesdkapi.service.gamecp.ILiveFloatViewService liveFloatViewService2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (LIZLLL()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null && (iGamecpDependServiceGamecpDependService = iLiveLLLFF.gamecpDependService()) != null && (liveFloatViewService2 = iGamecpDependServiceGamecpDependService.getLiveFloatViewService()) != null) {
                liveFloatViewService2.showFloatViewNow(fragment, rootView, l, z, z2, map, map2);
                return;
            }
            return;
        }
        IGamecpDependService iGamecpDependServiceGamecpDependService2 = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService2 != null && (liveFloatViewService = iGamecpDependServiceGamecpDependService2.getLiveFloatViewService()) != null) {
            liveFloatViewService.showFloatViewNow(fragment, rootView, l, z, z2, map, map2);
        }
    }
}

package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.panel.StreamAutoAdapterService;
import com.bytedance.android.livesdkapi.model.StreamAutoAdapterConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HH8, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HH8 implements C1HHG {
    public final StreamAutoAdapterService LIZ;
    public final float LIZIZ;
    public LivePlayerView LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public Animator LJI;

    public C1HH8() {
        StreamAutoAdapterService adapterService = StreamAutoAdapterService.a;
        Intrinsics.checkNotNullParameter(adapterService, "adapterService");
        this.LIZ = adapterService;
        this.LIZIZ = 0.999f;
        this.LIZLLL = 0.999f;
        this.LJFF = 0.5f;
    }

    @Override // X.C1HHG
    public final void LJZL() {
        LivePlayerView livePlayerView;
        if (this.LIZLLL != this.LIZIZ) {
            this.LIZ.getClass();
            StreamAutoAdapterConfig streamAutoAdapterConfigLIZIZ = StreamAutoAdapterService.LIZIZ();
            if (streamAutoAdapterConfigLIZIZ != null && streamAutoAdapterConfigLIZIZ.getSearchSceneFix() && (livePlayerView = this.LIZJ) != null) {
                livePlayerView.setScrollY((int) this.LIZLLL);
            }
        }
        this.LIZLLL = this.LIZIZ;
        this.LJ = 0.0f;
        this.LIZJ = null;
        this.LJI = null;
    }

    @Override // X.C1HHG
    public final void LIZIZ(LivePlayerView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZJ = view;
    }

    @Override // X.C1HHG
    public final void LIZJ(float f) {
        ILivePlayerClient client;
        if (!Float.isNaN(f)) {
            LivePlayerView livePlayerView = this.LIZJ;
            if (livePlayerView != null && (client = livePlayerView.getClient()) != null && client.isVideoHorizontal()) {
                return;
            }
            if (this.LIZLLL == this.LIZIZ) {
                this.LIZ.getClass();
                StreamAutoAdapterConfig streamAutoAdapterConfigLIZIZ = StreamAutoAdapterService.LIZIZ();
                if (streamAutoAdapterConfigLIZIZ != null && streamAutoAdapterConfigLIZIZ.getCanScrollIntercept()) {
                    this.LIZ.LJ("onPanelScroll, originY is not set, so no scroll");
                    return;
                }
            }
            LivePlayerView livePlayerView2 = this.LIZJ;
            if (livePlayerView2 == null) {
                return;
            }
            float f2 = this.LJ + (f * this.LJFF);
            StreamAutoAdapterService streamAutoAdapterService = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPanelScroll, newScrollY : ");
            sb.append(f2);
            sb.append(", originY: ");
            sb.append(this.LIZLLL);
            streamAutoAdapterService.LJ(StringBuilderCache.release(sb));
            livePlayerView2.scrollTo(livePlayerView2.getScrollX(), (int) f2);
        }
    }

    @Override // X.C1HHG
    public final void LIZ(LivePanelEvent panelEvent, Boolean bool) {
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return;
        }
        if (this.LIZLLL == this.LIZIZ) {
            this.LIZ.LJ("no need restoreStream.");
            return;
        }
        LivePlayerView livePlayerView = this.LIZJ;
        if (livePlayerView == null) {
            this.LIZ.LJ("restoreStream failed. playerView is null");
            return;
        }
        float fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(livePlayerView) - this.LIZLLL;
        StreamAutoAdapterService streamAutoAdapterService = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restoreStream. scroll y : ");
        sb.append(fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        sb.append(", origin y ");
        sb.append(this.LIZLLL);
        streamAutoAdapterService.LJ(StringBuilderCache.release(sb));
        Animator animator = this.LJI;
        if (animator != null && animator.isRunning()) {
            this.LIZ.LJ("cancel running animator");
            Animator animator2 = this.LJI;
            if (animator2 != null) {
                animator2.cancel();
            }
        }
        if (panelEvent.LJI != 0) {
            this.LIZ.getClass();
            if (!StreamAutoAdapterService.LIZIZ().getDisableAnimator()) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(livePlayerView, "scrollY", (int) fCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY, (int) this.LIZLLL);
                objectAnimatorOfInt.setDuration(panelEvent.LJI);
                objectAnimatorOfInt.start();
                this.LJI = objectAnimatorOfInt;
                return;
            }
        }
        livePlayerView.setScrollY((int) this.LIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01e1  */
    @Override // X.C1HHG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C2571509vi r12, com.bytedance.android.live.platformplayer.model.LivePanelEvent r13, java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1HH8.LIZLLL(X.09vi, com.bytedance.android.live.platformplayer.model.LivePanelEvent, java.lang.Boolean):void");
    }
}

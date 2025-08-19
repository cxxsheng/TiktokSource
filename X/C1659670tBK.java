package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.AlphaOverlappingRenderOpt;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.FeedScrollWidgetOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1659670tBK {
    public static final C1653520t1P LJIILJJIL = new C1653520t1P();
    public static final boolean LJIILL;
    public ViewGroup LIZ;
    public VideoItemParams LIZIZ;
    public final ViewGroup LIZJ;
    public boolean LIZLLL;
    public final C1659680tBL LJ;
    public long LJFF;
    public boolean LJI;
    public final C1659690tBM LJII;
    public final ViewGroup LJIIIIZZ;
    public final ViewGroup LJIIIZ;
    public final ViewGroup LJIIJ;
    public View LJIIJJI;
    public final ViewGroup LJIIL;
    public final ViewGroup LJIILIIL;

    static {
        C1659650tBI c1659650tBI = FeedScrollWidgetOpt.LIZ;
        LJIILL = !((Boolean) FeedScrollWidgetOpt.LIZJ.getValue()).booleanValue();
    }

    public final View LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.LJIIJJI;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            try {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.h_9_res_0x7f0a391f);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ada.new84", "gsli1phpro2v", "java/lang/Throwable", ProfileManager.VERSION);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJ() {
        ViewGroup viewGroup = this.LJIIIZ;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.LJIIJ;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f);
        }
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null) {
            viewLIZIZ.setAlpha(1.0f);
        }
        ViewGroup viewGroup3 = this.LJIIL;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f);
        }
        ViewGroup viewGroup4 = this.LJIILIIL;
        if (viewGroup4 != null) {
            viewGroup4.setAlpha(1.0f);
        }
    }

    public final void LIZ() {
        String aid;
        if (this.LJFF != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJFF;
            boolean z = this.LJI;
            this.LJFF = -1L;
            this.LJI = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ.getEventType());
            Aweme aweme = this.LIZIZ.getAweme();
            String authorUid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme aweme2 = this.LIZIZ.getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam("enter_method", "slide");
            eventMapBuilderNewBuilder.appendParam("is_pinch_mode", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_middle_status_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.NewCleanModeManager", "com.ss.android.ugc.aweme.feed.adapter.NewCleanModeManager", "mobSlideShow", "()V", "0");
        }
        this.LJ.LIZIZ();
    }

    public final void LIZLLL() {
        String aid;
        FragmentActivity activity;
        String aid2;
        if (LJIILL) {
            return;
        }
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            Iterator<T> it = ViewKt.getChildren(viewGroup).iterator();
            while (it.hasNext()) {
                if (((View) it.next()).getVisibility() == 0) {
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fadeOutAnimStart position ");
        sb.append(this.LIZIZ.selectPosition);
        sb.append(", aid ");
        Aweme aweme = this.LIZIZ.getAweme();
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        this.LJFF = System.currentTimeMillis();
        FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
        Fragment fragment = this.LIZIZ.fragment;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        boolean zIsPinchStableView = feedPinchService.isPinchStableView(activity, this.LIZIZ.getEventType());
        this.LJI = zIsPinchStableView;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ.getEventType());
        Aweme aweme2 = this.LIZIZ.getAweme();
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        Aweme aweme3 = this.LIZIZ.getAweme();
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "slide");
        eventMapBuilderNewBuilder.appendParam("is_pinch_mode", zIsPinchStableView ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_middle_status_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.adapter.NewCleanModeManager", "com.ss.android.ugc.aweme.feed.adapter.NewCleanModeManager", "mobSlideHide", "()V", "0");
        this.LJ.LJ();
    }

    public final void LIZJ(int i) {
        String aid;
        if (this.LIZLLL) {
            ALog.i("NewCleanModeManager", "onSlideAnimShow ignore. animPlaying");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSlideAnimShow position ");
        sb.append(this.LIZIZ.selectPosition);
        sb.append(", aid ");
        Aweme aweme = this.LIZIZ.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", from ");
        sb.append(i);
        sb.append(", widget alpha is ");
        sb.append(this.LJIIIZ.getAlpha());
        StringBuilderCache.release(sb);
        LIZ();
        if (1.0f - this.LJIIIZ.getAlpha() > 0.1f) {
            boolean z = true;
            if (i == 1) {
                z = false;
            }
            if (LJIILL) {
                LJ();
                return;
            }
            this.LJ.LIZLLL();
            if (z) {
                this.LJ.LIZ();
            } else {
                LJ();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0tBM] */
    public C1659670tBK(ViewGroup mRootView, VideoItemParams mVideoItemParams) {
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        Intrinsics.checkNotNullParameter(mVideoItemParams, "mVideoItemParams");
        this.LIZ = mRootView;
        this.LIZIZ = mVideoItemParams;
        this.LJ = new C1659680tBL(mRootView);
        this.LJFF = -1L;
        this.LJII = new AnimatorListenerAdapter() { // from class: X.0tBM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL = true;
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.vac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIIIZZ = viewGroup;
        this.LIZJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.zo);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIIZ = viewGroup2;
        this.LJIIJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.if9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wdv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIL = viewGroup3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.wdw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ViewGroup viewGroup4 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIILIIL = viewGroup4;
        if (((Boolean) AlphaOverlappingRenderOpt.LIZ.getValue()).booleanValue()) {
            LJIILJJIL.getClass();
            C1653520t1P.LIZ(viewGroup2);
            C1653520t1P.LIZ(viewGroup3);
            C1653520t1P.LIZ(viewGroup4);
        }
    }
}

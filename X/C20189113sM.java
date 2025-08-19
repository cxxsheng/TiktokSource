package X;

import O.O;
import Y.ACListenerS56S0100000_19;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.13sM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20189113sM implements InterfaceC20176213qH, LifecycleObserver {
    public final int a;
    public final String b;
    public final ViewGroup c;
    public final View d;
    public final SimpleDraweeView e;
    public final View f;
    public final View g;
    public final C20189313sO h;
    public final C20175613qB i;

    @Override // X.InterfaceC20176213qH
    public final void onBuffering(boolean z) {
    }

    @Override // X.InterfaceC20176213qH
    public final void onPause() {
    }

    @Override // X.InterfaceC20176213qH
    public final void onResume() {
    }

    @Override // X.InterfaceC20176213qH
    public final void onComplete() {
        this.h.c.setValue(Boolean.TRUE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onFragmentResume() {
        if (this.d.getVisibility() == 8) {
            this.i.LIZJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final Unit onFragmentPause() {
        boolean z;
        C20175613qB c20175613qB = this.i;
        if (this.d.getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        if (!z || c20175613qB == null) {
            return null;
        }
        c20175613qB.LIZ();
        return Unit.INSTANCE;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onFragmentDestroy() {
        C20175613qB c20175613qB = this.i;
        c20175613qB.a.pause();
        c20175613qB.a.reset();
        C20175613qB c20175613qB2 = this.i;
        c20175613qB2.a.release();
        VideoSurfaceHolderImpl videoSurfaceHolderImpl = c20175613qB2.b;
        if (videoSurfaceHolderImpl != null) {
            videoSurfaceHolderImpl.LIZLLL();
        }
        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = c20175613qB2.b;
        if (videoSurfaceHolderImpl2 != null) {
            videoSurfaceHolderImpl2.release();
        }
    }

    @Override // X.InterfaceC20176213qH
    public final void LJIJ() {
        this.h.e.setValue(Boolean.TRUE);
        if (this.a == 1) {
            String str = this.b;
            if (str == null) {
                str = "null";
            }
            try {
                new HashMap().put("url", str);
                ALog.i("VideoMonitorUtils", "video_play_failed  tc_android_sponsors_video_failed  ".concat(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.vi.vid101", "rviplfai", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("VideoMonitorUtils", O.C("video_play_failed  failed ", e.toString()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // X.InterfaceC20176213qH
    public final void onReady() {
        ViewGroup mPlayerView = this.c;
        Intrinsics.checkNotNullExpressionValue(mPlayerView, "mPlayerView");
        C677480Qb1.LIZ(mPlayerView, this.i.a.getVideoInfoProvider().getWidth(), this.i.a.getVideoInfoProvider().getHeight(), this.e.getWidth(), this.e.getHeight());
        this.h.b.setValue(Boolean.TRUE);
        this.e.setVisibility(8);
        try {
            C20175613qB c20175613qB = this.i;
            boolean z = true;
            if (this.a != 1) {
                z = false;
            }
            c20175613qB.a.setLoop(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.tc.vi.sim60", "orea2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC20176213qH
    public final void onPlayProgressChange(float f) {
        this.h.a.setValue(Float.valueOf(((((int) f) / 100.0f) * this.i.a.getVideoInfoProvider().getDuration()) / 1000.0f));
    }

    public final void LIZ(boolean z) {
        if (this.d.getVisibility() != 0 || !z) {
            if (this.d.getVisibility() == 8 && !z) {
                return;
            }
            if (this.d.hasTransientState()) {
                this.d.animate().cancel();
            }
            if (z) {
                this.d.setScaleX(2.5f);
                this.d.setScaleY(2.5f);
                this.d.setVisibility(0);
                this.d.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                return;
            }
            this.d.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.13sP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.setVisibility(8);
                }
            }).start();
        }
    }

    public C20189113sM(int i, String str, List list, ViewGroup mPlayerContainer, Fragment mFragment) {
        Intrinsics.checkNotNullParameter(mPlayerContainer, "mPlayerContainer");
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.a = i;
        this.b = str;
        ViewGroup mPlayerView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPlayerContainer, R.id.ycv);
        this.c = mPlayerView;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPlayerContainer, R.id.ycj);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPlayerContainer, R.id.ycs);
        this.e = simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mPlayerContainer, R.id.yce);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.ycf);
        C20189313sO c20189313sO = (C20189313sO) ViewModelProviders.of(mFragment).get(C20189313sO.class);
        this.h = c20189313sO;
        C20175613qB c20175613qB = new C20175613qB();
        this.i = c20175613qB;
        C677480Qb1.LIZIZ(simpleDraweeView, list);
        Intrinsics.checkNotNullExpressionValue(mPlayerView, "mPlayerView");
        c20175613qB.LJ(mPlayerView);
        c20175613qB.c = this;
        c20189313sO.d.setValue(Boolean.TRUE);
        if (str != null) {
            c20175613qB.d = str;
            c20175613qB.LIZIZ();
        }
        TimonTransmit.android_view_View_post(simpleDraweeView, new Runnable() { // from class: X.13sN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewGroup viewGroup = this.a.c;
                Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getMPlayerView$p(...)");
                C677480Qb1.LIZ(viewGroup, 900, 1600, this.a.e.getWidth(), this.a.e.getHeight());
            }
        });
        if (i == 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPlayerContainer, new ACListenerS56S0100000_19(this, 83));
        }
        if (i == 1) {
            str = str == null ? "null" : str;
            try {
                new HashMap().put("url", str);
                ALog.i("VideoMonitorUtils", "video_play  tc_android_sponsors_video_play  ".concat(str));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.vi.vid101", "rvipl", "java/lang/Exception", ProfileManager.VERSION);
                ALog.i("VideoMonitorUtils", O.C("video_play  failed ", e.toString()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}

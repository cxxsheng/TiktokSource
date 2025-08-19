package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayPlayPauseView;
import com.bytedance.android.livesdk.chatroom.replay.view.ReplayDragRelativeLayout;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.toolbar.widget.ReplayScheduleCloseTimeManager;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.073L, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C073L extends FrameLayout {
    public final Context a;
    public final SimpleMediaView b;
    public final DataCenter c;
    public Map<Integer, View> d;
    public C073P e;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public boolean j;
    public ReplayEpisodeLog k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public int f1235m;
    public IReplayInnerProgressService n;
    public final C073M o;

    public final void LIZIZ() {
        long j = this.i;
        long j2 = this.g;
        if (1 <= j2 && j2 < j) {
            this.h += System.currentTimeMillis() - this.i;
        }
        this.i = 0L;
    }

    public final void LIZLLL() {
        DataCenter dataCenter;
        String str;
        LIZIZ();
        if (this.g > 0 && (dataCenter = this.c) != null) {
            C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("vs_window_type", "out");
            if (this.f) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("vs_is_mini_window_auto_play", str);
            pairArr[2] = TuplesKt.to("vs_from_episode_id", String.valueOf(this.l));
            pairArr[3] = TuplesKt.to("duration", String.valueOf((System.currentTimeMillis() - this.g) - this.h));
            c1721806hxLIZ.LIZLLL("video_mini_window_play_duration", MapsKt__MapsKt.mutableMapOf(pairArr), this.k);
        }
        this.g = 0L;
        this.h = 0L;
        this.i = 0L;
    }

    public final void LJ() {
        String str;
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("vs_window_type", "out");
            if (this.f) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("vs_is_mini_window_auto_play", str);
            pairArr[2] = TuplesKt.to("vs_from_episode_id", String.valueOf(this.l));
            c1721806hxLIZ.LIZLLL("video_mini_window_play", MapsKt__MapsKt.mutableMapOf(pairArr), this.k);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0260 A[PHI: r2
      0x0260: PHI (r2v12 long) = (r2v11 long), (r2v15 long) binds: [B:150:0x025d, B:126:0x0205] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C073L.LJFF():void");
    }

    public final void setFloatViewListener(C073P c073p) {
        this.e = c073p;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C073P c073p = this.e;
        if (c073p != null) {
            c073p.onConfigurationChanged(newConfig);
        }
    }

    public final void setEpisodeId(Long l) {
        long jLongValue;
        this.l = l;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        C1704306f8.LIZIZ = jLongValue;
    }

    public final View LIZ(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.fl.ReplayFloatView", "com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.fl.ReplayFloatView", "com_bytedance_android_livesdk_chatroom_replay_floatwindow_ReplayFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(boolean z, boolean z2) {
        SimpleMediaView simpleMediaView;
        if (z2) {
            if (z) {
                ((ReplayPlayPauseView) LIZ(R.id.iv_play)).LIZIZ();
            } else {
                ReplayPlayPauseView replayPlayPauseView = (ReplayPlayPauseView) LIZ(R.id.iv_play);
                replayPlayPauseView.LIZ();
                replayPlayPauseView.setProgress(50.0f);
                replayPlayPauseView.f6314m = false;
            }
            SimpleMediaView simpleMediaView2 = this.b;
            if (simpleMediaView2 != null && simpleMediaView2.isPlaying()) {
                this.b.pause();
                return;
            }
            return;
        }
        if (z) {
            ((ReplayPlayPauseView) LIZ(R.id.iv_play)).LIZJ();
        } else {
            ReplayPlayPauseView replayPlayPauseView2 = (ReplayPlayPauseView) LIZ(R.id.iv_play);
            replayPlayPauseView2.LIZ();
            replayPlayPauseView2.setProgress(0.0f);
            replayPlayPauseView2.f6314m = true;
        }
        SimpleMediaView simpleMediaView3 = this.b;
        if ((simpleMediaView3 != null && simpleMediaView3.isPlaying()) || (simpleMediaView = this.b) == null) {
            return;
        }
        simpleMediaView.play();
    }

    public final void LJI(int i, int i2) {
        FrameLayout.LayoutParams layoutParams;
        int i3;
        FrameLayout.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        FrameLayout.LayoutParams layoutParams4;
        FrameLayout.LayoutParams layoutParams5;
        FrameLayout.LayoutParams layoutParams6;
        SimpleMediaView simpleMediaView = this.b;
        if (simpleMediaView != null) {
            simpleMediaView.exitFullScreen();
        }
        float f = i2 / i;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(UIUtils.getScreenWidth(getContext()), UIUtils.getScreenHeight(getContext()));
        if (i > i2) {
            i3 = (iCoerceAtMost * 3) / 5;
            ViewGroup.LayoutParams layoutParams7 = LIZ(R.id.i___res_0x7f0a3f86).getLayoutParams();
            if (layoutParams7 instanceof FrameLayout.LayoutParams) {
                layoutParams4 = (FrameLayout.LayoutParams) layoutParams7;
            } else {
                layoutParams4 = null;
            }
            if (layoutParams4 != null) {
                layoutParams4.leftMargin = C1621630sBy.LIZJ(38.0f);
                layoutParams4.bottomMargin = C1621630sBy.LIZJ(17.0f);
            }
            ViewGroup.LayoutParams layoutParams8 = LIZ(R.id.i_r_res_0x7f0a3f9b).getLayoutParams();
            if ((layoutParams8 instanceof FrameLayout.LayoutParams) && (layoutParams6 = (FrameLayout.LayoutParams) layoutParams8) != null) {
                layoutParams6.rightMargin = C1621630sBy.LIZJ(38.0f);
                layoutParams6.bottomMargin = C1621630sBy.LIZJ(17.0f);
            }
            ViewGroup.LayoutParams layoutParams9 = LIZ(R.id.iv_play).getLayoutParams();
            if ((layoutParams9 instanceof FrameLayout.LayoutParams) && (layoutParams5 = (FrameLayout.LayoutParams) layoutParams9) != null) {
                layoutParams5.bottomMargin = C1621630sBy.LIZJ(17.0f);
            }
        } else {
            ViewGroup.LayoutParams layoutParams10 = LIZ(R.id.i___res_0x7f0a3f86).getLayoutParams();
            if (layoutParams10 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams10;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.leftMargin = C1621630sBy.LIZJ(6.0f);
                layoutParams.bottomMargin = C1621630sBy.LIZJ(32.0f);
            }
            ViewGroup.LayoutParams layoutParams11 = LIZ(R.id.i_r_res_0x7f0a3f9b).getLayoutParams();
            if ((layoutParams11 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams11) != null) {
                layoutParams3.rightMargin = C1621630sBy.LIZJ(6.0f);
                layoutParams3.bottomMargin = C1621630sBy.LIZJ(32.0f);
            }
            ViewGroup.LayoutParams layoutParams12 = LIZ(R.id.iv_play).getLayoutParams();
            if ((layoutParams12 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams12) != null) {
                layoutParams2.bottomMargin = C1621630sBy.LIZJ(32.0f);
            }
            i3 = iCoerceAtMost / 3;
        }
        int i4 = (int) (i3 * f);
        SimpleMediaView simpleMediaView2 = this.b;
        if (simpleMediaView2 != null && simpleMediaView2.isPlaying()) {
            ReplayPlayPauseView replayPlayPauseView = (ReplayPlayPauseView) LIZ(R.id.iv_play);
            replayPlayPauseView.LIZ();
            replayPlayPauseView.setProgress(0.0f);
            replayPlayPauseView.f6314m = true;
        } else {
            ReplayPlayPauseView replayPlayPauseView2 = (ReplayPlayPauseView) LIZ(R.id.iv_play);
            replayPlayPauseView2.LIZ();
            replayPlayPauseView2.setProgress(50.0f);
            replayPlayPauseView2.f6314m = false;
        }
        C073P c073p = this.e;
        if (c073p != null) {
            c073p.LIZ(i3, i4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.073M] */
    public C073L(Context context, Context activityContext, SimpleMediaView simpleMediaView, DataCenter dataCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        this.a = activityContext;
        this.b = simpleMediaView;
        this.c = dataCenter;
        this.d = new LinkedHashMap();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d4108, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.i_d_res_0x7f0a3f8d), new ACListenerS41S0100000_3(this, 118));
        LIZ(R.id.i_d_res_0x7f0a3f8d).setContentDescription("关闭");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.i_u_res_0x7f0a3f9e), new ACListenerS41S0100000_3(this, 119));
        LIZ(R.id.i_u_res_0x7f0a3f9e).setContentDescription("声音打开/声音关闭");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.i___res_0x7f0a3f86), new ACListenerS41S0100000_3(this, 120));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.i_r_res_0x7f0a3f9b), new ACListenerS41S0100000_3(this, BuildConfig.VERSION_CODE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.iv_play), new ACListenerS41S0100000_3(this, 122));
        ((ReplayDragRelativeLayout) LIZ(R.id.i_j_res_0x7f0a3f93)).d = false;
        this.o = new IVideoPlayListener.Stub() { // from class: X.073M
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onRenderStart(videoStateInquirer, playEntity);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoReleased(videoStateInquirer, playEntity);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.i = System.currentTimeMillis();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                if (C1704306f8.LIZJ) {
                    C073P c073p = this.a.e;
                    if (c073p != null) {
                        c073p.onClose();
                    }
                    ReplayScheduleCloseTimeManager.LIZ();
                    C1704306f8.LIZJ = false;
                    return;
                }
                this.a.LJFF();
                this.a.LIZLLL();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPlay(videoStateInquirer, playEntity);
                this.a.LIZ(R.id.i_k_res_0x7f0a3f94).setVisibility(0);
                this.a.LIZJ(true, false);
                C073L c073l = this.a;
                if (!c073l.j) {
                    c073l.g = System.currentTimeMillis();
                    C073L c073l2 = this.a;
                    c073l2.j = true;
                    c073l2.LJ();
                }
                this.a.LIZIZ();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                super.onFetchVideoModel(videoStateInquirer, playEntity, z);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                super.onRenderSeekComplete(videoStateInquirer, playEntity, z);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                this.a.LJFF();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                this.a.LJI(i, i2);
            }
        };
    }
}

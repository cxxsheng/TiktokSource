package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayVideoPlayerHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideoModelContainer;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import defpackage.v2;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0aXD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942880aXD extends FrameLayout {
    public boolean A;
    public LambdaSubscriber B;
    public long C;
    public final C942890aXE D;
    public final C942900aXF E;
    public final String a;
    public final String b;
    public FrameLayout c;
    public String d;
    public boolean e;
    public Long f;
    public long g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Episode f2742m;
    public long n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2743t;
    public boolean u;
    public boolean v;
    public HashMap<String, String> w;
    public final List<String> x;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> y;
    public IReplayPlayerHelper z;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p = false;
        this.r = true;
    }

    public final void LIZIZ() {
        LJ("pause", new HashMap());
        this.f2743t = false;
        IReplayPlayerHelper iReplayPlayerHelper = this.z;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.pause();
        }
        setKeepScreenOn(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.p = true;
        LIZ();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0aXG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C942880aXD c942880aXD = this.a;
                if (c942880aXD.e) {
                    c942880aXD.e = false;
                    c942880aXD.LJI(-1L);
                }
            }
        });
    }

    public final void LIZ() {
        if (this.k && this.q) {
            IReplayPlayerHelper iReplayPlayerHelper = this.z;
            if (iReplayPlayerHelper != null && iReplayPlayerHelper.isPlaying()) {
                return;
            }
            if (!TextUtils.isEmpty(this.o)) {
                IReplayPlayerHelper iReplayPlayerHelper2 = this.z;
                if (iReplayPlayerHelper2 != null) {
                    String str = this.o;
                    Intrinsics.checkNotNull(str);
                    iReplayPlayerHelper2.LLIIII(str, R.drawable.__res_0x7f0860ae, ImageView.ScaleType.CENTER_CROP);
                }
                this.q = false;
                this.r = true;
                return;
            }
            Episode episode = this.f2742m;
            if (episode == null) {
                return;
            }
            IReplayPlayerHelper iReplayPlayerHelper3 = this.z;
            if (iReplayPlayerHelper3 != null) {
                Intrinsics.checkNotNull(episode);
                iReplayPlayerHelper3.LLIIJI(episode, ImageView.ScaleType.CENTER_CROP);
            }
            this.q = false;
        }
    }

    public final void LJII() {
        if (!this.h) {
            LIZIZ();
        }
        IReplayPlayerHelper iReplayPlayerHelper = this.z;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.release();
        }
        this.f2743t = false;
        this.q = true;
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVSStreamContainer");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        IReplayPlayerHelper iReplayPlayerHelper2 = this.z;
        if (iReplayPlayerHelper2 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iReplayPlayerHelper2.LLIIIZ(context, this.D);
        }
        IReplayPlayerHelper iReplayPlayerHelper3 = this.z;
        if (iReplayPlayerHelper3 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iReplayPlayerHelper3.LLIIIJ(context2, this.E);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C942880aXD.LIZJ():void");
    }

    public final void LIZLLL() {
        Episode episode;
        String str;
        String string;
        EpisodeVideo episodeVideo;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        if (this.z != null && (episode = this.f2742m) != null && episode.idStr != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("live.intent.extra.ITEM_ID", this.n);
            bundle.putInt("live.intent.extra.ITEM_TYPE", 25);
            Episode episode2 = this.f2742m;
            C2362191HSc videoSnapshotInfo = null;
            if (episode2 != null && (episodeVideo = episode2.video) != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
                str = episodeVideoModelContainer.json;
            } else {
                str = null;
            }
            bundle.putString("live.intent.extra.VIDEO_MODEL", str);
            if (this.u) {
                bundle.putBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", true);
                this.i = true;
                this.u = false;
                IReplayPlayerHelper iReplayPlayerHelper = this.z;
                if (iReplayPlayerHelper != null) {
                    videoSnapshotInfo = iReplayPlayerHelper.getVideoSnapshotInfo();
                }
                C072D.LIZ = videoSnapshotInfo;
                IReplayPlayerHelper iReplayPlayerHelper2 = this.z;
                if (iReplayPlayerHelper2 != null) {
                    iReplayPlayerHelper2.setReleaseEnable(false);
                }
            } else {
                bundle.putBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW", false);
                this.i = false;
                IReplayPlayerHelper iReplayPlayerHelper3 = this.z;
                if (iReplayPlayerHelper3 != null) {
                    iReplayPlayerHelper3.setReleaseEnable(true);
                }
            }
            bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
            bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_inner");
            Bundle bundle2 = new Bundle();
            HashMap<String, String> map = this.w;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String value = entry.getValue();
                    if (value instanceof Map) {
                        bundle2.putString(entry.getKey(), GsonProtectorUtils.toJson(GsonHelper.get(), entry.getValue()));
                    } else if (value instanceof Collection) {
                        bundle2.putString(entry.getKey(), GsonProtectorUtils.toJson(GsonHelper.get(), entry.getValue()));
                    } else if (value instanceof Short) {
                        String key = entry.getKey();
                        Comparable value2 = entry.getValue();
                        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Short");
                        bundle2.putShort(key, ((Short) value2).shortValue());
                    } else if (value instanceof Integer) {
                        String key2 = entry.getKey();
                        Comparable value3 = entry.getValue();
                        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Int");
                        bundle2.putInt(key2, ((Integer) value3).intValue());
                    } else if (value instanceof Long) {
                        String key3 = entry.getKey();
                        Comparable value4 = entry.getValue();
                        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Long");
                        bundle2.putLong(key3, ((Long) value4).longValue());
                    } else if (value instanceof Boolean) {
                        String key4 = entry.getKey();
                        Comparable value5 = entry.getValue();
                        Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Boolean");
                        bundle2.putBoolean(key4, ((Boolean) value5).booleanValue());
                    } else if (value instanceof Float) {
                        String key5 = entry.getKey();
                        Comparable value6 = entry.getValue();
                        Intrinsics.checkNotNull(value6, "null cannot be cast to non-null type kotlin.Float");
                        bundle2.putFloat(key5, ((Float) value6).floatValue());
                    } else if (value instanceof Double) {
                        String key6 = entry.getKey();
                        Comparable value7 = entry.getValue();
                        Intrinsics.checkNotNull(value7, "null cannot be cast to non-null type kotlin.Double");
                        bundle2.putDouble(key6, ((Double) value7).doubleValue());
                    } else {
                        String key7 = entry.getKey();
                        String value8 = entry.getValue();
                        if (value8 == null || (string = value8.toString()) == null) {
                            string = "";
                        }
                        bundle2.putString(key7, string);
                    }
                }
            }
            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
            bundle.putAll(bundle2);
            C1606010rmm.LIZIZ.action().startLive(getContext(), this.n, bundle);
            this.h = true;
        }
    }

    public void setAutoShowCover(boolean z) {
        this.k = z;
    }

    public void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.y = function2;
    }

    public void setPoster(String coverUrl) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.o = coverUrl;
    }

    public void setStartPosition(long j) {
        this.f = Long.valueOf(j);
    }

    public void setAutoPlay(boolean z) {
        this.e = z;
        if (z) {
            LJI(-1L);
        }
    }

    public void setEnableEnterRoom(Boolean bool) {
        this.v = Intrinsics.areEqual(bool, Boolean.TRUE);
    }

    public void setMuted(boolean z) {
        this.j = z;
        IReplayPlayerHelper iReplayPlayerHelper = this.z;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setMute(z);
        }
    }

    public void setRepeat(boolean z) {
        this.l = z;
        IReplayPlayerHelper iReplayPlayerHelper = this.z;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setLoop(z);
        }
    }

    public final void LJI(Long l) {
        if (l != null && l.longValue() >= 0) {
            this.f = l;
        }
        LIZJ();
    }

    public void setObjectFit(String objectFit) {
        int i;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        boolean zAreEqual = Intrinsics.areEqual(objectFit, "fill");
        IReplayPlayerHelper iReplayPlayerHelper = this.z;
        if (iReplayPlayerHelper != null) {
            C073G c073g = new C073G();
            if (!zAreEqual) {
                i = 0;
            } else {
                i = 2;
            }
            c073g.b = i;
            iReplayPlayerHelper.setPlayerConfiger(c073g);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.rep2.rep40", "com_bytedance_android_live_lynx_ui_replay_ReplayVideoViewForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setEpisode(Episode episode) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(episode, "episode");
        this.f2742m = episode;
        long j = 0;
        try {
            String str = episode.idStr;
            if (str != null) {
                j = Long.parseLong(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.rep2.rep40", "seepi", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.n = j;
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
            if (entry.getValue() != null) {
                if (entry.getValue() instanceof JavaOnlyMap) {
                    map.put(entry.getKey(), GsonProtectorUtils.toJson(GsonHelper.get(), entry.getValue()));
                } else {
                    map.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        this.w = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0aXF] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0aXE, com.ss.android.videoshop.api.IVideoPlayListener] */
    public C942880aXD(Context context) {
        MutableLiveData<Long> replayPaidCountDown;
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ReplayVideoPlayerHelper replayVideoPlayerHelperLIZ = 0;
        FrameLayout frameLayout = null;
        this.a = "vs_long_video";
        this.b = "vs_video_center";
        this.l = true;
        this.q = true;
        this.r = true;
        this.s = true;
        this.x = CollectionsKt__CollectionsJVMKt.listOf("timeupdate");
        ?? r5 = new IVideoPlayListener.Stub() { // from class: X.0aXE
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.LIZIZ();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                C942880aXD c942880aXD = this.a;
                if (!c942880aXD.f2743t) {
                    c942880aXD.LIZIZ();
                }
                if (!c942880aXD.p) {
                    c942880aXD.LJII();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                C942880aXD c942880aXD = this.a;
                c942880aXD.g = 0L;
                c942880aXD.h = false;
                c942880aXD.f2743t = false;
                c942880aXD.i = false;
                c942880aXD.LJ("ended", new HashMap());
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                C942880aXD c942880aXD = this.a;
                c942880aXD.A = true;
                c942880aXD.LJ("play", new HashMap());
                if (!c942880aXD.f2743t) {
                    c942880aXD.LIZIZ();
                }
                if (!c942880aXD.p) {
                    c942880aXD.LJII();
                }
                LambdaSubscriber lambdaSubscriber = c942880aXD.B;
                if (lambdaSubscriber != null) {
                    lambdaSubscriber.dispose();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                C942880aXD c942880aXD = this.a;
                if (c942880aXD.r) {
                    c942880aXD.r = false;
                    IReplayPlayerHelper iReplayPlayerHelper = c942880aXD.z;
                    if (iReplayPlayerHelper != null) {
                        iReplayPlayerHelper.hideCover();
                    }
                }
                c942880aXD.LJ("play", new HashMap());
                if (!c942880aXD.f2743t) {
                    c942880aXD.LIZIZ();
                }
                if (!c942880aXD.p) {
                    c942880aXD.LJII();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
                super.onVideoSeekComplete(videoStateInquirer, playEntity, z);
                C942880aXD c942880aXD = this.a;
                if (c942880aXD.s) {
                    c942880aXD.LIZJ();
                } else {
                    c942880aXD.LIZIZ();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                this.a.LIZ();
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                C942880aXD c942880aXD = this.a;
                c942880aXD.g = i;
                if (c942880aXD.r) {
                    c942880aXD.r = false;
                    IReplayPlayerHelper iReplayPlayerHelper = c942880aXD.z;
                    if (iReplayPlayerHelper != null) {
                        iReplayPlayerHelper.hideCover();
                    }
                }
                c942880aXD.LJ("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("playTime", Integer.valueOf(i)), TuplesKt.to("totalDuration", Integer.valueOf(i2))));
            }
        };
        this.D = r5;
        ?? r3 = new InterfaceC18403072o() { // from class: X.0aXF
            @Override // X.InterfaceC18403072o
            public final void onError(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C942880aXD c942880aXD = this.LIZ;
                c942880aXD.getClass();
                c942880aXD.LJ("error", MapsKt__MapsKt.hashMapOf(TuplesKt.to("error", msg)));
            }

            @Override // X.InterfaceC18403072o
            public final void LIZ(int i) {
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            this.LIZ.LJ("pause", new HashMap());
                            return;
                        }
                        return;
                    }
                    this.LIZ.u = true;
                    return;
                }
                C942880aXD c942880aXD = this.LIZ;
                c942880aXD.u = false;
                c942880aXD.LJ("stop", new HashMap());
            }
        };
        this.E = r3;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.c = frameLayout2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
        addView(frameLayout2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 447));
        IReplayExternalVideoService iReplayExternalVideoServiceLJIIIZ = C1756906nc.LJIIIZ();
        if (iReplayExternalVideoServiceLJIIIZ != null) {
            FrameLayout frameLayout3 = this.c;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVSStreamContainer");
            } else {
                frameLayout = frameLayout3;
            }
            replayVideoPlayerHelperLIZ = iReplayExternalVideoServiceLJIIIZ.LIZ(frameLayout);
        }
        this.z = replayVideoPlayerHelperLIZ;
        C073G c073g = new C073G();
        c073g.b = 2;
        c073g.c = 2;
        if (replayVideoPlayerHelperLIZ != 0) {
            replayVideoPlayerHelperLIZ.LJ.LIZIZ = c073g;
        }
        this.f2743t = false;
        if (replayVideoPlayerHelperLIZ != 0) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            replayVideoPlayerHelperLIZ.LLIIIL(context2, r5);
        }
        IReplayPlayerHelper iReplayPlayerHelper = this.z;
        if (iReplayPlayerHelper != 0) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            iReplayPlayerHelper.LLIIJLIL(context3, r3);
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = this.z;
        if (iReplayPlayerHelper2 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper2.LLIIIILZ()) != null) {
            mutableLiveDataLLIIIILZ.observeForever(new C1304704ws(new ALambdaS906S0100000_22(this, 87)));
        }
        IReplayPlayerHelper iReplayPlayerHelper3 = this.z;
        if (iReplayPlayerHelper3 != null && (replayPaidCountDown = iReplayPlayerHelper3.getReplayPaidCountDown()) != null) {
            replayPaidCountDown.observeForever(new C1304704ws(new ALambdaS906S0100000_22(this, 88)));
        }
    }

    public final void LJ(String str, Map<String, ? extends Object> map) {
        if ((!TextUtils.equals(this.d, str)) || this.x.contains(str)) {
            this.d = str;
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.y;
            if (function2 != null) {
                function2.invoke(str, map);
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}

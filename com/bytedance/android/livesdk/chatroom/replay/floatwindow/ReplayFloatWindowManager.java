package com.bytedance.android.livesdk.chatroom.replay.floatwindow;

import X.AnonymousClass0731;
import X.C073L;
import X.C073P;
import X.C073T;
import X.C073X;
import X.C073Y;
import X.C073Z;
import X.C1263404qD;
import X.C1621630sBy;
import X.C1704306f8;
import X.C1721806hx;
import X.C1872707Fa;
import X.C289910BHu;
import X.C442650HHg;
import X.InterfaceC438290H0m;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ReplayProgressUtil;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayFloatWindowManager implements InterfaceC438290H0m {
    public static final Map<String, C073T> LJIIIZ = new LinkedHashMap();
    public static final C073X LJIIJ;
    public static final Lazy<ReplayFloatWindowManager> LJIIJJI;
    public final String LIZ = "replay_video_float_view";
    public C073L LIZIZ;
    public SimpleMediaView LIZJ;
    public Long LIZLLL;
    public DataCenter LJ;
    public boolean LJFF;
    public boolean LJI;
    public long LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC438290H0m
    public final void onScreenOn() {
    }

    public final boolean LIZLLL() {
        C073T c073tLIZIZ = LIZIZ();
        if (c073tLIZIZ != null && c073tLIZIZ.LJIILL) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC438290H0m
    public final void LIZ() {
        SimpleMediaView simpleMediaView;
        if (this.LJIIIIZZ && (simpleMediaView = this.LIZJ) != null && !simpleMediaView.isPlaying()) {
            SimpleMediaView simpleMediaView2 = this.LIZJ;
            if (simpleMediaView2 != null) {
                simpleMediaView2.play();
            }
            C073L c073l = this.LIZIZ;
            if (c073l != null) {
                c073l.LIZJ(false, false);
            }
        }
    }

    public final C073T LIZIZ() {
        String str = this.LIZ;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (C073T) ((LinkedHashMap) LJIIIZ).get(str);
    }

    @Override // X.InterfaceC438290H0m
    public final void onScreenOff() {
        boolean zIsPlaying;
        SimpleMediaView simpleMediaView = this.LIZJ;
        if (simpleMediaView != null) {
            zIsPlaying = simpleMediaView.isPlaying();
        } else {
            zIsPlaying = false;
        }
        this.LJIIIIZZ = zIsPlaying;
        if (zIsPlaying) {
            SimpleMediaView simpleMediaView2 = this.LIZJ;
            if (simpleMediaView2 != null) {
                simpleMediaView2.pause();
            }
            C073L c073l = this.LIZIZ;
            if (c073l != null) {
                c073l.LIZJ(false, true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.073R] */
    static {
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        LJIIJ = new C073X(applicationLIZ, new C073Y() { // from class: X.073R
            @Override // X.C073Y
            public final void LIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.C073Y
            public final void LIZIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.C073Y
            public final void onPause(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.C073Y
            public final void onStart(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // X.C073Y
            public final void onStop(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            /* JADX WARN: Removed duplicated region for block: B:106:0x0211  */
            @Override // X.C073Y
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ() {
                /*
                    Method dump skipped, instructions count: 777
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C073R.LIZJ():void");
            }

            @Override // X.C073Y
            public final void onResume(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
                C1707706fg.LIZ().LIZJ();
                Activity topActivity = AnonymousClass0701.LIZLLL().getTopActivity();
                if (topActivity != null) {
                    C1707706fg.LIZ().LJ(topActivity);
                }
                if (C1707706fg.LIZ().LJFF) {
                    SimpleMediaView simpleMediaView = C1707706fg.LIZ().LIZJ;
                    if (simpleMediaView != null) {
                        TimonTransmit.android_view_View_postDelayed(simpleMediaView, new Runnable() { // from class: X.071p
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Map<String, C073T> map2 = ReplayFloatWindowManager.LJIIIZ;
                                SimpleMediaView simpleMediaView2 = C1707706fg.LIZ().LIZJ;
                                if (simpleMediaView2 != null) {
                                    simpleMediaView2.enterFullScreen();
                                }
                            }
                        }, 500L);
                    }
                    C1707706fg.LIZ().LJFF = false;
                }
            }
        });
        LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(113));
    }

    public ReplayFloatWindowManager() {
        Application applicationLIZ = C442650HHg.LIZ();
        C073Z c073z = new C073Z(applicationLIZ);
        c073z.LIZIZ = this;
        if (applicationLIZ != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.USER_PRESENT");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(applicationLIZ, c073z.LIZ, intentFilter);
        }
    }

    public final void LIZJ() {
        int currentPlaybackTime;
        C1704306f8.LIZLLL = false;
        C073T c073tLIZIZ = LIZIZ();
        if (c073tLIZIZ != null && c073tLIZIZ.LJIILL && !c073tLIZIZ.LJIILJJIL) {
            c073tLIZIZ.LIZIZ.setVisibility(4);
            c073tLIZIZ.LJIILL = false;
            C073P c073p = c073tLIZIZ.LIZ.LJIIIZ;
            if (c073p != null) {
                c073p.onHide();
            }
        }
        final C073L c073l = this.LIZIZ;
        if (c073l != null) {
            final VideoContext videoContext = VideoContext.getVideoContext(c073l.a);
            TimonTransmit.android_view_View_post(c073l.LIZ(R.id.i_j_res_0x7f0a3f93), new Runnable() { // from class: X.073O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    videoContext.unregisterVideoPlayListener(c073l.o);
                }
            });
            Long l = c073l.l;
            if (l != null) {
                long jLongValue = l.longValue();
                TTVideoEngine videoEngine = videoContext.getVideoEngine();
                if (videoEngine != null) {
                    currentPlaybackTime = videoEngine.getCurrentPlaybackTime();
                } else {
                    currentPlaybackTime = 0;
                }
                ReplayProgressUtil.LIZJ(jLongValue, currentPlaybackTime);
            }
            c073l.LIZLLL();
        }
        if (this.LJII > 0) {
            DataCenter dataCenter = this.LJ;
            if (dataCenter != null) {
                C1721806hx.LIZ(dataCenter).LIZLLL("mini_window_stay_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vs_window_type", "out"), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.LJII))), new Object[0]);
            }
            this.LJII = 0L;
        }
    }

    public final void LJ(Context context) {
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        PluginProperty<Boolean> pluginProperty = AnonymousClass0731.LJ;
        if (!pluginProperty.LIZ().booleanValue() && C1704306f8.LIZIZ(context)) {
            if ((context instanceof Activity) && (resources = ((ContextThemeWrapper) context).getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                ArrayList arrayList = new ArrayList();
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119525);
                arrayList.add(c1263404qD);
                C1872707Fa c1872707Fa = new C1872707Fa(context);
                c1872707Fa.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11b20c);
                c1872707Fa.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b20b);
                c1872707Fa.LJFF = arrayList;
                CommonAlertDialog commonAlertDialogLIZ = c1872707Fa.LIZ();
                DataCenter dataCenter = this.LJ;
                if (dataCenter != null) {
                    C1721806hx.LIZ(dataCenter).LIZLLL("mini_window_open_success_popup_show", null, new Object[0]);
                }
                commonAlertDialogLIZ.setCanceledOnTouchOutside(false);
            } else {
                new ReplayFloatWindowOpenDialog(context).showDialog(this.LJ);
            }
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
    }
}

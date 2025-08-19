package com.bytedance.android.livesdk.chatroom.broadcast.v2.component.comp;

import X.C04YA;
import X.C0BUW;
import X.C1303540juv;
import X.C1453030no2;
import X.C1453160noF;
import X.C1454060nph;
import X.C1634230sWI;
import X.C279640Aqt;
import X.C280640AsV;
import X.C672690QKa;
import X.C672700QKb;
import X.C936490aMu;
import X.InterfaceC918970Zue;
import X.RunnableC1453970npY;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveAction;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveCostMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.broadcast.monitor.LiveBroadcastSceneOwner;
import com.bytedance.android.livesdk.config.PerformanceTestSettingKey;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.monitor.LiveBroadcastLifecycleMonitor;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ShellViewBeforeWidget extends C0BUW {
    public final RunnableC1453970npY b = RunnableC1453970npY.a;

    @Override // X.C0BUW, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0BUW, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IHostApp iHostApp;
        super.onDestroy();
        if (C672700QKb.LIZIZ().booleanValue() && (iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class)) != null) {
            iHostApp.setStartLivePageSize2Camera(0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        ALogger.e("create_duration", "shell onPause");
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_FRAGMENT_PAUSE, "LiveBroadcastShellFragment");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_FRAGMENT_RESUME, "LiveBroadcastShellFragment");
        ALogger.e("create_duration", "shell onResume");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.TRUE);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.valueOf(C280640AsV.LIZ()));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String str;
        Class<?> cls;
        String str2;
        Boolean boolValueOf;
        FragmentActivity activity;
        C04YA c04ya;
        C04YA c04ya2;
        C1453160noF c1453160noF;
        Bundle bundle;
        C04YA c04ya3;
        FragmentActivity activity2;
        C1453160noF c1453160noF2;
        C04YA c04ya4;
        C04YA c04ya5;
        FragmentActivity activity3;
        super.onCreate();
        C1453030no2 c1453030no2 = this.a;
        C1453160noF c1453160noF3 = null;
        if (c1453030no2 != null && (c04ya5 = c1453030no2.a) != null && (activity3 = c04ya5.getActivity()) != null) {
            LiveBroadcastSceneOwner.LJII.LIZIZ(activity3);
        }
        try {
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
            C1453030no2 c1453030no22 = this.a;
            if (c1453030no22 != null) {
                c04ya4 = c1453030no22.a;
            } else {
                c04ya4 = null;
            }
            iPerformanceManager.reportMemoryWhenEnterLivePage(c04ya4, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.v2.com3.comp.ShellViewBeforeWidget", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
        }
        Pair[] pairArr = new Pair[3];
        C1453030no2 c1453030no23 = this.a;
        if (c1453030no23 != null && (c1453160noF2 = c1453030no23.e) != null && c1453160noF2.LIZ) {
            str = "single_page";
        } else {
            str = "take_page";
        }
        pairArr[0] = TuplesKt.to("start_live_page_mode", str);
        C1453030no2 c1453030no24 = this.a;
        if (c1453030no24 != null && (c04ya3 = c1453030no24.a) != null && (activity2 = c04ya3.getActivity()) != null) {
            cls = activity2.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(cls, ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(5))) {
            str2 = "stream_reuse";
        } else {
            str2 = "none";
        }
        pairArr[1] = TuplesKt.to("special_mode", str2);
        C1453030no2 c1453030no25 = this.a;
        if (c1453030no25 != null && (c1453160noF = c1453030no25.e) != null && (bundle = c1453160noF.LJIIJ) != null) {
            boolValueOf = Boolean.valueOf(bundle.getBoolean("extra_live_restored", false));
        } else {
            boolValueOf = null;
        }
        pairArr[2] = TuplesKt.to("live_page_restore", String.valueOf(boolValueOf));
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_LIVE_BROADCAST_ACTIVITY_CREATE, MapsKt__MapsKt.mapOf(pairArr));
        C1453030no2 c1453030no26 = this.a;
        if (c1453030no26 != null && (c04ya2 = c1453030no26.a) != null) {
            activity = c04ya2.getActivity();
        } else {
            activity = null;
        }
        C1453030no2 c1453030no27 = this.a;
        if (c1453030no27 != null) {
            c1453160noF3 = (C1453160noF) c1453030no27.LIZJ();
        }
        PerformanceTestSettingKey<Integer> performanceTestSettingKey = PerformanceTestSettings.TEST_SCREEN_BRIGHTNESS;
        if (performanceTestSettingKey.getValue().intValue() > 0) {
            float fFloatValue = performanceTestSettingKey.getValue().floatValue() / 100.0f;
            if (activity != null && activity.getWindow() != null) {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                attributes.screenBrightness = fFloatValue;
                activity.getWindow().setAttributes(attributes);
            }
        }
        if (c1453160noF3 != null && c1453160noF3.LIZ) {
            if (C672700QKb.LIZIZ().booleanValue() && activity != null) {
                C672690QKa.LIZ(activity);
            }
        } else if (activity != null) {
            C672690QKa.LIZ(activity);
        }
        C1453030no2 c1453030no28 = this.a;
        if (c1453030no28 != null && (c04ya = c1453030no28.a) != null) {
            C279640Aqt.LIZIZ(c04ya);
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1303540juv.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(activity, this, 0), 10), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(103), 10));
        LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
        LiveBroadcastLifecycleMonitor.LIZLLL = true;
        LiveBroadcastLifecycleMonitor.LIZ();
        C936490aMu.LIZ();
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SHELL_FRAGMENT_CREATE);
        C1454060nph c1454060nph = C1454060nph.LIZ;
        if (c1454060nph.getValue().LIZJ) {
            long j = c1454060nph.getValue().LIZLLL;
            if (j > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delay release: ");
                sb.append(j);
                ALogger.i("【StartLive】", StringBuilderCache.release(sb));
                C1453030no2 c1453030no29 = this.a;
                if (c1453030no29 != null) {
                    RunnableC1453970npY r = this.b;
                    Intrinsics.checkNotNullParameter(r, "r");
                    c1453030no29.i.postDelayed(r, j);
                    return;
                }
                return;
            }
            this.b.run();
        }
    }
}

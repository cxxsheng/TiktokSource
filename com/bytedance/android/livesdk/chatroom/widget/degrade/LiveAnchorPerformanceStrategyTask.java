package com.bytedance.android.livesdk.chatroom.widget.degrade;

import X.C069Q;
import X.C638620OuX;
import X.InterfaceC15858062r;
import Y.AConsumerS102S0100000_15;
import Y.AObserverS237S0100000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveAnchorPerformanceStrategyTask extends BasePerformanceStrategyTask {
    public final CompositeDisposable LIZ;
    public InterfaceC15858062r LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;

    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
    public final boolean onTriggerEnhance(int i, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
        Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        return false;
    }

    public LiveAnchorPerformanceStrategyTask(CompositeDisposable compositeDisposable, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = compositeDisposable;
        this.LJ = true;
        this.LJFF = true;
        this.LJII = -1;
        dataCenter.observe("cmd_anchor_broadcast_start", new AObserverS237S0100000_3(this, 14));
    }

    public final void LIZ(int i, String str) {
        if (Intrinsics.areEqual(str, "anchor_degrade_level_two")) {
            this.LJIIIZ = System.currentTimeMillis();
        } else if (Intrinsics.areEqual(str, "anchor_degrade_recover")) {
            C069Q.LIZ((System.currentTimeMillis() - this.LJIIIZ) / 1000, true);
            this.LJIIIZ = 0L;
        }
        InterfaceC15858062r interfaceC15858062r = this.LIZIZ;
        if (interfaceC15858062r != null) {
            interfaceC15858062r.LIZ(i, str);
        }
    }

    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
    public final void onTriggerOrigin(Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
        Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LJFF = true;
        int i = this.LJII;
        if (i > 0 && this.LJI) {
            LIZ(i, "anchor_degrade_recover");
            this.LJI = false;
        }
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIIIIZZ = 0;
    }

    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
    public final boolean onTriggerDegrade(int i, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
        int videoFps;
        String str;
        Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LJIIIIZZ = i;
        String str2 = "";
        if (i == 1 && this.LJ) {
            String str3 = basePerformanceInfo.get("temperature");
            if (str3 == null) {
                str3 = "";
            }
            HashMap map = new HashMap();
            map.put("temperature", str3);
            if (Intrinsics.areEqual("live_take_detail", "live_take_page")) {
                str = "preview";
            } else {
                str = "living";
            }
            map.put("from_page", str);
            C069Q.LIZIZ("livesdk_live_take_high_temperature_warning", map);
            final int i2 = R.string.__res_0x7f118e99;
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0PsP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToastUtil.centerToastBySdk(i2, 1);
                }
            });
            ALogger.e("LiveAnchorDegradeTask", "level 1 toast show");
            this.LJ = false;
            Disposable disposable = this.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposableSubscribe = Observable.timer(10L, TimeUnit.MINUTES).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 389), 169));
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZ);
            this.LIZLLL = disposableSubscribe;
        }
        if (this.LJIIIIZZ == 2) {
            if (this.LJFF) {
                String str4 = basePerformanceInfo.get("ui_stall_rate");
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = basePerformanceInfo.get("preview_fps");
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = basePerformanceInfo.get("anchor_temperature_last_duration");
                if (str6 != null) {
                    str2 = str6;
                }
                HashMap map2 = new HashMap();
                map2.put("ui_stall_rate", str4);
                map2.put("fps_preview", str5);
                map2.put("duration", str2);
                C069Q.LIZIZ("livesdk_live_take_high_temperature_degrade_warning", map2);
                final int i3 = R.string.__res_0x7f118e9a;
                MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0PsP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToastUtil.centerToastBySdk(i3, 1);
                    }
                });
                ALogger.e("LiveAnchorDegradeTask", "level 2 toast show");
                this.LJFF = false;
            }
            Disposable disposable2 = this.LIZJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C638620OuX.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 390), 169));
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LIZ);
            this.LIZJ = disposableSubscribe2;
            LiveCore.Builder liveCoreBuilder = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).getLiveCoreBuilder();
            if (liveCoreBuilder != null) {
                videoFps = liveCoreBuilder.getVideoFps();
            } else {
                videoFps = -1;
            }
            this.LJII = videoFps;
            if (videoFps > 15) {
                if (videoFps <= 20) {
                    LIZ(15, "anchor_degrade_level_two");
                    this.LJI = true;
                } else {
                    LIZ(20, "anchor_degrade_level_two");
                    this.LJI = true;
                }
            }
        }
        monitor.updatePerformanceExecuteMonitor(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "anchor")), i);
        return true;
    }
}

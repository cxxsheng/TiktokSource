package com.bytedance.android.live.broadcast.bgbroadcast.game.volume;

import X.C1451070nks;
import X.C2035407rR;
import X.C438610H1s;
import X.InterfaceC1451230nl8;
import X.InterfaceC438620H1t;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeDetector;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.model.VolumeDetectConfig;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class VolumeDetector {
    public static VolumeDetectConfig LIZ;
    public static volatile boolean LIZIZ;
    public static boolean LIZJ = true;
    public static volatile int LIZLLL = -1;
    public static volatile int LJ;
    public static Disposable LJFF;
    public static Disposable LJI;
    public static Disposable LJII;
    public static Disposable LJIIIIZZ;
    public static boolean LJIIIZ;

    public static void LIZJ() {
        Disposable disposable = LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        LJFF = null;
        Disposable disposable2 = LJI;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LJI = null;
        LJ = 0;
    }

    static {
        VolumeDetectConfig value = new SSettingKey<VolumeDetectConfig>() { // from class: X.0nli
            {
                new VolumeDetectConfig(3, 3, 3, 3, 3);
                new VolumeDetectConfig(3, 3, 3, 3, 3);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        VolumeDetectConfig config = value;
        Intrinsics.checkNotNullParameter(config, "config");
        LIZ = config;
        LiveCore liveCore = C1451070nks.LIZ;
        InterfaceC1451230nl8 interfaceC1451230nl8 = new InterfaceC1451230nl8() { // from class: X.0nlA
            @Override // X.InterfaceC1451230nl8
            public final void LIZ() {
                VolumeDetector.LIZJ();
            }

            @Override // X.InterfaceC1451230nl8
            public final void LIZIZ() {
                VolumeDetector.LIZ();
            }
        };
        if (C1451070nks.LJ) {
            ArrayList<InterfaceC1451230nl8> arrayList = C1451070nks.LJI;
            if (!arrayList.contains(interfaceC1451230nl8)) {
                arrayList.add(interfaceC1451230nl8);
            }
        }
        C438610H1s.LIZIZ(new InterfaceC438620H1t() { // from class: X.0nlj
            @Override // X.InterfaceC438620H1t
            public final void LIZ() {
                VolumeDetector.LIZ();
            }

            @Override // X.InterfaceC438620H1t
            public final void LIZIZ() {
                VolumeDetector.LIZJ();
            }
        });
    }

    public static void LIZIZ() {
        VolumeDetectConfig volumeDetectConfig = LIZ;
        if (volumeDetectConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            volumeDetectConfig = null;
        }
        LJII = Observable.timer(volumeDetectConfig.getFirstCountDownDurationMinutes(), TimeUnit.MINUTES).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(27), 56), new AConsumerS117S0100000_30((Function1) AFLambdaS381S0000000_23.get$arr$(10), 56));
    }

    public static void LIZ() {
        if (!LIZIZ) {
            return;
        }
        Disposable disposable = LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        LJFF = RxBus.LIZJ().LIZIZ(C2035407rR.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(25), 56));
        Disposable disposable2 = LJI;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        VolumeDetectConfig volumeDetectConfig = LIZ;
        if (volumeDetectConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            volumeDetectConfig = null;
        }
        LJI = Observable.timer(volumeDetectConfig.getDetectIntervalSeconds(), TimeUnit.SECONDS).repeat(Long.MAX_VALUE).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(26), 56), new AConsumerS117S0100000_30((Function1) AFLambdaS381S0000000_23.get$arr$(9), 56));
    }
}

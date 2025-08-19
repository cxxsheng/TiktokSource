package com.bytedance.android.live.broadcast.commerce;

import X.C1427390n8g;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C1436040nMd;
import X.C1436050nMe;
import X.C638670Ouc;
import X.InterfaceC1432320nGd;
import X.InterfaceC638660Oub;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.LiveBroadcastBaseClientCopy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveCommerceEffectService implements InterfaceC638660Oub {
    public Disposable a;
    public Boolean b;
    public Boolean c;

    @Override // X.InterfaceC638660Oub
    public final void release() {
        Disposable disposable;
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC638660Oub
    public final boolean LIZJ() {
        if (Intrinsics.areEqual(C1436040nMd.LIZ.getValue().LIZIZ(), Boolean.TRUE)) {
            Boolean boolLIZ = InterfaceC1432320nGd.LJJJJI.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT);
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            return boolLIZ.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC638660Oub
    public final boolean LIZIZ() {
        boolean z;
        boolean z2;
        if (!new SSettingKey<Boolean>() { // from class: X.0nLg
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return false;
        }
        List<String> list = LiveEffectContext.LJII;
        LiveEffectContext liveEffectContextLIZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT);
        boolean z3 = !liveEffectContextLIZ.LIZ().getCurrentSticker(C1431860nFt.LIZ).isEmpty();
        boolean z4 = !liveEffectContextLIZ.LIZ().getCurrentSticker(C1431860nFt.LIZJ).isEmpty();
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = liveEffectContextLIZ.LIZ();
        String str = C1431860nFt.LJIIJ;
        boolean z5 = !iLiveEffectComposerManagerLIZ.getCurrentSticker(str).isEmpty();
        if (z5) {
            z5 = false;
            for (Sticker sticker : liveEffectContextLIZ.LIZ().getCurrentSticker(str)) {
                Iterator<String> it = sticker.getUpdateKeys().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!Intrinsics.areEqual(liveEffectContextLIZ.LIZ().LLLZLL(sticker.getEffectId(), it.next()), 0.0f)) {
                            z5 = true;
                            break;
                        }
                    }
                }
            }
        }
        boolean z6 = false;
        for (Sticker sticker2 : liveEffectContextLIZ.LIZ().getCurrentSticker("beauty")) {
            Iterator<String> it2 = sticker2.getUpdateKeys().iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (!Intrinsics.areEqual(liveEffectContextLIZ.LIZ().LLLZLL(sticker2.getEffectId(), it2.next()), 0.0f)) {
                        z6 = true;
                        break;
                    }
                }
            }
        }
        boolean z7 = false;
        for (Sticker sticker3 : liveEffectContextLIZ.LIZ().getCurrentSticker(C1431860nFt.LJIIIIZZ)) {
            Iterator<String> it3 = sticker3.getUpdateKeys().iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (!Intrinsics.areEqual(liveEffectContextLIZ.LIZ().LLLZLL(sticker3.getEffectId(), it3.next()), 0.0f)) {
                        z7 = true;
                        break;
                    }
                }
            }
        }
        if (!InterfaceC1432320nGd.LIZLLL.LIZ(liveEffectContextLIZ.LIZ).booleanValue()) {
            z7 = false;
        }
        boolean z8 = false;
        for (Sticker sticker4 : liveEffectContextLIZ.LIZ().getCurrentSticker("livebody")) {
            Iterator<String> it4 = sticker4.getUpdateKeys().iterator();
            while (true) {
                if (it4.hasNext()) {
                    if (!Intrinsics.areEqual(liveEffectContextLIZ.LIZ().LLLZLL(sticker4.getEffectId(), it4.next()), 0.0f)) {
                        z8 = true;
                        break;
                    }
                }
            }
        }
        if (!InterfaceC1432320nGd.LJIILLIIL.LIZ(liveEffectContextLIZ.LIZ).booleanValue()) {
            z8 = false;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (!z3 && !z6 && !z7 && !z5 && !z8) {
            z = false;
        } else {
            z = true;
        }
        rxBusLIZJ.LIZ(new C1427390n8g(z));
        if (!z3 && !z4 && !z6 && !z7 && !z5 && !z8) {
            z2 = false;
            if (liveEffectContextLIZ.LIZJ) {
                C1436050nMe.LJIIJ(true);
            }
        } else {
            z2 = true;
            if (!liveEffectContextLIZ.LIZJ) {
                C1436050nMe.LJIIJ(false);
            }
        }
        liveEffectContextLIZ.LIZJ = z2;
        return !z2;
    }

    @Override // X.InterfaceC638660Oub
    public final void LIZ(long j, boolean z) {
        String name;
        boolean zBooleanValue;
        boolean zBooleanValue2 = true;
        if (this.b == null) {
            this.b = Boolean.valueOf(LIZIZ());
        } else if (!(!Intrinsics.areEqual(r1, Boolean.valueOf(LIZIZ())))) {
            if (this.c == null) {
                this.c = Boolean.valueOf(LIZJ());
            } else if (!(!Intrinsics.areEqual(r1, Boolean.valueOf(LIZJ()))) && !z) {
                return;
            }
        }
        this.b = Boolean.valueOf(LIZIZ());
        this.c = Boolean.valueOf(LIZJ());
        List<String> list = LiveEffectContext.LJII;
        Sticker sticker = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZ));
        if (sticker == null || (name = sticker.getName()) == null) {
            name = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update commerce effect status, commerceEffectStatus: ");
        sb.append(this.b);
        sb.append(", commerceNoFilterStatus: ");
        sb.append(this.c);
        ALogger.d("COMMODITY_NO_FILTER", StringBuilderCache.release(sb));
        LiveBroadcastEffectApi liveBroadcastEffectApi = (LiveBroadcastEffectApi) LiveBroadcastBaseClientCopy.LIZ(LiveBroadcastEffectApi.class);
        Boolean bool = this.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Boolean bool2 = this.c;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        this.a = liveBroadcastEffectApi.uploadBeautyParams(j, name, -1, -1, -1, -1, zBooleanValue, zBooleanValue2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(39), 81), new AConsumerS117S0100000_30((Function1) AFLambdaS380S0000000_22.get$arr$(27), 81));
        RxBus rxBusLIZJ = RxBus.LIZJ();
        Boolean bool3 = this.b;
        if (bool3 != null) {
            bool3.booleanValue();
        }
        Boolean bool4 = this.c;
        if (bool4 != null) {
            bool4.booleanValue();
        }
        rxBusLIZJ.LIZ(new C638670Ouc());
    }
}

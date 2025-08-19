package com.bytedance.android.live.room.incentiveinfo.datamonitor;

import X.AbstractC1605180rlR;
import X.C1605150rlO;
import X.C1605160rlP;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import com.bytedance.android.live.base.model.message.ITrafficSceneMessage;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.incentiveinfo.model.CarouselTabType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AnchorTrafficSupportDataChangeMonitor extends AbstractC1605180rlR {
    public static final long o = LiveInfraSettingKeys.LIVE_FLOW_STIMULATE_CONFIG.getValue().LIZIZ;
    public final C1605160rlP h;
    public final HashMap<Long, C1605160rlP> i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<Long, Boolean> f6159m;
    public final HashMap<Long, Disposable> n;

    @Override // X.AbstractC1605180rlR
    public final List<String> LIZLLL() {
        return CollectionsKt__CollectionsJVMKt.listOf("WebcastTrafficSceneMessage");
    }

    public final void LJI(ITrafficSceneMessage iTrafficSceneMessage) {
        Long mType = iTrafficSceneMessage.getMType();
        if (mType != null) {
            long jLongValue = mType.longValue();
            HashMap<Long, Boolean> map = this.f6159m;
            Long lValueOf = Long.valueOf(jLongValue);
            Boolean bool = map.get(lValueOf);
            if (bool == null) {
                bool = Boolean.FALSE;
                map.put(lValueOf, bool);
            }
            if (!bool.booleanValue()) {
                this.f6159m.put(Long.valueOf(jLongValue), Boolean.TRUE);
                C1605160rlP c1605160rlP = this.i.get(Long.valueOf(jLongValue));
                if (c1605160rlP == null) {
                    c1605160rlP = this.h;
                }
                LJFF(C1605150rlO.LIZ(c1605160rlP));
                return;
            }
            C1605160rlP c1605160rlP2 = this.i.get(Long.valueOf(jLongValue));
            if (c1605160rlP2 == null) {
                c1605160rlP2 = this.h;
            }
            LJFF(C1605150rlO.LIZJ(c1605160rlP2));
        }
    }

    @Override // X.AbstractC1605180rlR
    public final void LJ(IMessage message) {
        Integer numValueOf;
        Long mType;
        long jLongValue;
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof ITrafficSceneMessage) {
            ITrafficSceneMessage iTrafficSceneMessage = (ITrafficSceneMessage) message;
            Long mType2 = iTrafficSceneMessage.getMType();
            if (mType2 != null) {
                long jLongValue2 = mType2.longValue();
                HashMap<Long, C1605160rlP> map = this.i;
                Long lValueOf = Long.valueOf(jLongValue2);
                C1605160rlP c1605160rlP = new C1605160rlP(CarouselTabType.ANCHOR_TRAFFIC_SUPPORT);
                c1605160rlP.LIZIZ = message;
                c1605160rlP.LIZLLL = iTrafficSceneMessage.getIcon();
                c1605160rlP.LJ = Integer.valueOf((int) jLongValue2);
                map.put(lValueOf, c1605160rlP);
            }
            Disposable disposable = this.n.get(iTrafficSceneMessage.getMType());
            if (disposable != null) {
                disposable.dispose();
            }
            if (Intrinsics.areEqual(iTrafficSceneMessage.isKeep(), Boolean.TRUE)) {
                Long status = iTrafficSceneMessage.getStatus();
                if (status != null && (numValueOf = Integer.valueOf((int) status.longValue())) != null) {
                    if (numValueOf.intValue() == 1) {
                        LJI(iTrafficSceneMessage);
                        return;
                    }
                    if (numValueOf.intValue() != 2 || (mType = iTrafficSceneMessage.getMType()) == null) {
                        return;
                    }
                    long jLongValue3 = mType.longValue();
                    HashMap<Long, Boolean> map2 = this.f6159m;
                    Long lValueOf2 = Long.valueOf(jLongValue3);
                    Boolean bool = map2.get(lValueOf2);
                    if (bool == null) {
                        bool = Boolean.FALSE;
                        map2.put(lValueOf2, bool);
                    }
                    if (!bool.booleanValue()) {
                        return;
                    }
                    C1605160rlP c1605160rlP2 = this.i.get(Long.valueOf(jLongValue3));
                    if (c1605160rlP2 == null) {
                        c1605160rlP2 = this.h;
                    }
                    LJFF(C1605150rlO.LIZ(c1605160rlP2));
                    HashMap<Long, Disposable> map3 = this.n;
                    Long mType3 = iTrafficSceneMessage.getMType();
                    if (mType3 != null) {
                        jLongValue = mType3.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long lValueOf3 = Long.valueOf(jLongValue);
                    Observable observableDelay = Observable.just("").delay(9500L, TimeUnit.MILLISECONDS);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Disposable disposableSubscribe = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(this, jLongValue3, 5), 61));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    LIZJ(disposableSubscribe);
                    map3.put(lValueOf3, disposableSubscribe);
                    return;
                }
                return;
            }
            Long mType4 = iTrafficSceneMessage.getMType();
            if (mType4 == null) {
                return;
            }
            long jLongValue4 = mType4.longValue();
            iTrafficSceneMessage.setStatus(1L);
            C1605160rlP c1605160rlP3 = this.i.get(Long.valueOf(jLongValue4));
            if (c1605160rlP3 != null) {
                c1605160rlP3.LIZIZ = message;
            }
            LJI(iTrafficSceneMessage);
            HashMap<Long, Disposable> map4 = this.n;
            Long lValueOf4 = Long.valueOf(jLongValue4);
            Observable observableDelay2 = Observable.just("").delay(o, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            Disposable disposableSubscribe2 = observableDelay2.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(message, this, jLongValue4, 0), 61));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            LIZJ(disposableSubscribe2);
            map4.put(lValueOf4, disposableSubscribe2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorTrafficSupportDataChangeMonitor(Context context, IRoom iRoom, DataCenter dataCenter) {
        super(context, iRoom, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.h = new C1605160rlP(CarouselTabType.ANCHOR_TRAFFIC_SUPPORT);
        this.i = new HashMap<>();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 31));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 32));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 33));
        this.f6159m = new HashMap<>();
        this.n = new HashMap<>();
    }
}

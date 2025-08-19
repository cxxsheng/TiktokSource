package com.bytedance.android.format.live.strategy;

import X.C1408840mel;
import X.C2277931DzA;
import X.C2278441Dzz;
import X.InterfaceC1162704Zy;
import X.InterfaceC1322440kPP;
import X.InterfaceC1662260tFV;
import X.InterfaceC2278411Dzw;
import Y.AConsumerS136S0100000_49;
import Y.AFunctionS480S0100000_49;
import com.bytedance.android.format.live.message.LiveMsgType;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatV2SwitchStreamStrategy implements InterfaceC1322440kPP {
    public final FormatLiveServiceLogic LIZ;
    public final Lazy LIZIZ;
    public final CopyOnWriteArrayList<Integer> LIZJ;
    public boolean LIZLLL;
    public Disposable LJ;

    @Override // X.InterfaceC1322440kPP
    public final void LIZ() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public FormatV2SwitchStreamStrategy(FormatLiveServiceLogic liveServiceLogic) {
        Intrinsics.checkNotNullParameter(liveServiceLogic, "liveServiceLogic");
        this.LIZ = liveServiceLogic;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 66));
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC1322440kPP
    public final void LIZLLL(FormatLiveMessageServiceLogic formatLiveMessageServiceLogic) {
        FormatUtil.LJIIZILJ("外流播放完毕，开始循环下一遍播放，清空上报列表");
        if (C1408840mel.LIZ.getValue().booleanValue() && formatLiveMessageServiceLogic != null) {
            String jSONString = FormatExtensionKtKt.toJSONString(new Object() { // from class: X.1E0s
            });
            C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_OfflineVideoPlayEnd.getType(), jSONString, formatLiveMessageServiceLogic.LJIJI(), null, System.currentTimeMillis());
            InterfaceC2278411Dzw interfaceC2278411DzwLJIIZILJ = formatLiveMessageServiceLogic.LJIIZILJ();
            if (interfaceC2278411DzwLJIIZILJ != null) {
                interfaceC2278411DzwLJIIZILJ.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), null);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send video finish message ");
            sb.append(FormatExtensionKtKt.toJSONString(c2278441Dzz));
            ALogger.i("FormatLiveMessageServiceLogic", StringBuilderCache.release(sb));
            FormatUtil.LJIIZILJ("切片结束播放，上报给server");
        }
        this.LIZJ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1322440kPP
    public final void LIZJ(InterfaceC1662260tFV interfaceC1662260tFV, FormatLiveMessageServiceLogic formatLiveMessageServiceLogic) {
        ?? EmptyList;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        List<FormatLiveRoom.TimelineEvent> playTimeLine;
        C2277931DzA c2277931DzA = (C2277931DzA) this.LIZIZ.getValue();
        if (c2277931DzA != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (playTimeLine = value.getPlayTimeLine()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : playTimeLine) {
                if (((FormatLiveRoom.TimelineEvent) obj).getEventType() == FormatLiveRoom.TimeLineEventType.Slice.getType()) {
                    arrayList.add(obj);
                }
            }
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                EmptyList.add(Long.valueOf(((FormatLiveRoom.TimelineEvent) it.next()).getStartTimestamp()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJ = Observable.interval(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).map(new AFunctionS480S0100000_49(new ALambdaS256S0300000_33(interfaceC1662260tFV, (InterfaceC1662260tFV) this, (FormatV2SwitchStreamStrategy) EmptyList, (List<Long>) 0), 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS271S0300000_49(this, formatLiveMessageServiceLogic, interfaceC1662260tFV, 5), 34));
    }

    @Override // X.InterfaceC1322440kPP
    public final void LIZIZ(InterfaceC1662260tFV interfaceC1662260tFV, FormatLiveMessageServiceLogic formatLiveMessageServiceLogic, IFormatLiveVideoApi iFormatLiveVideoApi, Function1<? super Long, Unit> switchCallback) {
        Intrinsics.checkNotNullParameter(switchCallback, "switchCallback");
        if (formatLiveMessageServiceLogic != null) {
            formatLiveMessageServiceLogic.LJJ(0);
            formatLiveMessageServiceLogic.LJJI();
        }
        switchCallback.invoke(0L);
    }
}

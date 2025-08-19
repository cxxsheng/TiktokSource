package com.bytedance.android.live.revlink.link.streaminteract.biz;

import X.AbstractC20997816zV;
import X.C07VH;
import X.C20900316jm;
import X.C20939316q4;
import X.C20974716vm;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1487320ohL;
import X.InterfaceC1641590siA;
import X.InterfaceC20900416jn;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkMicRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorLinkmicLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PushModeManagerService implements C07VH, InterfaceC20900416jn {
    public final InterfaceC1487320ohL a;
    public final InterfaceC1641590siA b;
    public final C20974716vm c;
    public final CompositeDisposable d;
    public Map<Long, String> e;
    public Map<Long, String> f;
    public Map<Long, String> g;
    public Map<Long, String> h;
    public int i;
    public int j;
    public long k;
    public final Lazy l;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.c;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.c;
    }

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.c;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(this.b.i91(C2482809hP.LIZ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 477)), this.d);
        LIZJ(this, this.c.LJ(), this.c.fR0(), this.c.HZ(), this.c.WH(), "start");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 709
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService.LIZ():void");
    }

    /* renamed from: com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ILinkerMessage, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, PushModeManagerService.class, "onLinkerMessage", "onLinkerMessage(Lcom/bytedance/android/livesdk/link/model/ILinkerMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ILinkerMessage iLinkerMessage) {
            invoke2(iLinkerMessage);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ILinkerMessage p0) {
            ILinkmicMediaParam linkmicMediaParam;
            ILinkmicMediaInfoBridge linkmicMediaInfo;
            Map<Long, String> pushStreamModeRTCMap;
            Map<Long, String> pushStreamModeLiveCoreMap;
            Map<Long, String> rtcInfoMap;
            IMultiAnchorLinkmicLiveCoreInfoBridge multiAnchorLiveCoreInfo;
            IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo;
            IMultiAnchorLinkmicLiveCoreInfoBridge multiAnchorLiveCoreInfo2;
            IMultiAnchorLinkMicRtcInfoBridge multiAnchorLinkMicRtcInfo2;
            Intrinsics.checkNotNullParameter(p0, "p0");
            PushModeManagerService pushModeManagerService = (PushModeManagerService) this.receiver;
            pushModeManagerService.getClass();
            ILinkerChangeMediaInfoContent linkerChangeMediaInfoContent = p0.getLinkerChangeMediaInfoContent();
            if (linkerChangeMediaInfoContent != null && (linkmicMediaParam = linkerChangeMediaInfoContent.getLinkmicMediaParam()) != null && (linkmicMediaInfo = linkmicMediaParam.getLinkmicMediaInfo()) != null) {
                IMultiRtcInfoBridge multiRtcInfo = linkmicMediaInfo.getMultiRtcInfo();
                Map<Long, String> liveCoreExtInfoMap = null;
                if (multiRtcInfo != null && (multiAnchorLinkMicRtcInfo2 = multiRtcInfo.getMultiAnchorLinkMicRtcInfo()) != null) {
                    pushStreamModeRTCMap = multiAnchorLinkMicRtcInfo2.getPushStreamModeRTCMap();
                } else {
                    pushStreamModeRTCMap = null;
                }
                IMultiLiveCoreInfoBridge multiLiveCoreInfo = linkmicMediaInfo.getMultiLiveCoreInfo();
                if (multiLiveCoreInfo != null && (multiAnchorLiveCoreInfo2 = multiLiveCoreInfo.getMultiAnchorLiveCoreInfo()) != null) {
                    pushStreamModeLiveCoreMap = multiAnchorLiveCoreInfo2.getPushStreamModeLiveCoreMap();
                } else {
                    pushStreamModeLiveCoreMap = null;
                }
                IMultiRtcInfoBridge multiRtcInfo2 = linkmicMediaInfo.getMultiRtcInfo();
                if (multiRtcInfo2 != null && (multiAnchorLinkMicRtcInfo = multiRtcInfo2.getMultiAnchorLinkMicRtcInfo()) != null) {
                    rtcInfoMap = multiAnchorLinkMicRtcInfo.getRtcInfoMap();
                } else {
                    rtcInfoMap = null;
                }
                IMultiLiveCoreInfoBridge multiLiveCoreInfo2 = linkmicMediaInfo.getMultiLiveCoreInfo();
                if (multiLiveCoreInfo2 != null && (multiAnchorLiveCoreInfo = multiLiveCoreInfo2.getMultiAnchorLiveCoreInfo()) != null) {
                    liveCoreExtInfoMap = multiAnchorLiveCoreInfo.getLiveCoreExtInfoMap();
                }
                PushModeManagerService.LIZJ(pushModeManagerService, pushStreamModeRTCMap, pushStreamModeLiveCoreMap, rtcInfoMap, liveCoreExtInfoMap, "linker_message");
            }
        }
    }

    public PushModeManagerService(InterfaceC1487320ohL revRoomService, InterfaceC1641590siA messageService, C20974716vm context) {
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = revRoomService;
        this.b = messageService;
        this.c = context;
        this.d = new CompositeDisposable();
        this.i = -1;
        this.j = -1;
        this.k = -1L;
        this.l = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, BuildConfig.VERSION_CODE));
    }

    public static void LIZJ(PushModeManagerService pushModeManagerService, Map map, Map map2, Map map3, Map map4, String source) {
        Map map5;
        Map map6;
        String str;
        String str2;
        pushModeManagerService.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        if (map != null) {
            pushModeManagerService.g = map;
        }
        if (map2 != null) {
            pushModeManagerService.h = map2;
        }
        if (map3 != null) {
            pushModeManagerService.e = map3;
        }
        if (map4 != null) {
            pushModeManagerService.f = map4;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC20997816zV[]{new AbstractC20997816zV() { // from class: X.16zs
        }, new AbstractC20997816zV() { // from class: X.16zb
        }, new AbstractC20997816zV() { // from class: X.16ze
        }, new AbstractC20997816zV() { // from class: X.16zc
        }, new AbstractC20997816zV() { // from class: X.16zd
        }, new AbstractC20997816zV() { // from class: X.16za
        }, new AbstractC20997816zV() { // from class: X.16zp
        }, new AbstractC20997816zV() { // from class: X.16zq
        }, new AbstractC20997816zV() { // from class: X.16zf
        }, new AbstractC20997816zV() { // from class: X.16zg
        }, new AbstractC20997816zV() { // from class: X.16zh
        }, new AbstractC20997816zV() { // from class: X.16zi
        }, new AbstractC20997816zV() { // from class: X.16zk
        }, new AbstractC20997816zV() { // from class: X.16zj
        }, new AbstractC20997816zV() { // from class: X.16zl
        }, new AbstractC20997816zV() { // from class: X.16zn
        }, new AbstractC20997816zV() { // from class: X.16zm
        }, new AbstractC20997816zV() { // from class: X.16zo
        }, new AbstractC20997816zV() { // from class: X.16zr
        }}).iterator();
        while (true) {
            map5 = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC20997816zV abstractC20997816zV = (AbstractC20997816zV) it.next();
            if (!Intrinsics.areEqual(abstractC20997816zV, new AbstractC20997816zV() { // from class: X.16zs
            }) && (map2 == null || (str = (String) map2.get(Long.valueOf(abstractC20997816zV.LIZ))) == null || str.length() == 0 || map == null || (str2 = (String) map.get(Long.valueOf(abstractC20997816zV.LIZ))) == null || str2.length() == 0)) {
                arrayList.add(Integer.valueOf(abstractC20997816zV.LIZ));
            }
        }
        if (arrayList.size() != 0) {
            C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(pushModeManagerService);
            if (map2 != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Map.Entry entry : map2.entrySet()) {
                    linkedHashMap.put(Long.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
                }
                map6 = MapsKt__MapsKt.toMap(linkedHashMap);
            } else {
                map6 = null;
            }
            if (map != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Map.Entry entry2 : map.entrySet()) {
                    linkedHashMap2.put(Long.valueOf(((Number) entry2.getKey()).longValue()), entry2.getValue());
                }
                map5 = MapsKt__MapsKt.toMap(linkedHashMap2);
            }
            c20939316q4LJJJJI.getClass();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("live_core_data", String.valueOf(map6));
            linkedHashMap3.put("rtc_data", String.valueOf(map5));
            linkedHashMap3.put("miss_mode", arrayList);
            linkedHashMap3.put("source", source);
            linkedHashMap3.put("log_id", "");
            c20939316q4LJJJJI.LJJJJIZL("miss_live_core_rtc_data", linkedHashMap3);
        }
        pushModeManagerService.LIZ();
    }
}

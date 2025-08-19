package com.bytedance.android.live.revlink.link.infra.rtcbiz;

import X.C07VH;
import X.C0ZSE;
import X.C14P6;
import X.C183P;
import X.C20864816e3;
import X.C20870416ex;
import X.C20875716fo;
import X.C20878816gJ;
import X.C20937516pm;
import X.C21223317um;
import X.C785470Uko;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1487320ohL;
import X.InterfaceC20873116fO;
import X.InterfaceC20894716is;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import Y.AObjectS521S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RTCBizManagerService extends C20878816gJ implements C07VH, InterfaceC20873116fO {
    public final InterfaceC1487320ohL a;
    public final InterfaceC20901816k1 b;
    public final InterfaceC20923716nY c;
    public final C20937516pm d;
    public final CompositeDisposable e;
    public final C20875716fo f;
    public final Map<String, C14P6> g;
    public final InterfaceC1162204Zt<Map<String, C14P6>> h;
    public final InterfaceC1162704Zy<C785470Uko> i;
    public boolean j;
    public String k;
    public Map<String, Boolean> l;

    @Override // X.InterfaceC20873116fO
    public final InterfaceC1162204Zt<Map<String, C14P6>> Ic1() {
        return this.h;
    }

    @Override // X.InterfaceC20873116fO
    public final InterfaceC1162704Zy<C785470Uko> qe1() {
        return this.i;
    }

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZJ(4, "RTCBizManagerService", "onStop", null);
        ((LinkedHashMap) this.g).clear();
        this.h.setValue(this.g);
        this.e.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZJ(4, "RTCBizManagerService", "onStart", null);
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(this, 118)).getSecond(), this.e);
        DisposableKt.bind(C0ZSE.LIZIZ(this.d.Zk1(), new AnonymousClass2(this)), this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.Map] */
    public final void LJIIZILJ() {
        ?? EmptyMap;
        InterfaceC1162304Zu interfaceC1162304ZuIc1 = this.f.Ic1();
        if (this.j) {
            String str = this.k;
            EmptyMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(str, new C14P6(str)));
        } else {
            Map<String, Boolean> map = this.l;
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                    if (entry.getValue().booleanValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    EmptyMap.put(entry2.getKey(), new C14P6((String) entry2.getKey()));
                }
            } else {
                EmptyMap = MapsKt__MapsKt.emptyMap();
            }
        }
        interfaceC1162304ZuIc1.setValue(EmptyMap);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCBizManagerService$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Map<String, ? extends Boolean>, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, RTCBizManagerService.class, "onFrameRenderStateChange", "onFrameRenderStateChange(Ljava/util/Map;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Boolean> map) {
            invoke2((Map<String, Boolean>) map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Map<String, Boolean> map) {
            RTCBizManagerService rTCBizManagerService = (RTCBizManagerService) this.receiver;
            rTCBizManagerService.getClass();
            if (map != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFrameRenderStateChange with renderState: ");
                sb.append(map);
                sb.append(" and stack: ");
                sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
                C21223317um.LIZJ(4, "RTCBizManagerService", StringBuilderCache.release(sb), null);
                rTCBizManagerService.l = map;
                if (C20864816e3.LIZ()) {
                    InterfaceC1162204Zt<Map<String, C14P6>> interfaceC1162204ZtIc1 = rTCBizManagerService.f.Ic1();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                        if (entry.getValue().booleanValue()) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        linkedHashMap2.put(entry2.getKey(), new C14P6((String) entry2.getKey()));
                    }
                    interfaceC1162204ZtIc1.setValue(linkedHashMap2);
                    return;
                }
                rTCBizManagerService.LJIIZILJ();
            }
        }
    }

    public final void LJIILL(C20870416ex launchParam) {
        String strY30;
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        if (C20864816e3.LIZ()) {
            return;
        }
        boolean z = true;
        if (launchParam.LIZ != 1) {
            z = false;
        }
        this.j = z;
        InterfaceC20894716is interfaceC20894716isLLLLLJLJLL = this.b.LLLLLJLJLL();
        if (interfaceC20894716isLLLLLJLJLL != null) {
            strY30 = interfaceC20894716isLLLLLJLJLL.y30();
        } else {
            strY30 = null;
        }
        this.k = String.valueOf(strY30);
        LJIIZILJ();
    }

    public RTCBizManagerService(InterfaceC1487320ohL roomService, InterfaceC20901816k1 linkInstanceService, InterfaceC20923716nY anchorRtcManager) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(anchorRtcManager, "anchorRtcManager");
        this.a = roomService;
        this.b = linkInstanceService;
        this.c = anchorRtcManager;
        C20937516pm c20937516pm = new C20937516pm(roomService, linkInstanceService);
        this.d = c20937516pm;
        this.e = new CompositeDisposable();
        C20875716fo c20875716fo = new C20875716fo(c20937516pm.bl1());
        this.f = c20875716fo;
        this.g = new LinkedHashMap();
        this.h = c20875716fo.Ic1();
        this.i = c20875716fo.b;
        this.k = "";
    }
}

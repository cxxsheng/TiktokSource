package com.bytedance.android.ec.yata.event.core;

import X.C0E62;
import X.C0E68;
import X.C0E6Y;
import X.C1F1V;
import X.C1F1W;
import X.C1F1Y;
import X.C1GLU;
import X.C2301791EwY;
import X.C2304191F1a;
import X.C358760DvD;
import X.C363060E5d;
import X.C363390E6k;
import X.C363660E7l;
import X.InterfaceC20318814Vr;
import X.InterfaceC20326114Ym;
import X.InterfaceC363410E6m;
import X.InterfaceC363500E6v;
import com.bytedance.android.ec.yata.chain.ability.ChainExprHelper$createExprAbilityInternal$1;
import com.bytedance.android.ec.yata.chain.trigger.EventDebugInfo;
import com.bytedance.android.ec.yata.chain.trigger.PipDataNode;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.executor.YataExecutor;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.ability.adjust.adjust.AdjustCoreHelperKt;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataEventCenterV1 extends AbsYataEventCenter {
    public C1GLU LJI;
    public final ConcurrentHashMap<String, InterfaceC20318814Vr> LJII = new ConcurrentHashMap<>();
    public final ChainExprHelper$createExprAbilityInternal$1 LJIIIIZZ = new ChainExprHelper$createExprAbilityInternal$1(new SlcExprContext(new SlcExprCacheManager(1000)));
    public final YataExecutor LJIIIZ;
    public final IYaTaInstance LJIIJ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final IExprFunctionAbility LIZLLL() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final IYaTaInstance LJ() {
        return this.LJIIJ;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final InterfaceC20326114Ym LJFF() {
        return this.LJIIIZ;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final C1GLU LJI() {
        return this.LJI;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LIZIZ() {
        this.LJIIIZ.destroy();
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LJIIJJI(C1GLU c1glu) {
        this.LJI = c1glu;
    }

    public YataEventCenterV1(IYaTaInstance iYaTaInstance) {
        this.LJIIJ = iYaTaInstance;
        InterfaceC20326114Ym.LIZ.getClass();
        this.LJIIIZ = new YataExecutor();
        LJIIIZ();
        LJIIJ();
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LJII(C363390E6k c363390E6k) {
        EventDebugInfo eventDebugInfo;
        C358760DvD c358760DvD;
        InterfaceC363410E6m nodeInfo;
        NodeData nodeData;
        Map<String, List<C363060E5d>> mapLJII;
        List list;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        C0E68 c0e68 = new C0E68(string, c363390E6k);
        IYaTaInstance iYaTaInstance = c363390E6k.LIZ;
        String str = c363390E6k.LIZJ;
        Map<String, Object> map = c363390E6k.LJ;
        YataSDK.INSTANCE.getClass();
        if (YataSDK.LIZIZ() && iYaTaInstance.LJII != null) {
            eventDebugInfo = new EventDebugInfo(new LinkedHashMap());
        } else {
            eventDebugInfo = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C2301791EwY c2301791EwY = new C2301791EwY(iYaTaInstance, jCurrentTimeMillis, str, linkedHashMap, linkedHashMap2, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), new ArrayList(), eventDebugInfo);
        if (map != null) {
            linkedHashMap2.putAll(map);
            linkedHashMap.putAll(map);
        }
        C1F1V c1f1v = new C1F1V(c363390E6k.LIZ, string, c363390E6k.LIZJ, c363390E6k.LIZIZ, new C1F1W(c363390E6k.LIZLLL, null, new PipDataNode(null, c363390E6k.LJ, null, null), c2301791EwY), new C2304191F1a(), c363390E6k.LJFF, c363390E6k.LJI, c363390E6k.LJIIIIZZ);
        C1GLU c1glu = this.LJI;
        if (c1glu == null || (c358760DvD = c1glu.LIZ(c0e68)) == null) {
            c358760DvD = new C358760DvD(false);
        }
        if (c358760DvD.LIZ) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(c363390E6k, 99);
            yaTaLog.getClass();
            YaTaLog.LJI("EventCenter", aLambdaS838S0100000_7);
            C1F1Y c1f1y = c363390E6k.LJIIIIZZ;
            if (c1f1y != null) {
                c1f1y.LJIIJ(c0e68);
            }
            InterfaceC363500E6v interfaceC363500E6v = this.LJIIJ.LJII;
            if (interfaceC363500E6v != null) {
                interfaceC363500E6v.LJIIJ(c0e68);
                return;
            }
            return;
        }
        C1F1Y c1f1y2 = c363390E6k.LJIIIIZZ;
        if (c1f1y2 != null) {
            c1f1y2.LJ(c0e68);
        }
        InterfaceC363500E6v interfaceC363500E6v2 = this.LJIIJ.LJII;
        if (interfaceC363500E6v2 != null) {
            interfaceC363500E6v2.LJ(c0e68);
        }
        LIZ(new C363660E7l(2102, "EVENT_MIS_TRIGGER"), c363390E6k);
        YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
        ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50((C0E62) c1f1v, 57);
        yaTaLog2.getClass();
        YaTaLog.LJI("EventCenter", aLambdaS881S0100000_50);
        String str2 = c1f1v.LJIIIIZZ.LIZIZ;
        C0E6Y c0e6yLJIJI = c1f1v.LJIJI();
        if (c0e6yLJIJI != null && (nodeInfo = c0e6yLJIJI.getNodeInfo()) != null && (nodeData = nodeInfo.getNodeData()) != null && (mapLJII = nodeData.LJII()) != null && (list = mapLJII.get(str2)) != null && !list.isEmpty()) {
            if (AdjustCoreHelperKt.LIZJ(list)) {
                YaTaLog.LJI("EventCenter", new ALambdaS881S0100000_50((C0E62) c1f1v, 58));
                c1f1v.LJJIJIL(this.LJIIJ.LJIJJ().LIZIZ());
            }
            LJIIL(c1f1v, list);
        }
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LJIIIIZZ(String str, InterfaceC20318814Vr interfaceC20318814Vr) {
        this.LJII.put(str, interfaceC20318814Vr);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(X.C0E62 r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.event.core.YataEventCenterV1.LJIIL(X.0E62, java.util.List):void");
    }
}

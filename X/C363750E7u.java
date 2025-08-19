package X;

import android.os.Handler;
import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.event.ability.adjust.adjust.AdjustCoreHelperKt;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0E7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363750E7u extends AbsYataEventCenter {
    public final C363770E7w LJI;
    public final InterfaceC20326114Ym LJII;
    public final IYaTaInstance LJIIIIZZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final C1GLU LJI() {
        return null;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final IYaTaInstance LJ() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final InterfaceC20326114Ym LJFF() {
        return this.LJII;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final IExprFunctionAbility LIZLLL() {
        Lazy lazy = this.LJI.LIZJ;
        KProperty[] kPropertyArr = C363770E7w.LJIIIZ;
        return (IExprFunctionAbility) lazy.getValue();
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LIZIZ() {
        C363770E7w c363770E7w = this.LJI;
        c363770E7w.LIZJ().destroy();
        Lazy lazy = c363770E7w.LIZLLL;
        KProperty[] kPropertyArr = C363770E7w.LJIIIZ;
        QmiHandler.removeCallbacksAndMessages2((Handler) lazy.getValue(), null);
        c363770E7w.LJ = true;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LJIIJJI(final C1GLU c1glu) {
        if (c1glu == null) {
            this.LJI.LJII = null;
        } else {
            this.LJI.LJII = new C1GLP() { // from class: X.1GLR
                @Override // X.C1GLP
                public final C1GLQ LIZ(C1GLK c1glk) {
                    Object obj;
                    C1GLU c1glu2 = c1glu;
                    C1GLH c1glh = c1glk.LIZLLL;
                    String str = c1glh.LIZJ;
                    Map<Object, Object> map = c1glh.LIZ.LIZLLL;
                    if (map != null && (obj = map.get("event_input_params")) != null) {
                        return new C1GLQ(c1glu2.LIZ(new C0E68(str, (C363390E6k) obj)).LIZ);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ec.yata.event.common.EventInputParams");
                }
            };
        }
    }

    public C363750E7u(IYaTaInstance iYaTaInstance) {
        this.LJIIIIZZ = iYaTaInstance;
        C363770E7w c363770E7w = new C363770E7w(iYaTaInstance.getBizCode(), new C1GLS(iYaTaInstance));
        this.LJI = c363770E7w;
        this.LJII = c363770E7w.LIZJ();
        LJIIIZ();
        LJIIJ();
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0E7y] */
    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LJII(final C363390E6k c363390E6k) {
        String str;
        C0E6Y c0e6yLJIIZILJ;
        InterfaceC363410E6m nodeInfo;
        NodeData nodeData;
        Map<String, List<C363060E5d>> mapLJII;
        final List<C363060E5d> list;
        IYaTaInstance iYaTaInstance = this.LJIIIIZZ;
        if (iYaTaInstance.LJIILJJIL.LJIILIIL && iYaTaInstance.LJIIL && Intrinsics.areEqual(c363390E6k.LJFF, "slice")) {
            C363660E7l c363660E7l = new C363660E7l(900011, "CUSTOM_RECEIVE_CHAIN_IN_REFRESH_FRAME");
            c363660E7l.LJIILJJIL = "p1";
            c363660E7l.LJIIIIZZ.put("error_level", "p1");
            LIZ(c363660E7l, c363390E6k);
            return;
        }
        LIZ(new C363660E7l(2102, "EVENT_MIS_TRIGGER"), c363390E6k);
        String str2 = c363390E6k.LIZLLL;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && (str = c363390E6k.LIZJ) != null && str.length() != 0 && 0 == 0 && (c0e6yLJIIZILJ = c363390E6k.LIZ.LJIIZILJ(c363390E6k.LIZJ)) != null && (nodeInfo = c0e6yLJIIZILJ.getNodeInfo()) != null && (nodeData = nodeInfo.getNodeData()) != null && (mapLJII = nodeData.LJII()) != null && (list = mapLJII.get(str2)) != null && !list.isEmpty()) {
            LJIIL(c363390E6k, list);
            this.LJI.LJI.LIZ(new C1GLJ(c363390E6k.LIZLLL, list, c363390E6k.LJ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_input_params", c363390E6k)), c363390E6k.LJFF, c363390E6k.LJI, c363390E6k.LJII, new C1GLM() { // from class: X.0E7y
                @Override // X.C1GLM
                public void onEventFinish(EventContext eventContext) {
                    C363780E7x c363780E7x = new C363780E7x(this.LIZ.LJIIIIZZ, eventContext);
                    C1F1Y c1f1y = c363390E6k.LJIIIIZZ;
                    if (c1f1y != null) {
                        c1f1y.onEventFinish(c363780E7x);
                    }
                    InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJIIIIZZ.LJII;
                    if (interfaceC363500E6v != null) {
                        interfaceC363500E6v.onEventFinish(c363780E7x);
                    }
                }

                @Override // X.C1GLM
                public void onEventStart(EventContext eventContext) {
                    C363780E7x c363780E7x = new C363780E7x(this.LIZ.LJIIIIZZ, eventContext);
                    C1F1Y c1f1y = c363390E6k.LJIIIIZZ;
                    if (c1f1y != null) {
                        c1f1y.onEventStart(c363780E7x);
                    }
                    InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJIIIIZZ.LJII;
                    if (interfaceC363500E6v != null) {
                        interfaceC363500E6v.onEventStart(c363780E7x);
                    }
                }

                @Override // X.C1GLM
                public final void LIZIZ(C1GLK c1glk) {
                    Object obj;
                    C1GLH c1glh = c1glk.LIZLLL;
                    String str3 = c1glh.LIZJ;
                    Map<Object, Object> map = c1glh.LIZ.LIZLLL;
                    if (map != null && (obj = map.get("event_input_params")) != null) {
                        C0E68 c0e68 = new C0E68(str3, (C363390E6k) obj);
                        C1F1Y c1f1y = c363390E6k.LJIIIIZZ;
                        if (c1f1y != null) {
                            c1f1y.LJIIJ(c0e68);
                        }
                        InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJIIIIZZ.LJII;
                        if (interfaceC363500E6v != null) {
                            interfaceC363500E6v.LJIIJ(c0e68);
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ec.yata.event.common.EventInputParams");
                }

                @Override // X.C1GLM
                public final void LIZ(C1GLK c1glk) {
                    Object obj;
                    C363750E7u c363750E7u = this.LIZ;
                    List list2 = list;
                    c363750E7u.getClass();
                    YataProtocol yataProtocolLIZ = null;
                    if (AdjustCoreHelperKt.LIZJ(list2)) {
                        YataProtocol yataProtocolLIZIZ = c363750E7u.LJIIIIZZ.LJIJJ().LIZIZ();
                        if (yataProtocolLIZIZ != null) {
                            yataProtocolLIZ = yataProtocolLIZIZ.LIZJ(2);
                        }
                        c1glk.LIZLLL.LIZLLL.put("empty_adjust_rollback_protocol", yataProtocolLIZ);
                    }
                    C1GLH c1glh = c1glk.LIZLLL;
                    String str3 = c1glh.LIZJ;
                    Map<Object, Object> map = c1glh.LIZ.LIZLLL;
                    if (map != null && (obj = map.get("event_input_params")) != null) {
                        C0E68 c0e68 = new C0E68(str3, (C363390E6k) obj);
                        C1F1Y c1f1y = c363390E6k.LJIIIIZZ;
                        if (c1f1y != null) {
                            c1f1y.LJ(c0e68);
                        }
                        InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJIIIIZZ.LJII;
                        if (interfaceC363500E6v != null) {
                            interfaceC363500E6v.LJ(c0e68);
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ec.yata.event.common.EventInputParams");
                }
            }));
        }
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsYataEventCenter
    public final void LJIIIIZZ(final String str, final InterfaceC20318814Vr interfaceC20318814Vr) {
        C363770E7w c363770E7w = this.LJI;
        final IYaTaInstance iYaTaInstance = this.LJIIIIZZ;
        c363770E7w.LIZ.put(str, new AbstractC20318614Vp(iYaTaInstance, str, interfaceC20318814Vr) { // from class: X.14Vq
            public final C14O3 LIZIZ;
            public final IYaTaInstance LIZJ;
            public final InterfaceC20318814Vr LIZLLL;

            @Override // X.AbstractC20318614Vp
            public final C14O3 LIZ() {
                return this.LIZIZ;
            }

            @Override // X.AbstractC20318614Vp
            public final void LIZIZ(EventContext eventContext, Function1<? super C0E66, Unit> function1) {
                this.LIZLLL.LIZIZ(new C363780E7x(this.LIZJ, eventContext), function1);
            }

            {
                super(str);
                this.LIZJ = iYaTaInstance;
                this.LIZLLL = interfaceC20318814Vr;
                this.LIZIZ = new C14O3(interfaceC20318814Vr.LIZ().LIZ, interfaceC20318814Vr.LIZ().LIZIZ);
            }
        });
    }

    public final void LJIIL(C363390E6k c363390E6k, List<C363060E5d> list) {
        List<C363060E5d> listLJ;
        List<C363060E5d> listLIZ;
        C359060Dvh c359060DvhLJIIIIZZ;
        C359060Dvh c359060DvhLJIIIIZZ2;
        if (list != null) {
            if (list.contains(null)) {
                YataErrorManager yataErrorManagerLIZLLL = this.LJIIIIZZ.LIZLLL();
                C363660E7l c363660E7lLIZIZ = C363640E7j.LIZIZ();
                c363660E7lLIZIZ.LIZ("event_null_crash");
                C363340E6f.LIZIZ(c363660E7lLIZIZ, c363390E6k);
                c363660E7lLIZIZ.LJIIIZ = true;
                c363660E7lLIZIZ.LJIIJ = "事件链解析兼容性问题 31.0.0版本修复 高版本要做兼容处理  事件链对应的内容中不能配置事件为null";
                c363660E7lLIZIZ.LJIIJJI = true;
                yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZIZ);
                return;
            }
            for (C363060E5d c363060E5d : list) {
                if (c363060E5d != null && (c359060DvhLJIIIIZZ2 = c363060E5d.LJIIIIZZ()) != null) {
                    listLJ = c359060DvhLJIIIIZZ2.LJ();
                } else {
                    listLJ = null;
                }
                LJIIL(c363390E6k, listLJ);
                if (c363060E5d != null && (c359060DvhLJIIIIZZ = c363060E5d.LJIIIIZZ()) != null) {
                    listLIZ = c359060DvhLJIIIIZZ.LIZ();
                } else {
                    listLIZ = null;
                }
                LJIIL(c363390E6k, listLIZ);
            }
        }
    }
}

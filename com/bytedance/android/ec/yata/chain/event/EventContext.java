package com.bytedance.android.ec.yata.chain.event;

import X.AbstractC20318614Vp;
import X.AbstractC400460FgH;
import X.C0E66;
import X.C0E67;
import X.C14O3;
import X.C1GLK;
import X.C1GLN;
import X.C363640E7j;
import X.C363660E7l;
import X.C363760E7v;
import X.C363770E7w;
import X.InterfaceC1757550vjC;
import com.bytedance.android.ec.yata.chain.trigger.EventDebugInfo;
import com.bytedance.android.ec.yata.chain.trigger.PipDataNode;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS106S1000000_8;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class EventContext {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public C0E66 LJFF;
    public Map<String, ? extends Object> LJI;
    public final C363770E7w LJII;
    public final InterfaceC1757550vjC LJIIIIZZ;
    public final C1GLK LJIIIZ;
    public final EventDebugInfo LJIIJ;
    public final AbstractC400460FgH LJIIJJI;
    public final PipDataNode LJIIL;

    public final void LIZIZ(Function1<? super C0E66, Unit> function1) {
        ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(this, function1, 7);
        try {
            this.LJII.LJFF.onEventStart(this);
            LIZJ(aLambdaS480S0200000_7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.cha5.ev.EventContext", "execute$yata_event_release", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZIZ = this.LJII.LIZIZ();
            if (yataErrorManagerLIZIZ != null) {
                C363660E7l c363660E7lLJ = C363640E7j.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ);
                sb.append("_crash");
                c363660E7lLJ.LIZ(StringBuilderCache.release(sb));
                C1GLN.LIZ(c363660E7lLJ, this);
                c363660E7lLJ.LJ(e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZIZ);
                sb2.append("原子事件执行Crash");
                String strRelease = StringBuilderCache.release(sb2);
                c363660E7lLJ.LJIIIZ = true;
                c363660E7lLJ.LJIIJ = strRelease;
                yataErrorManagerLIZIZ.LIZIZ(c363660E7lLJ);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("crash=");
            sb3.append(e.getMessage());
            aLambdaS480S0200000_7.invoke(C0E67.LIZIZ(false, false, StringBuilderCache.release(sb3), e, 51));
        }
    }

    public final void LIZJ(Function1<? super C0E66, Unit> function1) {
        boolean z;
        boolean z2;
        String str;
        YataErrorManager yataErrorManagerLIZIZ;
        String eventName = this.LJIIIIZZ.getEventName();
        if (eventName != null && !StringsKt__StringsKt.isBlank(eventName)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YataErrorManager yataErrorManagerLIZIZ2 = this.LJII.LIZIZ();
            if (yataErrorManagerLIZIZ2 != null) {
                C363660E7l c363660E7l = new C363660E7l(2203, "EVENT_TYPE_EMPTY_ERROR");
                c363660E7l.LIZJ();
                c363660E7l.LIZ("event_type_empty");
                C1GLN.LIZ(c363660E7l, this);
                c363660E7l.LJIIIZ = true;
                c363660E7l.LJIIJ = "事件的type为空";
                yataErrorManagerLIZIZ2.LIZIZ(c363660E7l);
            }
            function1.invoke(C0E67.LIZIZ(true, false, "event_type_empty", null, 58));
            return;
        }
        AbstractC20318614Vp abstractC20318614Vp = (AbstractC20318614Vp) ((LinkedHashMap) this.LJII.LIZ).get(eventName);
        if (abstractC20318614Vp == null) {
            YataErrorManager yataErrorManagerLIZIZ3 = this.LJII.LIZIZ();
            if (yataErrorManagerLIZIZ3 != null) {
                C363660E7l c363660E7l2 = new C363660E7l(2001, "EVENT_SUBSCRIBE_NOT_FOUND");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot_find_event-");
                sb.append(eventName);
                c363660E7l2.LIZ(StringBuilderCache.release(sb));
                C1GLN.LIZ(c363660E7l2, this);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("事件找不到:");
                sb2.append(eventName);
                String strRelease = StringBuilderCache.release(sb2);
                c363660E7l2.LJIIIZ = true;
                c363660E7l2.LJIIJ = strRelease;
                yataErrorManagerLIZIZ3.LIZIZ(c363660E7l2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cannot_find_event-");
            sb3.append(eventName);
            function1.invoke(C0E67.LIZIZ(true, false, StringBuilderCache.release(sb3), null, 58));
            return;
        }
        Map<String, Object> mapLIZIZ = this.LJIIJJI.LIZIZ();
        String strLIZIZ = this.LJIIIIZZ.LIZIZ();
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            str = "empty";
        } else {
            Lazy lazy = this.LJII.LIZJ;
            KProperty[] kPropertyArr = C363770E7w.LJIIIZ;
            YataExprResult yataExprResultEvaluate = ((IExprFunctionAbility) lazy.getValue()).evaluate(strLIZIZ, mapLIZIZ);
            if (yataExprResultEvaluate.LIZ && (yataErrorManagerLIZIZ = this.LJII.LIZIZ()) != null) {
                C363660E7l c363660E7lLJI = C363640E7j.LJI();
                c363660E7lLJI.LIZ("event_control_flow_expr_throwable");
                C1GLN.LIZ(c363660E7lLJI, this);
                c363660E7lLJI.LJFF(yataExprResultEvaluate);
                c363660E7lLJI.LJIIIZ = true;
                c363660E7lLJI.LJIIJ = "表达式执行异常";
                yataErrorManagerLIZIZ.LIZIZ(c363660E7lLJI);
            }
            Object obj = yataExprResultEvaluate.LIZJ;
            if (!(obj instanceof String)) {
                obj = null;
            }
            str = (String) obj;
        }
        EventDebugInfo eventDebugInfo = this.LJIIJ;
        if (eventDebugInfo != null) {
            eventDebugInfo.addDebugInfo("event_control_flow", new ALambdaS106S1000000_8(str, 0));
        }
        if (str == null) {
            str = "empty";
        }
        if (Intrinsics.areEqual(str, "empty")) {
            LIZ(abstractC20318614Vp, mapLIZIZ, function1);
            return;
        }
        if (Intrinsics.areEqual(str, "block")) {
            function1.invoke(C0E67.LIZIZ(true, true, "event_control_flow=block", null, 56));
            return;
        }
        if (Intrinsics.areEqual(str, "cancel_success")) {
            function1.invoke(C0E67.LIZJ(false, null, null, 7));
            return;
        }
        if (Intrinsics.areEqual(str, "cancel_failed")) {
            function1.invoke(C0E67.LIZIZ(false, true, "event_control_flow=cancel_failed", null, 56));
            return;
        }
        YataErrorManager yataErrorManagerLIZIZ4 = this.LJII.LIZIZ();
        if (yataErrorManagerLIZIZ4 != null) {
            C363660E7l c363660E7lLJII = C363640E7j.LJII();
            c363660E7lLJII.LIZ("event_control_flow_not_in_enum");
            C1GLN.LIZ(c363660E7lLJII, this);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("event_control_flow:");
            sb4.append(this.LJIIIIZZ.LIZIZ());
            sb4.append("  result:");
            sb4.append(str);
            c363660E7lLJII.LJIIIIZZ("error_msg", StringBuilderCache.release(sb4));
            c363660E7lLJII.LJIIIZ = true;
            c363660E7lLJII.LJIIJ = "表达式执行结果类型不匹配";
            yataErrorManagerLIZIZ4.LIZIZ(c363660E7lLJII);
        }
        LIZ(abstractC20318614Vp, mapLIZIZ, function1);
    }

    public final void LIZ(AbstractC20318614Vp abstractC20318614Vp, Map<String, ? extends Object> map, Function1<? super C0E66, Unit> function1) {
        C14O3 c14o3LIZ = abstractC20318614Vp.LIZ();
        Map<String, ? extends Object> mapLIZ = this.LJIIIIZZ.LIZ();
        if (mapLIZ == null) {
            this.LJI = null;
        } else if (mapLIZ.isEmpty()) {
            this.LJI = MapsKt__MapsKt.emptyMap();
        } else if (c14o3LIZ.LIZ) {
            this.LJI = C363760E7v.LIZ(this, mapLIZ, map, c14o3LIZ.LIZIZ);
        } else {
            this.LJI = mapLIZ;
        }
        abstractC20318614Vp.LIZIZ(this, new ALambdaS925S0100000_41(function1, 1));
    }

    public EventContext(C363770E7w c363770E7w, InterfaceC1757550vjC interfaceC1757550vjC, C1GLK c1glk, EventDebugInfo eventDebugInfo, AbstractC400460FgH abstractC400460FgH, PipDataNode pipDataNode) {
        this.LJII = c363770E7w;
        this.LJIIIIZZ = interfaceC1757550vjC;
        this.LJIIIZ = c1glk;
        this.LJIIJ = eventDebugInfo;
        this.LJIIJJI = abstractC400460FgH;
        this.LJIIL = pipDataNode;
        this.LIZ = c1glk.LIZLLL.LIZ.LIZ;
        this.LIZIZ = interfaceC1757550vjC.getEventName();
        this.LIZJ = c1glk.LIZLLL.LIZJ;
        this.LIZLLL = c1glk.LIZJ;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this.LJ = string;
    }
}

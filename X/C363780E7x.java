package X;

import android.view.View;
import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.chain.trigger.EventDebugInfo;
import com.bytedance.android.ec.yata.chain.trigger.PipDataNode;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0E7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363780E7x extends C0E62 {
    public final C363390E6k LIZJ;
    public final C363800E7z LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final IYaTaInstance LJI;
    public final EventContext LJII;

    @Override // X.C0E62
    public final void LJJIJIIJI(C0E66 c0e66) {
    }

    @Override // X.C0E62
    public final String LJIIIZ() {
        return this.LJ;
    }

    @Override // X.C0E62
    public final IYaTaInstance LJIILIIL() {
        return this.LJI;
    }

    @Override // X.C0E62
    public final String LJIILL() {
        return this.LJFF;
    }

    @Override // X.C0E62
    public final Map<String, Object> LJ() {
        return this.LIZLLL.LIZIZ();
    }

    @Override // X.C0E62
    public final String LJFF() {
        return this.LJII.LJ;
    }

    @Override // X.C0E62
    public final String LJI() {
        return this.LJII.LIZLLL;
    }

    @Override // X.C0E62
    public final String LJII() {
        return this.LJII.LIZJ;
    }

    @Override // X.C0E62
    public final Map<String, Object> LJIIIIZZ() {
        return this.LIZLLL.LIZ;
    }

    @Override // X.C0E62
    public final C0E66 LJIIL() {
        return this.LJII.LJFF;
    }

    @Override // X.C0E62
    public final Map<String, Object> LJIILLIIL() {
        return this.LIZLLL.LJ;
    }

    @Override // X.C0E62
    public final String LJIJ() {
        return this.LIZJ.LIZLLL;
    }

    @Override // X.C0E62
    public final String LJIJJ() {
        return this.LIZJ.LIZJ;
    }

    @Override // X.C0E62
    public final View LJIJJLI() {
        return this.LIZJ.LIZIZ;
    }

    @Override // X.C0E62
    public final Map<String, Object> LJJII() {
        return this.LJII.LJI;
    }

    @Override // X.C0E62
    public final C1F1Y LJIL() {
        YaTaLog.INSTANCE.getClass();
        YaTaLog.LIZIZ("EventInputV2", "getTriggerListener V1独有，V2模式下不应该被调用到");
        return null;
    }

    @Override // X.C0E62
    public final long LJJ() {
        return this.LJII.LJIIIZ.LIZLLL.LIZIZ;
    }

    @Override // X.C0E62
    public final C363060E5d LJJI() {
        InterfaceC1757550vjC interfaceC1757550vjC = this.LJII.LJIIIIZZ;
        if (!(interfaceC1757550vjC instanceof C363060E5d)) {
            interfaceC1757550vjC = null;
        }
        return (C363060E5d) interfaceC1757550vjC;
    }

    @Override // X.C0E62
    public final void LJJIIZ() {
        C363800E7z c363800E7z = this.LIZLLL;
        c363800E7z.getClass();
        c363800E7z.LJI = new ArrayList();
    }

    @Override // X.C0E62
    public final C0E62 LIZLLL() throws Exception {
        YaTaLog.INSTANCE.getClass();
        YaTaLog.LIZIZ("EventInputV2", "buildNextInput V1独有，V2模式下不应该被调用到");
        throw new Exception("buildNextInput V1独有，V2模式下不应该被调用到");
    }

    @Override // X.C0E62
    public final YataProtocol LJIIJJI() {
        Object obj = this.LJII.LJIIIZ.LIZLLL.LIZLLL.get("empty_adjust_rollback_protocol");
        if (!(obj instanceof YataProtocol)) {
            obj = null;
        }
        return (YataProtocol) obj;
    }

    @Override // X.C0E62
    @Deprecated(message = "废弃, 历史老逻辑，不要用，很容易出错", replaceWith = @ReplaceWith(expression = "getBizTriggerParams()", imports = {}))
    public final Object LJIILJJIL() {
        EventContext eventContext = this.LJII;
        eventContext.getClass();
        C1F1X c1f1x = PipDataNode.Companion;
        PipDataNode pipDataNode = eventContext.LJIIL;
        c1f1x.getClass();
        PipDataNode pipDataNodeLIZIZ = C1F1X.LIZIZ(pipDataNode);
        if (pipDataNodeLIZIZ != null) {
            return pipDataNodeLIZIZ.getData();
        }
        return null;
    }

    @Override // X.C0E62
    public final void LJJIIZI(Map<String, ? extends Object> map) {
        this.LIZLLL.LIZIZ = map;
    }

    @Override // X.C0E62
    public final void LJJIJ(Map<String, ? extends Object> map) {
        this.LIZLLL.LJFF = map;
    }

    @Override // X.C0E62
    public final Object LJIIJ(String str) {
        EventDebugInfo eventDebugInfo = this.LJII.LJIIJ;
        if (eventDebugInfo != null) {
            return eventDebugInfo.getDebugInfo(str);
        }
        return null;
    }

    @Override // X.C0E62
    public final void LJJIIJ(Map<String, ? extends Object> map) {
        Map<String, Object> map2 = this.LIZLLL.LIZ;
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        map2.putAll(map);
    }

    @Override // X.C0E62
    public final void LJJIIJZLJL(Map<String, ? extends Object> map) {
        Map<String, Object> map2 = this.LIZLLL.LJ;
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        map2.putAll(map);
    }

    @Override // X.C0E62
    public final void LJJIJIIJIL(C363060E5d c363060E5d) {
        YaTaLog.INSTANCE.getClass();
        YaTaLog.LIZIZ("EventInputV2", "updateYataEvent V1独有，V2模式下不应该被调用到");
    }

    @Override // X.C0E62
    public final void LIZIZ(String str, Function0<? extends Object> function0) {
        EventDebugInfo eventDebugInfo = this.LJII.LJIIJ;
        if (eventDebugInfo != null) {
            eventDebugInfo.addDebugInfo(str, function0);
        }
    }

    @Override // X.C0E62
    @Deprecated(message = "废弃, 历史老逻辑，不要用，很容易出错")
    public final void LIZJ(Object obj, String str) {
        EventContext eventContext = this.LJII;
        eventContext.getClass();
        PipDataNode pipDataNode = new PipDataNode(str, obj, null, null);
        C1F1X c1f1x = PipDataNode.Companion;
        PipDataNode pipDataNode2 = eventContext.LJIIL;
        c1f1x.getClass();
        C1F1X.LIZ(pipDataNode2, pipDataNode);
    }

    public C363780E7x(IYaTaInstance iYaTaInstance, EventContext eventContext) {
        this.LJI = iYaTaInstance;
        this.LJII = eventContext;
        C363390E6k c363390E6kLIZ = C1GLT.LIZ(eventContext);
        this.LIZJ = c363390E6kLIZ;
        AbstractC400460FgH abstractC400460FgH = eventContext.LJIIJJI;
        if (abstractC400460FgH != null) {
            this.LIZLLL = (C363800E7z) abstractC400460FgH;
            this.LJ = c363390E6kLIZ.LJFF;
            this.LJFF = c363390E6kLIZ.LJI;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ec.yata.event.core2.TriggerParamsV2");
    }

    @Override // X.C0E62
    public final void LIZ(Boolean bool, Boolean bool2, boolean z) {
        this.LIZLLL.LJI.add(MapsKt__MapsKt.mapOf(TuplesKt.to("filter", bool), TuplesKt.to("match_node", bool2), TuplesKt.to("res", Boolean.valueOf(z))));
    }
}

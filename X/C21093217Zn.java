package X;

import Y.AObjectS506S0100000_27;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Zn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21093217Zn {
    public static final C1634510sWk LIZ(C17NE c17ne, Context context) {
        Object scope;
        InterfaceC1605870rmY interfaceC1605870rmY;
        C11I3 c11i3 = new C11I3();
        if (c17ne != null) {
            Map<String, Object> map = c11i3.LIZ;
            C21093317Zo c21093317Zo = C21093317Zo.LIZ;
            c21093317Zo.getClass();
            map.put(((AioCallContext.Key) C21093317Zo.LIZJ.getValue(c21093317Zo, C21093317Zo.LIZIZ[0])).getName(), c17ne);
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
        if (!(interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) || (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) == null || (scope = interfaceC1605870rmY.getScope()) == null) {
            scope = C904340ZSz.LIZ;
        }
        if (scope != null) {
            c11i3.LIZ.put(C21093317Zo.LIZ.LIZIZ().getName(), scope);
        }
        if (context != null) {
            c11i3.LIZ.put(C21093317Zo.LIZ.LIZ().getName(), context);
        }
        return C21069417Qj.LIZ(c11i3);
    }

    public static final Pair<Disposable, C21133517gI> LIZIZ(InterfaceC21135617gd bridge, C17NE<?> c17ne, Context context, Function0<? extends View> getHybridView) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(getHybridView, "getHybridView");
        C21133517gI c21133517gI = new C21133517gI(bridge, LIZ(c17ne, context), new AObjectS506S0100000_27(LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(getHybridView, ReportExperiment.MASK_REPORT)), 12));
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC21093617Zr.class);
        if (objLJFF != null) {
            ((InterfaceC21093617Zr) objLJFF).LJIIZILJ(c21133517gI);
            return TuplesKt.to(Disposables.INSTANCE.fromAction(new AObjectS521S0100000_43(c21133517gI, 241)), c21133517gI);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.container.api.IAioLinkRpcService");
    }
}

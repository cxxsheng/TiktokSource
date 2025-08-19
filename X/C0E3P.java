package X;

import android.os.SystemClock;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;

/* renamed from: X.0E3P, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3P implements Function4<Integer, Integer, Integer, Integer, Unit> {
    public final /* synthetic */ SlcScrollElementViewManager a;

    public C0E3P(SlcScrollElementViewManager slcScrollElementViewManager) {
        this.a = slcScrollElementViewManager;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        final int iIntValue = num.intValue();
        final int iIntValue2 = num2.intValue();
        num3.intValue();
        num4.intValue();
        SlcScrollElementViewManager slcScrollElementViewManager = this.a;
        final IAction iAction = slcScrollElementViewManager.M4;
        if (iAction != null) {
            C359560DwV c359560DwV = slcScrollElementViewManager.N4;
            if (c359560DwV == null) {
                c359560DwV = new C359560DwV();
                slcScrollElementViewManager.N4 = c359560DwV;
            }
            long scrollCallbackThreshold = iAction.getScrollCallbackThreshold();
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager$onScrollListener$1$invoke$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    SlcScrollElementViewManager slcScrollElementViewManager2 = this.this$0.a;
                    slcScrollElementViewManager2.getTemplateContext().dispatchAction(iAction, slcScrollElementViewManager2.getView(), slcScrollElementViewManager2.getDataCtx(), MapsKt__MapsKt.mapOf(TuplesKt.to("slc_scroll_offset_x", Integer.valueOf(iIntValue)), TuplesKt.to("slc_scroll_offset_y", Integer.valueOf(iIntValue2))));
                    return Unit.INSTANCE;
                }
            };
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - c359560DwV.LIZ >= scrollCallbackThreshold) {
                function0.invoke();
                c359560DwV.LIZ = jElapsedRealtime;
            }
        }
        return Unit.INSTANCE;
    }
}

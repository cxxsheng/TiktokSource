package X;

import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.LynxContext;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2288971Ebs {
    public static final boolean LIZ(LynxContext lynxContext) {
        Intrinsics.checkNotNullParameter(lynxContext, "<this>");
        ThreadStrategyForRendering threadStrategyForRendering = lynxContext.getLynxView().getThreadStrategyForRendering();
        if (threadStrategyForRendering == null) {
            return false;
        }
        if (threadStrategyForRendering != ThreadStrategyForRendering.MOST_ON_TASM && threadStrategyForRendering != ThreadStrategyForRendering.MULTI_THREADS) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(boolean z, LynxContext lynxContext) {
        Intrinsics.checkNotNullParameter(lynxContext, "<this>");
        Boolean value = Boolean.valueOf(z);
        Intrinsics.checkNotNullParameter(value, "value");
        if (lynxContext.getContextData() == null) {
            lynxContext.setContextData(MapsKt__MapsKt.hashMapOf(TuplesKt.to("__is_no_diff", value)));
            return;
        }
        HashMap contextData = lynxContext.getContextData();
        Intrinsics.checkNotNullExpressionValue(contextData, "getContextData(...)");
        contextData.put("__is_no_diff", value);
    }
}

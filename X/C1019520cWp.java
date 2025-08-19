package X;

import android.content.Context;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1019520cWp {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LIZ(Context context, Collection<Integer> layouts, Function0<Boolean> canContinue) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(layouts, "layouts");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        if (context instanceof C0QLV) {
            C0QLV c0qlv = (C0QLV) context;
            InterfaceC1017790cU2 inflater = c0qlv.getInflater();
            if (inflater instanceof AbstractC673860QOn) {
                C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                Iterator<Integer> it = layouts.iterator();
                while (it.hasNext()) {
                    int iIntValue = it.next().intValue();
                    Lazy lazy = SearchPerformanceHelper.LIZ;
                    if (!c0qlv.getInflater().hasView(iIntValue)) {
                        c673850QOmLJ.LIZ(iIntValue, 1);
                    }
                }
                if (inflater instanceof InterfaceC1168900gPl) {
                    ((InterfaceC1168900gPl) inflater).LIZJ(c673850QOmLJ, canContinue);
                    return true;
                }
            }
        }
        return false;
    }
}

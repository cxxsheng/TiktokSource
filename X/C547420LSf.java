package X;

import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* renamed from: X.0LSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547420LSf {
    public static final List LIZ(List list, FunctionReferenceImpl functionReferenceImpl, List list2) {
        final String name = functionReferenceImpl.getName();
        final ALambdaS890S0100000_6 aLambdaS890S0100000_6 = new ALambdaS890S0100000_6(list2, 686);
        return CollectionsKt___CollectionsKt.sortedWith(list, new Comparator<T>() { // from class: X.0LSc
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Number) aLambdaS890S0100000_6.invoke(((InterfaceC547400LSd) t2).providePrioritySceneInfo().get(name))).intValue()), Integer.valueOf(((Number) aLambdaS890S0100000_6.invoke(((InterfaceC547400LSd) t3).providePrioritySceneInfo().get(name))).intValue()));
            }
        });
    }
}

package X;

import Y.AObjectS303S0100000_12;
import Y.AObjectS313S0100000_22;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0ZgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909990ZgA<T, R extends T> {
    public static final /* synthetic */ int LIZJ = 0;
    public final KClass<R> LIZ;
    public final List<Function1<T, Boolean>> LIZIZ;

    public C909990ZgA() {
        throw null;
    }

    public C909990ZgA(KClass kClass) {
        this.LIZ = kClass;
        this.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new AObjectS313S0100000_22(this, 6));
    }

    public final void LIZIZ(Function1 predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.LIZIZ.add(new AObjectS303S0100000_12(predicate, 27));
    }

    public final boolean LIZ(T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        List<Function1<T, Boolean>> list = this.LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((Boolean) ((Function1) it.next()).invoke(value)).booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }
}

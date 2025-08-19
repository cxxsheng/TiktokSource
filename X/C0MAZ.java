package X;

import com.bytedance.creativex.mediaimport.repository.api.MultivariateOperator;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAZ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAZ extends AbstractC567930M9c {
    public final String LIZIZ;
    public final MultivariateOperator LIZJ;
    public final String[] LIZLLL;

    @Override // X.AbstractC567930M9c
    public final String[] LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC567930M9c
    public final AbstractC567930M9c LIZLLL() {
        String column = this.LIZIZ;
        MultivariateOperator operator = this.LIZJ;
        String[] values = this.LIZLLL;
        Intrinsics.checkNotNullParameter(column, "column");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(values, "values");
        return new C0MAZ(column, operator, values);
    }

    public final int hashCode() {
        return (((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + Arrays.hashCode(this.LIZLLL);
    }

    @Override // X.AbstractC567930M9c
    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(this.LIZJ.getOption());
        sb.append(' ');
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        Iterator<Integer> it = ArraysKt___ArraysKt.getIndices(this.LIZLLL).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (iNextInt == 0) {
                sb2.append("(?");
            } else if (iNextInt == ArraysKt___ArraysKt.getLastIndex(this.LIZLLL)) {
                sb2.append(",?)");
            } else {
                sb2.append(",?");
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0MAZ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.creativex.mediaimport.repository.api.MultivariateOperatorSelection");
        C0MAZ c0maz = (C0MAZ) obj;
        if (Intrinsics.areEqual(this.LIZIZ, c0maz.LIZIZ) && this.LIZJ == c0maz.LIZJ && Arrays.equals(this.LIZLLL, c0maz.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C0MAZ(String column, MultivariateOperator operator, String[] values) {
        Intrinsics.checkNotNullParameter(column, "column");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(values, "values");
        this.LIZIZ = column;
        this.LIZJ = operator;
        this.LIZLLL = values;
    }
}

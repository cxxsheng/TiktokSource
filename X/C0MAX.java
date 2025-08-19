package X;

import com.bytedance.creativex.mediaimport.repository.api.BinaryOperator;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAX extends AbstractC567930M9c {
    public final String LIZIZ;
    public final BinaryOperator LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MAX)) {
            return false;
        }
        C0MAX c0max = (C0MAX) obj;
        return Intrinsics.areEqual(this.LIZIZ, c0max.LIZIZ) && this.LIZJ == c0max.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0max.LIZLLL) && Intrinsics.areEqual(this.LJ, c0max.LJ);
    }

    public final int hashCode() {
        return (((((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    @Override // X.AbstractC567930M9c
    public final String[] LIZIZ() {
        return new String[]{this.LIZLLL, this.LJ};
    }

    @Override // X.AbstractC567930M9c
    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(this.LIZJ.getOption());
        sb.append(" ? and ?");
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC567930M9c
    public final AbstractC567930M9c LIZLLL() {
        String column = this.LIZIZ;
        BinaryOperator operator = this.LIZJ;
        String first = this.LIZLLL;
        String second = this.LJ;
        Intrinsics.checkNotNullParameter(column, "column");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        return new C0MAX(column, operator, first, second);
    }

    public C0MAX(String column, BinaryOperator operator, String first, String second) {
        Intrinsics.checkNotNullParameter(column, "column");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        this.LIZIZ = column;
        this.LIZJ = operator;
        this.LIZLLL = first;
        this.LJ = second;
    }
}

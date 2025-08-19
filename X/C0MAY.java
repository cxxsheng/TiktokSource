package X;

import com.bytedance.creativex.mediaimport.repository.api.UnaryOperator;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAY extends AbstractC567930M9c {
    public final String LIZIZ;
    public final UnaryOperator LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MAY)) {
            return false;
        }
        C0MAY c0may = (C0MAY) obj;
        return Intrinsics.areEqual(this.LIZIZ, c0may.LIZIZ) && this.LIZJ == c0may.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0may.LIZLLL);
    }

    public final int hashCode() {
        return (((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    @Override // X.AbstractC567930M9c
    public final String[] LIZIZ() {
        return new String[]{this.LIZLLL};
    }

    @Override // X.AbstractC567930M9c
    public final AbstractC567930M9c LIZLLL() {
        String column = this.LIZIZ;
        UnaryOperator operator = this.LIZJ;
        String value = this.LIZLLL;
        Intrinsics.checkNotNullParameter(column, "column");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(value, "value");
        return new C0MAY(column, operator, value);
    }

    @Override // X.AbstractC567930M9c
    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(this.LIZJ.getOption());
        sb.append(" ?");
        return StringBuilderCache.release(sb);
    }

    public C0MAY(String column, UnaryOperator operator, String value) {
        Intrinsics.checkNotNullParameter(column, "column");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ = column;
        this.LIZJ = operator;
        this.LIZLLL = value;
    }
}

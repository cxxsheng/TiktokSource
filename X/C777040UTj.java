package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.middle.ECSearchIntermediateBottomRequestPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777040UTj {
    public final int LIZ;
    public final String LIZIZ;
    public final ECSearchIntermediateBottomRequestPresenter.ResultType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777040UTj)) {
            return false;
        }
        C777040UTj c777040UTj = (C777040UTj) obj;
        return this.LIZ == c777040UTj.LIZ && Intrinsics.areEqual(this.LIZIZ, c777040UTj.LIZIZ) && this.LIZJ == c777040UTj.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777040UTj(int i, String str, ECSearchIntermediateBottomRequestPresenter.ResultType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = type;
    }
}

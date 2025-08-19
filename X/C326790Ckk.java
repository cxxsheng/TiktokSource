package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ckk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326790Ckk {
    public final boolean LIZ;
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C326790Ckk)) {
            return false;
        }
        C326790Ckk c326790Ckk = (C326790Ckk) obj;
        return this.LIZ == c326790Ckk.LIZ && Intrinsics.areEqual(this.LIZIZ, c326790Ckk.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollapseInfo(collapseDetail=");
        sb.append(this.LIZ);
        sb.append(", collapseIgnoreList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C326790Ckk() {
        this(false, null);
    }

    public C326790Ckk(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}

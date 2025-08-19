package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.tab2.tab_layout.DiffType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10SM, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10SM {
    public final DiffType LIZ;
    public final C10SJ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10SM)) {
            return false;
        }
        C10SM c10sm = (C10SM) obj;
        return this.LIZ == c10sm.LIZ && Intrinsics.areEqual(this.LIZIZ, c10sm.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C10SJ c10sj = this.LIZIZ;
        return iHashCode + (c10sj == null ? 0 : c10sj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiffItemResult(diffType=");
        sb.append(this.LIZ);
        sb.append(", newItemState=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10SM(DiffType diffType, C10SJ c10sj) {
        Intrinsics.checkNotNullParameter(diffType, "diffType");
        this.LIZ = diffType;
        this.LIZIZ = c10sj;
    }
}

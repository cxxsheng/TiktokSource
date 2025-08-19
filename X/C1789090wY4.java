package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789090wY4 implements InterfaceC348701Gw {
    public final Long LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1789090wY4)) {
            return false;
        }
        C1789090wY4 c1789090wY4 = (C1789090wY4) obj;
        return Intrinsics.areEqual(this.LIZ, c1789090wY4.LIZ) && this.LIZIZ == c1789090wY4.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1789090wY4.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = l == null ? 0 : l.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PzJournalCTagsEntity(id=");
        sb.append(this.LIZ);
        sb.append(", journalId=");
        sb.append(this.LIZIZ);
        sb.append(", tag=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1789090wY4(long j, Long l, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = l;
        this.LIZIZ = j;
        this.LIZJ = tag;
    }
}

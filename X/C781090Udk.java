package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781090Udk {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public C781090Udk() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781090Udk)) {
            return false;
        }
        C781090Udk c781090Udk = (C781090Udk) obj;
        return this.LIZ == c781090Udk.LIZ && Intrinsics.areEqual(this.LIZIZ, c781090Udk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781090Udk.LIZJ) && this.LIZLLL == c781090Udk.LIZLLL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCutTemplateItem(id=");
        sb.append(this.LIZ);
        sb.append(", authorId=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", itemType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C781090Udk(int i) {
        this(-1L, null, "not_set", -1);
    }

    public C781090Udk(long j, String str, String str2, int i) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}

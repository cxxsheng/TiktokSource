package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17St, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21075617St implements Comparable<C21075617St> {
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final C21075617St h;
    public static final C21075617St i;
    public static final C21075617St j;
    public static final C21075617St k;
    public static final C21075617St l;
    public final long a;
    public static final C21075517Ss b = new C21075517Ss();
    public static final C21075617St g = new C21075617St(0);

    public /* synthetic */ C21075617St() {
        throw null;
    }

    public final int hashCode() {
        long j2 = this.a;
        return (int) (j2 ^ (j2 >>> 32));
    }

    static {
        long j2 = 1000;
        c = j2;
        long j3 = 60000;
        d = j3;
        long j4 = 3600000;
        e = j4;
        long j5 = 86400000;
        f = j5;
        h = new C21075617St(j2);
        i = new C21075617St(j3);
        j = new C21075617St(j4);
        k = new C21075617St(j5);
        l = new C21075617St(j5 * 7);
    }

    public final String toString() {
        long j2 = this.a;
        if (j2 == 0) {
            return "0s";
        }
        long j3 = e;
        if (j2 % j3 == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a / j3);
            sb.append('h');
            return StringBuilderCache.release(sb);
        }
        long j4 = d;
        if (j2 % j4 == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.a / j4);
            sb2.append('m');
            return StringBuilderCache.release(sb2);
        }
        long j5 = c;
        if (j2 % j5 == 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.a / j5);
            sb3.append('s');
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.a);
        sb4.append("ms");
        return StringBuilderCache.release(sb4);
    }

    public C21075617St(long j2) {
        this.a = j2;
    }

    @Override // java.lang.Comparable
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C21075617St other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.compare(this.a, other.a);
    }

    public final C21075617St LIZJ(C21075617St rhs) {
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C21075617St(this.a - rhs.a);
    }

    public final C21075617St LIZLLL(C21075617St rhs) {
        Intrinsics.checkNotNullParameter(rhs, "rhs");
        return new C21075617St(this.a + rhs.a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C21075617St)) {
            return super.equals(obj);
        }
        if (this.a == ((C21075617St) obj).a) {
            return true;
        }
        return false;
    }
}

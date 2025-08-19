package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2380421I0f {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        return i + ((int) ((j2 >>> 32) ^ j2));
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.monitor.base.Trace");
        C2380421I0f c2380421I0f = (C2380421I0f) obj;
        if (this.LIZ == c2380421I0f.LIZ && this.LIZIZ == c2380421I0f.LIZIZ) {
            return true;
        }
        return false;
    }

    public C2380421I0f(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j + j2;
    }
}

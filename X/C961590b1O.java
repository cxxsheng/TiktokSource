package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961590b1O {
    public final C961580b1N LIZ;
    public final int LIZIZ;

    public C961590b1O() {
        this(null, 3, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961590b1O)) {
            return false;
        }
        C961590b1O c961590b1O = (C961590b1O) obj;
        return Intrinsics.areEqual(this.LIZ, c961590b1O.LIZ) && this.LIZIZ == c961590b1O.LIZIZ;
    }

    public final int hashCode() {
        C961580b1N c961580b1N = this.LIZ;
        return ((c961580b1N == null ? 0 : c961580b1N.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Options(deepPreloadOptions=");
        sb.append(this.LIZ);
        sb.append(", allowPreloadMaxCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961590b1O(C961580b1N c961580b1N, int i) {
        this.LIZ = c961580b1N;
        this.LIZIZ = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C961590b1O(C961580b1N c961580b1N, int i, int i2) {
        int i3;
        c961580b1N = (i & 1) != 0 ? null : c961580b1N;
        if ((i & 2) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        this(c961580b1N, i3);
    }
}

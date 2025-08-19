package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yrd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891620Yrd {
    public final C0YWK LIZ;
    public final Function1<String, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C891620Yrd)) {
            return false;
        }
        C891620Yrd c891620Yrd = (C891620Yrd) obj;
        return Intrinsics.areEqual(this.LIZ, c891620Yrd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c891620Yrd.LIZIZ);
    }

    public final int hashCode() {
        C0YWK c0ywk = this.LIZ;
        int iHashCode = (c0ywk == null ? 0 : c0ywk.hashCode()) * 31;
        Function1<String, Integer> function1 = this.LIZIZ;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreLoadMoreConfig(loadMoreFunc=");
        sb.append(this.LIZ);
        sb.append(", remainCountFunc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C891620Yrd() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C891620Yrd(C0YWK c0ywk, Function1<? super String, Integer> function1) {
        this.LIZ = c0ywk;
        this.LIZIZ = function1;
    }
}

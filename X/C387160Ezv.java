package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ezv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387160Ezv {
    public final long LIZ;
    public final InterfaceC387050Ezk LIZIZ;

    public C387160Ezv() {
        long jLIZLLL = C0FB9.LIZLLL(4284900966L);
        float f = 0;
        C388680F5r c388680F5r = new C388680F5r(f, f, f, f);
        this.LIZ = jLIZLLL;
        this.LIZIZ = c388680F5r;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = C0FBA.LJIIIIZZ;
        return (ULong.m2052hashCodeimpl(j) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OverscrollConfiguration(glowColor=");
        sb.append((Object) C0FBA.LJII(this.LIZ));
        sb.append(", drawPadding=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C387160Ezv.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        C387160Ezv c387160Ezv = (C387160Ezv) obj;
        long j = this.LIZ;
        long j2 = c387160Ezv.LIZ;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && Intrinsics.areEqual(this.LIZIZ, c387160Ezv.LIZIZ)) {
            return true;
        }
        return false;
    }
}

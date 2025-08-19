package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536040pxv {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1536040pxv)) {
            return false;
        }
        C1536040pxv c1536040pxv = (C1536040pxv) obj;
        return Intrinsics.areEqual(this.LIZ, c1536040pxv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1536040pxv.LIZIZ) && this.LIZJ == c1536040pxv.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnniexLitePageLifeCycleEvent(bid=");
        sb.append(this.LIZ);
        sb.append(", conatienrID=");
        sb.append(this.LIZIZ);
        sb.append(", state=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1536040pxv(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}

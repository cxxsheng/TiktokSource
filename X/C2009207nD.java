package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07nD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2009207nD {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2009207nD)) {
            return false;
        }
        C2009207nD c2009207nD = (C2009207nD) obj;
        return Intrinsics.areEqual(this.LIZ, c2009207nD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2009207nD.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorClickEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(", evnetType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2009207nD() {
        this(null, null);
    }

    public C2009207nD(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

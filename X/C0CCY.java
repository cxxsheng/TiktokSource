package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CCY, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCY {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CCY)) {
            return false;
        }
        C0CCY c0ccy = (C0CCY) obj;
        return Intrinsics.areEqual(this.LIZ, c0ccy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ccy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkInfoData(liveCoreExtInfo=");
        sb.append(this.LIZ);
        sb.append(", rtcExtInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CCY() {
        this(null, null);
    }

    public C0CCY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

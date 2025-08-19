package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472360oJD {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1472360oJD)) {
            return false;
        }
        C1472360oJD c1472360oJD = (C1472360oJD) obj;
        return Intrinsics.areEqual(this.LIZ, c1472360oJD.LIZ) && this.LIZIZ == c1472360oJD.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1472360oJD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1472360oJD.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivateMsgTabInfo(tabText=");
        sb.append(this.LIZ);
        sb.append(", isEnable=");
        sb.append(this.LIZIZ);
        sb.append(", tabDesc=");
        sb.append(this.LIZJ);
        sb.append(", settingDesc=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1472360oJD() {
        this(null, false, null, null);
    }

    public C1472360oJD(String str, boolean z, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}

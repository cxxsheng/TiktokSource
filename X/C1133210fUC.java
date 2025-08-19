package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133210fUC {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133210fUC)) {
            return false;
        }
        C1133210fUC c1133210fUC = (C1133210fUC) obj;
        return Intrinsics.areEqual(this.LIZ, c1133210fUC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133210fUC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteLottieData(lottieUrl=");
        sb.append(this.LIZ);
        sb.append(", lottieMd5=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1133210fUC() {
        this(null, null);
    }

    public final String LIZIZ() {
        String str = this.LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean LIZ() {
        String str;
        String str2 = this.LIZ;
        if (str2 == null || str2.length() == 0 || (str = this.LIZIZ) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public C1133210fUC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

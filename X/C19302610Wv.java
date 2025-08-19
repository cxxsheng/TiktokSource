package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19302610Wv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19302610Wv)) {
            return false;
        }
        C19302610Wv c19302610Wv = (C19302610Wv) obj;
        return Intrinsics.areEqual(this.LIZ, c19302610Wv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19302610Wv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19302610Wv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnDoubleFollowDialogMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19302610Wv(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

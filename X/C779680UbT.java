package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779680UbT {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C779680UbT)) {
            return false;
        }
        C779680UbT c779680UbT = (C779680UbT) obj;
        return Intrinsics.areEqual(this.LIZ, c779680UbT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c779680UbT.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameCustomMessageEvent(type=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C779680UbT(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

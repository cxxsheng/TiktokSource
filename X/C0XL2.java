package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XL2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XL2 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XL2)) {
            return false;
        }
        C0XL2 c0xl2 = (C0XL2) obj;
        return Intrinsics.areEqual(this.LIZ, c0xl2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xl2.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResInfo(localResPath=");
        sb.append(this.LIZ);
        sb.append(", remoteUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XL2() {
        this(null, null);
    }

    public C0XL2(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

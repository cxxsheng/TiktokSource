package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569720MFz {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C569720MFz)) {
            return false;
        }
        C569720MFz c569720MFz = (C569720MFz) obj;
        return Intrinsics.areEqual(this.LIZ, c569720MFz.LIZ) && this.LIZIZ == c569720MFz.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherImgRes(url=");
        sb.append(this.LIZ);
        sb.append(", resID=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C569720MFz() {
        this("", -1);
    }

    public C569720MFz(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}

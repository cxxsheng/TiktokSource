package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766040TuZ {
    public final String LIZ;
    public final String LIZIZ;

    public C766040TuZ() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C766040TuZ)) {
            return false;
        }
        C766040TuZ c766040TuZ = (C766040TuZ) obj;
        return Intrinsics.areEqual(this.LIZ, c766040TuZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c766040TuZ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameZipData(zipPath=");
        sb.append(this.LIZ);
        sb.append(", extraMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C766040TuZ(String str, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384850EwC {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384850EwC)) {
            return false;
        }
        C384850EwC c384850EwC = (C384850EwC) obj;
        return Intrinsics.areEqual(this.LIZ, c384850EwC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384850EwC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomStreamData(steamUrl=");
        sb.append(this.LIZ);
        sb.append(", defaultResolution=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C384850EwC() {
        this(null, null);
    }

    public C384850EwC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

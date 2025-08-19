package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320300CaH {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320300CaH)) {
            return false;
        }
        C320300CaH c320300CaH = (C320300CaH) obj;
        return Intrinsics.areEqual(this.LIZ, c320300CaH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320300CaH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotSkyLightData(key=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C320300CaH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

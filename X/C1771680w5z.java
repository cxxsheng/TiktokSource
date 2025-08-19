package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771680w5z {
    public final Uri LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1771680w5z)) {
            return false;
        }
        C1771680w5z c1771680w5z = (C1771680w5z) obj;
        return Intrinsics.areEqual(this.LIZ, c1771680w5z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1771680w5z.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageData(platformData=");
        sb.append(this.LIZ);
        sb.append(", mimeType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1771680w5z(Uri platformData, String str) {
        Intrinsics.checkNotNullParameter(platformData, "platformData");
        this.LIZ = platformData;
        this.LIZIZ = str;
    }
}

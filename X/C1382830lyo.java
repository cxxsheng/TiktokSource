package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382830lyo {
    public final String LIZ;
    public final String LIZIZ;

    public C1382830lyo() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1382830lyo)) {
            return false;
        }
        C1382830lyo c1382830lyo = (C1382830lyo) obj;
        return Intrinsics.areEqual(this.LIZ, c1382830lyo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1382830lyo.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameUploadAuthKeyData(authKey=");
        sb.append(this.LIZ);
        sb.append(", extraMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1382830lyo(String str, String str2, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

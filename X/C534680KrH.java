package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534680KrH {

    @SerializedName("stickerName")
    public final String LIZ;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C534680KrH)) {
            return false;
        }
        C534680KrH c534680KrH = (C534680KrH) obj;
        return Intrinsics.areEqual(this.LIZ, c534680KrH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c534680KrH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Sticker(stickerName=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C534680KrH() {
        this(null, null);
    }

    public C534680KrH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

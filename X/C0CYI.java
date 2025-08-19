package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CYI {

    @SerializedName("image")
    public final String LIZ;

    @SerializedName("desc")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CYI)) {
            return false;
        }
        C0CYI c0cyi = (C0CYI) obj;
        return Intrinsics.areEqual(this.LIZ, c0cyi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cyi.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmojiModel(image=");
        sb.append(this.LIZ);
        sb.append(", desc=");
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

    public C0CYI() {
        this(null, null);
    }

    public C0CYI(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

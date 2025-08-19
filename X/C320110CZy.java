package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320110CZy {

    @SerializedName("clickable_text")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320110CZy)) {
            return false;
        }
        C320110CZy c320110CZy = (C320110CZy) obj;
        return Intrinsics.areEqual(this.LIZ, c320110CZy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320110CZy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(clickableText=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C320110CZy() {
        this("", "");
    }

    public C320110CZy(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

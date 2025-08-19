package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10nY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19394910nY {

    @SerializedName("previous_page")
    public final String LIZ;

    @SerializedName("shop_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19394910nY)) {
            return false;
        }
        C19394910nY c19394910nY = (C19394910nY) obj;
        return Intrinsics.areEqual(this.LIZ, c19394910nY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19394910nY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C19394910nY() {
        this("", "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\"previous_page\":\"");
        sb.append(this.LIZ);
        sb.append("\",\"shop_id\":\"");
        sb.append(this.LIZIZ);
        sb.append('\"');
        return StringBuilderCache.release(sb);
    }

    public C19394910nY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

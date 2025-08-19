package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zV4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902550zV4 {

    @SerializedName("text_color")
    public String LIZ;

    @SerializedName("background_color")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1902550zV4)) {
            return false;
        }
        C1902550zV4 c1902550zV4 = (C1902550zV4) obj;
        return Intrinsics.areEqual(this.LIZ, c1902550zV4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1902550zV4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailWidgetCommonStyle(textColor=");
        sb.append(this.LIZ);
        sb.append(", backgroundColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1902550zV4() {
        this(null, null);
    }

    public C1902550zV4(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ca4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320170Ca4 {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("data")
    public final C320180Ca5 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320170Ca4)) {
            return false;
        }
        C320170Ca4 c320170Ca4 = (C320170Ca4) obj;
        return Intrinsics.areEqual(this.LIZ, c320170Ca4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320170Ca4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C320180Ca5 c320180Ca5 = this.LIZIZ;
        return iHashCode + (c320180Ca5 != null ? c320180Ca5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VibratorDataWrapper(url=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C320180Ca5 LIZ() {
        return this.LIZIZ;
    }

    public C320170Ca4() {
        this("", null);
    }

    public C320170Ca4(String str, C320180Ca5 c320180Ca5) {
        this.LIZ = str;
        this.LIZIZ = c320180Ca5;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963810b4y {

    @SerializedName("show_official_download_icon")
    public final Boolean LIZ;

    @SerializedName("official_download_icon_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963810b4y)) {
            return false;
        }
        C963810b4y c963810b4y = (C963810b4y) obj;
        return Intrinsics.areEqual(this.LIZ, c963810b4y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963810b4y.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfficialSamePackageTipsInfo(status=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C963810b4y() {
        this(null, null);
    }

    public C963810b4y(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}

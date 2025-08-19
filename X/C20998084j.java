package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20998084j {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C20999084k LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20998084j)) {
            return false;
        }
        C20998084j c20998084j = (C20998084j) obj;
        return Intrinsics.areEqual(this.LIZ, c20998084j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20998084j.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C20999084k c20999084k = this.LIZIZ;
        return iHashCode + (c20999084k != null ? c20999084k.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginHistoryFeatureStateResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20999084k LIZ() {
        return this.LIZIZ;
    }

    public C20998084j() {
        this(null, null);
    }

    public C20998084j(String str, C20999084k c20999084k) {
        this.LIZ = str;
        this.LIZIZ = c20999084k;
    }
}

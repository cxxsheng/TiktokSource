package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2048307tW {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2048307tW)) {
            return false;
        }
        C2048307tW c2048307tW = (C2048307tW) obj;
        return Intrinsics.areEqual(this.LIZ, c2048307tW.LIZ) && this.LIZIZ == c2048307tW.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanStyle(url=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public C2048307tW(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C432001fP {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C432001fP)) {
            return false;
        }
        C432001fP c432001fP = (C432001fP) obj;
        return Intrinsics.areEqual(this.LIZ, c432001fP.LIZ) && this.LIZIZ == c432001fP.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchIconStyle(url=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C432001fP(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}

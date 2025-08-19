package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C431901fO {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C431901fO)) {
            return false;
        }
        C431901fO c431901fO = (C431901fO) obj;
        return Intrinsics.areEqual(this.LIZ, c431901fO.LIZ) && this.LIZIZ == c431901fO.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClearStyle(url=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C431901fO(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}

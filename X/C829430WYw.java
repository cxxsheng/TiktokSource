package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829430WYw {

    @SerializedName("light")
    public final String LIZ;

    @SerializedName("dark")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C829430WYw)) {
            return false;
        }
        C829430WYw c829430WYw = (C829430WYw) obj;
        return Intrinsics.areEqual(this.LIZ, c829430WYw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c829430WYw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeftIcon(lightIcon=");
        sb.append(this.LIZ);
        sb.append(", darkIcon=");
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

    public C829430WYw() {
        this("", "");
    }

    public C829430WYw(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

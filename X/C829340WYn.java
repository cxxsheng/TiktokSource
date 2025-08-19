package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829340WYn {

    @SerializedName("dark")
    public final String LIZ;

    @SerializedName("light")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C829340WYn)) {
            return false;
        }
        C829340WYn c829340WYn = (C829340WYn) obj;
        return Intrinsics.areEqual(this.LIZ, c829340WYn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c829340WYn.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadGameCellBackground(dark=");
        sb.append(this.LIZ);
        sb.append(", light=");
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

    public C829340WYn() {
        this(null, null);
    }

    public C829340WYn(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959460axx {

    @SerializedName("pitaya_param")
    public final String LIZ;

    @SerializedName("native_param")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959460axx)) {
            return false;
        }
        C959460axx c959460axx = (C959460axx) obj;
        return Intrinsics.areEqual(this.LIZ, c959460axx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959460axx.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JumpTabParam(pitayaParam=");
        sb.append(this.LIZ);
        sb.append(", nativeParam=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C959460axx() {
        this(null, null);
    }

    public C959460axx(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

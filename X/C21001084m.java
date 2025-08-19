package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21001084m {

    @SerializedName("bundle_url")
    public final String LIZ;

    @SerializedName("data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21001084m)) {
            return false;
        }
        C21001084m c21001084m = (C21001084m) obj;
        return Intrinsics.areEqual(this.LIZ, c21001084m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21001084m.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowLiveGiftDTO(bundleUrl=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21001084m() {
        this(null, null);
    }

    public C21001084m(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

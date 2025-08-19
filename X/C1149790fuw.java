package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fuw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149790fuw {

    @SerializedName("lottie_url")
    public final String LIZ;

    @SerializedName("lottie_md5")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1149790fuw)) {
            return false;
        }
        C1149790fuw c1149790fuw = (C1149790fuw) obj;
        return Intrinsics.areEqual(this.LIZ, c1149790fuw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1149790fuw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieResourceConfig(url=");
        sb.append(this.LIZ);
        sb.append(", md5=");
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

    public C1149790fuw() {
        this(null, null);
    }

    public C1149790fuw(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961950b1y {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("redpacket_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961950b1y)) {
            return false;
        }
        C961950b1y c961950b1y = (C961950b1y) obj;
        return Intrinsics.areEqual(this.LIZ, c961950b1y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961950b1y.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DailyRedOpeningCaptionData(desc=");
        sb.append(this.LIZ);
        sb.append(", redUrl=");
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

    public C961950b1y() {
        this("", "");
    }

    public C961950b1y(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

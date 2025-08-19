package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oHD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471120oHD {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName("fontSize")
    public final int LIZIZ;

    @SerializedName("fontColor")
    public final String LIZJ;

    @SerializedName("introductionType")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471120oHD)) {
            return false;
        }
        C1471120oHD c1471120oHD = (C1471120oHD) obj;
        return Intrinsics.areEqual(this.LIZ, c1471120oHD.LIZ) && this.LIZIZ == c1471120oHD.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1471120oHD.LIZJ) && this.LIZLLL == c1471120oHD.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryProductIntroductionInfo(content=");
        sb.append(this.LIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZIZ);
        sb.append(", fontColor=");
        sb.append(this.LIZJ);
        sb.append(", introductionType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471120oHD() {
        this(null, 0, null, 0);
    }

    public C1471120oHD(String str, int i, String str2, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = i2;
    }
}

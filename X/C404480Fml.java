package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404480Fml {

    @SerializedName("gpt_resp_status")
    public String LIZ;

    @SerializedName("ref_info_list")
    public String LIZIZ;

    @SerializedName("result_key")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404480Fml)) {
            return false;
        }
        C404480Fml c404480Fml = (C404480Fml) obj;
        return Intrinsics.areEqual(this.LIZ, c404480Fml.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404480Fml.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404480Fml.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(gptRespStatus=");
        sb.append(this.LIZ);
        sb.append(", refInfoList=");
        sb.append(this.LIZIZ);
        sb.append(", resultKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C404480Fml() {
        this(null, null, null);
    }

    public C404480Fml(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}

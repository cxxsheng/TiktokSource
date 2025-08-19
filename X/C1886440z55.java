package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886440z55 {

    @SerializedName("bucket_name")
    public final String LIZ;

    @SerializedName("biz_tag")
    public final String LIZIZ;

    @SerializedName("scene_tag")
    public final String LIZJ;

    @SerializedName("contains")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1886440z55)) {
            return false;
        }
        C1886440z55 c1886440z55 = (C1886440z55) obj;
        return Intrinsics.areEqual(this.LIZ, c1886440z55.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1886440z55.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1886440z55.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1886440z55.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HostReplaceMatchRuleConfig(bucketName=");
        sb.append(this.LIZ);
        sb.append(", bizTag=");
        sb.append(this.LIZIZ);
        sb.append(", sceneTag=");
        sb.append(this.LIZJ);
        sb.append(", contains=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C1886440z55() {
        this(null, null, null, null);
    }

    public C1886440z55(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}

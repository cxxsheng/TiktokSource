package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20979083q {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("enable_pre_upload_video")
    public final Boolean LIZJ;

    @SerializedName("video_upload_config")
    public final C20973083k LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20979083q)) {
            return false;
        }
        C20979083q c20979083q = (C20979083q) obj;
        return Intrinsics.areEqual(this.LIZ, c20979083q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20979083q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20979083q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20979083q.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        C20973083k c20973083k = this.LIZLLL;
        return iHashCode3 + (c20973083k != null ? c20973083k.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUploadConfigResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", preUploadVideo=");
        sb.append(this.LIZJ);
        sb.append(", videoUploadConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final C20973083k LIZIZ() {
        return this.LIZLLL;
    }

    public C20979083q() {
        this(null, null, Boolean.FALSE, null);
    }

    public C20979083q(Integer num, String str, Boolean bool, C20973083k c20973083k) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = c20973083k;
    }
}

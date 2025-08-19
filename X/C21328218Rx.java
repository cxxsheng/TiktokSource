package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21328218Rx {

    @SerializedName("access_key")
    public final String LIZ;

    @SerializedName("secret_key")
    public final String LIZIZ;

    @SerializedName("session_token")
    public final String LIZJ;

    @SerializedName("expire_time")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21328218Rx)) {
            return false;
        }
        C21328218Rx c21328218Rx = (C21328218Rx) obj;
        return Intrinsics.areEqual(this.LIZ, c21328218Rx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21328218Rx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21328218Rx.LIZJ) && this.LIZLLL == c21328218Rx.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        long j = this.LIZLLL;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetVideoUploadTokenResponse(accessKey=");
        sb.append(this.LIZ);
        sb.append(", secretKey=");
        sb.append(this.LIZIZ);
        sb.append(", sessionToken=");
        sb.append(this.LIZJ);
        sb.append(", expireTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C21328218Rx() {
        this(null, null, null, 0L);
    }

    public C21328218Rx(String str, String str2, String str3, long j) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
    }
}

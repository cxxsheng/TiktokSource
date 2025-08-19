package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529410Kim {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("sync_memory_secret_key")
    public final String LIZIZ;

    @SerializedName("send_message_memory_secret_key")
    public final String LIZJ;

    @SerializedName("server_public_key")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529410Kim)) {
            return false;
        }
        C529410Kim c529410Kim = (C529410Kim) obj;
        return Intrinsics.areEqual(this.LIZ, c529410Kim.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529410Kim.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529410Kim.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c529410Kim.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggrSecretKeyResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", syncMemorySecretKey=");
        sb.append(this.LIZIZ);
        sb.append(", sendMessageMemorySecretKey=");
        sb.append(this.LIZJ);
        sb.append(", serverPublicKey=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C529410Kim() {
        this(null, null, null, null);
    }

    public C529410Kim(Integer num, String str, String str2, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}

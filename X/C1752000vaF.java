package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752000vaF {

    @SerializedName("ItemId")
    public final long LIZ;

    @SerializedName("encrypted_url")
    public final EncryptModel LIZIZ;

    @SerializedName("original_encrypted_url")
    public final EncryptModel LIZJ;

    @SerializedName("caption")
    public final String LIZLLL;
    public boolean LJ;
    public Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1752000vaF)) {
            return false;
        }
        C1752000vaF c1752000vaF = (C1752000vaF) obj;
        return this.LIZ == c1752000vaF.LIZ && Intrinsics.areEqual(this.LIZIZ, c1752000vaF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1752000vaF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1752000vaF.LIZLLL) && this.LJ == c1752000vaF.LJ && Intrinsics.areEqual(this.LJFF, c1752000vaF.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        EncryptModel encryptModel = this.LIZIZ;
        int iHashCode = (i + (encryptModel == null ? 0 : encryptModel.hashCode())) * 31;
        EncryptModel encryptModel2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (encryptModel2 == null ? 0 : encryptModel2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Integer num = this.LJFF;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayInfo(itemId=");
        sb.append(this.LIZ);
        sb.append(", encryptedUrl=");
        sb.append(this.LIZIZ);
        sb.append(", originalEncryptedUrl=");
        sb.append(this.LIZJ);
        sb.append(", caption=");
        sb.append(this.LIZLLL);
        sb.append(", inCache=");
        sb.append(this.LJ);
        sb.append(", errNo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final EncryptModel LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        EncryptModel encryptModel = this.LIZJ;
        if (encryptModel != null) {
            return encryptModel.getDataSize();
        }
        return 0L;
    }

    public final String LIZLLL() {
        String playUrl;
        EncryptModel encryptModel = this.LIZJ;
        if (encryptModel != null && (playUrl = encryptModel.getPlayUrl()) != null) {
            return playUrl;
        }
        return "";
    }

    public C1752000vaF() {
        this(0L, null, null, "", false, 0);
    }

    public final boolean LJ() {
        String playUrl;
        EncryptModel encryptModel = this.LIZJ;
        if (encryptModel == null || (playUrl = encryptModel.getPlayUrl()) == null || playUrl.length() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean LJFF() {
        String playUrl;
        EncryptModel encryptModel = this.LIZIZ;
        if (encryptModel == null || (playUrl = encryptModel.getPlayUrl()) == null || playUrl.length() <= 0) {
            return false;
        }
        return true;
    }

    public C1752000vaF(long j, EncryptModel encryptModel, EncryptModel encryptModel2, String str, boolean z, Integer num) {
        this.LIZ = j;
        this.LIZIZ = encryptModel;
        this.LIZJ = encryptModel2;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = num;
    }
}

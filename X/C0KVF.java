package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KVF {

    @SerializedName("sender_user_info")
    public final C0KVI LIZ;

    @SerializedName("guest_user_info")
    public final C0KVI LIZIZ;

    @SerializedName("main_pic")
    public final C0KVD LIZJ;

    @SerializedName("result_joint_pic")
    public final C0KVD LIZLLL;

    @SerializedName("is_mute")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0KVF)) {
            return false;
        }
        C0KVF c0kvf = (C0KVF) obj;
        return Intrinsics.areEqual(this.LIZ, c0kvf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0kvf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0kvf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0kvf.LIZLLL) && Intrinsics.areEqual(this.LJ, c0kvf.LJ);
    }

    public final int hashCode() {
        C0KVI c0kvi = this.LIZ;
        int iHashCode = (c0kvi == null ? 0 : c0kvi.hashCode()) * 31;
        C0KVI c0kvi2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0kvi2 == null ? 0 : c0kvi2.hashCode())) * 31;
        C0KVD c0kvd = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0kvd == null ? 0 : c0kvd.hashCode())) * 31;
        C0KVD c0kvd2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0kvd2 == null ? 0 : c0kvd2.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecognizeSenseAnswerToFE(senderUserInfo=");
        sb.append(this.LIZ);
        sb.append(", guestUserInfo=");
        sb.append(this.LIZIZ);
        sb.append(", mainPic=");
        sb.append(this.LIZJ);
        sb.append(", resultPic=");
        sb.append(this.LIZLLL);
        sb.append(", isMute=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0KVF() {
        this(null, null, null, null, null);
    }

    public C0KVF(C0KVI c0kvi, C0KVI c0kvi2, C0KVD c0kvd, C0KVD c0kvd2, String str) {
        this.LIZ = c0kvi;
        this.LIZIZ = c0kvi2;
        this.LIZJ = c0kvd;
        this.LIZLLL = c0kvd2;
        this.LJ = str;
    }
}

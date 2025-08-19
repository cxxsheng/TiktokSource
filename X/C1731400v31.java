package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v31, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731400v31 {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("push_request")
    public String LIZIZ;

    @SerializedName("push_response")
    public String LIZJ;

    @SerializedName("hint_receiver_locked")
    public String LIZLLL;

    @SerializedName("hint_receiver_unlocked")
    public String LJ;

    @SerializedName("hint_sender_locked")
    public String LJFF;

    @SerializedName("hint_sender_unlocked")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1731400v31)) {
            return false;
        }
        C1731400v31 c1731400v31 = (C1731400v31) obj;
        return Intrinsics.areEqual(this.LIZ, c1731400v31.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1731400v31.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1731400v31.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1731400v31.LIZLLL) && Intrinsics.areEqual(this.LJ, c1731400v31.LJ) && Intrinsics.areEqual(this.LJFF, c1731400v31.LJFF) && Intrinsics.areEqual(this.LJI, c1731400v31.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExchangeTextConfig(name=");
        sb.append(this.LIZ);
        sb.append(", pushRequest=");
        sb.append(this.LIZIZ);
        sb.append(", pushResponse=");
        sb.append(this.LIZJ);
        sb.append(", receiverLockedHint=");
        sb.append(this.LIZLLL);
        sb.append(", receiverUnLockedHint=");
        sb.append(this.LJ);
        sb.append(", senderLockedHint=");
        sb.append(this.LJFF);
        sb.append(", senderUnLockedHint=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public C1731400v31() {
        this("默契问答", "发起了默契问答", "回复了默契问答", "邀请你进行默契问答", "完成了默契问答", "发起了默契问答", "完成了默契问答");
    }

    public C1731400v31(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
    }
}

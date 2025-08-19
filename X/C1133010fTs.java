package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133010fTs {

    @SerializedName("extend_type")
    public final String LIZ;

    @SerializedName("text_margin")
    public Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C1132930fTk LIZJ;

    @SerializedName("sub_title")
    public final C1132930fTk LIZLLL;

    @SerializedName("frequency_control")
    public final C1126490fJM LJ;

    @SerializedName("pendant_animate")
    public final C1133020fTt LJFF;

    @SerializedName("click_event")
    public final C1133120fU3 LJI;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133010fTs)) {
            return false;
        }
        C1133010fTs c1133010fTs = (C1133010fTs) obj;
        return Intrinsics.areEqual(this.LIZ, c1133010fTs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133010fTs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133010fTs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133010fTs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133010fTs.LJ) && Intrinsics.areEqual(this.LJFF, c1133010fTs.LJFF) && Intrinsics.areEqual(this.LJI, c1133010fTs.LJI) && Intrinsics.areEqual(this.LJII, c1133010fTs.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C1132930fTk c1132930fTk = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1132930fTk == null ? 0 : c1132930fTk.hashCode())) * 31;
        C1132930fTk c1132930fTk2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1132930fTk2 == null ? 0 : c1132930fTk2.hashCode())) * 31;
        C1126490fJM c1126490fJM = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1126490fJM == null ? 0 : c1126490fJM.hashCode())) * 31;
        C1133020fTt c1133020fTt = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1133020fTt == null ? 0 : c1133020fTt.hashCode())) * 31;
        C1133120fU3 c1133120fU3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1133120fU3 == null ? 0 : c1133120fU3.hashCode())) * 31;
        String str2 = this.LJII;
        return iHashCode7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantExtendArea(extendType=");
        sb.append(this.LIZ);
        sb.append(", textMargin=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(", frequencyControl=");
        sb.append(this.LJ);
        sb.append(", pendantAnimate=");
        sb.append(this.LJFF);
        sb.append(", clickEvent=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1133120fU3 LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final C1126490fJM LIZLLL() {
        return this.LJ;
    }

    public final C1133020fTt LJ() {
        return this.LJFF;
    }

    public final C1132930fTk LJFF() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public final C1132930fTk LJII() {
        return this.LIZJ;
    }

    public C1133010fTs() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void LJIIIIZZ(Integer num) {
        this.LIZIZ = num;
    }

    public C1133010fTs(String str, Integer num, C1132930fTk c1132930fTk, C1132930fTk c1132930fTk2, C1126490fJM c1126490fJM, C1133020fTt c1133020fTt, C1133120fU3 c1133120fU3, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = c1132930fTk;
        this.LIZLLL = c1132930fTk2;
        this.LJ = c1126490fJM;
        this.LJFF = c1133020fTt;
        this.LJI = c1133120fU3;
        this.LJII = str2;
    }
}

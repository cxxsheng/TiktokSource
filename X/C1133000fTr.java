package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133000fTr {

    @SerializedName("background")
    public final C1133100fU1 LIZ;

    @SerializedName("pendant_animate")
    public C1133020fTt LIZIZ;

    @SerializedName("countdown")
    public final C1133160fU7 LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public C1132930fTk LIZLLL;

    @SerializedName("biz_type")
    public final String LJ;

    @SerializedName("click_event")
    public final C1133120fU3 LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJI;

    @SerializedName("log_extra")
    public final Map<String, String> LJII;

    public final void LJII() {
        this.LIZIZ = null;
    }

    public final void LJIIIIZZ() {
        this.LIZLLL = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133000fTr)) {
            return false;
        }
        C1133000fTr c1133000fTr = (C1133000fTr) obj;
        return Intrinsics.areEqual(this.LIZ, c1133000fTr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133000fTr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133000fTr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1133000fTr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1133000fTr.LJ) && Intrinsics.areEqual(this.LJFF, c1133000fTr.LJFF) && Intrinsics.areEqual(this.LJI, c1133000fTr.LJI) && Intrinsics.areEqual(this.LJII, c1133000fTr.LJII);
    }

    public final int hashCode() {
        C1133100fU1 c1133100fU1 = this.LIZ;
        int iHashCode = (c1133100fU1 == null ? 0 : c1133100fU1.hashCode()) * 31;
        C1133020fTt c1133020fTt = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1133020fTt == null ? 0 : c1133020fTt.hashCode())) * 31;
        C1133160fU7 c1133160fU7 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1133160fU7 == null ? 0 : c1133160fU7.hashCode())) * 31;
        C1132930fTk c1132930fTk = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1132930fTk == null ? 0 : c1132930fTk.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        C1133120fU3 c1133120fU3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1133120fU3 == null ? 0 : c1133120fU3.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantMidArea(background=");
        sb.append(this.LIZ);
        sb.append(", pendantAnimate=");
        sb.append(this.LIZIZ);
        sb.append(", countdown=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", bizType=");
        sb.append(this.LJ);
        sb.append(", clickEvent=");
        sb.append(this.LJFF);
        sb.append(", extra=");
        sb.append(this.LJI);
        sb.append(", logExtra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1133100fU1 LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C1133120fU3 LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final Map<String, String> LJ() {
        return this.LJII;
    }

    public final C1133020fTt LJFF() {
        return this.LIZIZ;
    }

    public final C1132930fTk LJI() {
        return this.LIZLLL;
    }

    public C1133000fTr() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1133000fTr(C1133100fU1 c1133100fU1, C1133020fTt c1133020fTt, C1133160fU7 c1133160fU7, C1132930fTk c1132930fTk, String str, C1133120fU3 c1133120fU3, String str2, Map<String, String> map) {
        this.LIZ = c1133100fU1;
        this.LIZIZ = c1133020fTt;
        this.LIZJ = c1133160fU7;
        this.LIZLLL = c1132930fTk;
        this.LJ = str;
        this.LJFF = c1133120fU3;
        this.LJI = str2;
        this.LJII = map;
    }
}

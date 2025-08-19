package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125800fIF {

    @SerializedName("pendant_status")
    public final int LIZ;

    @SerializedName("top")
    public final int LIZIZ;

    @SerializedName("icon_to_lottie_seconds")
    public final int LIZJ;

    @SerializedName("pendant_lottie_show_seconds")
    public final int LIZLLL;

    @SerializedName("click_url")
    public final String LJ;

    @SerializedName("pendant_icon")
    public final C1125770fIC LJFF;

    @SerializedName("pendent_button")
    public final C1125760fIB LJI;

    @SerializedName("pendant_lottie")
    public final C1125850fIK LJII;

    @SerializedName("get_task_pendant_bubble")
    public final C1125860fIL LJIIIIZZ;

    @SerializedName("finish_task_pendant_bubble")
    public final C1125860fIL LJIIIZ;

    @SerializedName("pendant_capsule")
    public final C1125830fII LJIIJ;

    @SerializedName("available_time")
    public final C0IQO LJIIJJI;

    @SerializedName("log_extra")
    public Map<String, ? extends Object> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125800fIF)) {
            return false;
        }
        C1125800fIF c1125800fIF = (C1125800fIF) obj;
        return this.LIZ == c1125800fIF.LIZ && this.LIZIZ == c1125800fIF.LIZIZ && this.LIZJ == c1125800fIF.LIZJ && this.LIZLLL == c1125800fIF.LIZLLL && Intrinsics.areEqual(this.LJ, c1125800fIF.LJ) && Intrinsics.areEqual(this.LJFF, c1125800fIF.LJFF) && Intrinsics.areEqual(this.LJI, c1125800fIF.LJI) && Intrinsics.areEqual(this.LJII, c1125800fIF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1125800fIF.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1125800fIF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1125800fIF.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1125800fIF.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1125800fIF.LJIIL);
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1125770fIC c1125770fIC = this.LJFF;
        int iHashCode2 = (iHashCode + (c1125770fIC == null ? 0 : c1125770fIC.hashCode())) * 31;
        C1125760fIB c1125760fIB = this.LJI;
        int iHashCode3 = (iHashCode2 + (c1125760fIB == null ? 0 : c1125760fIB.hashCode())) * 31;
        C1125850fIK c1125850fIK = this.LJII;
        int iHashCode4 = (iHashCode3 + (c1125850fIK == null ? 0 : c1125850fIK.hashCode())) * 31;
        C1125860fIL c1125860fIL = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (c1125860fIL == null ? 0 : c1125860fIL.hashCode())) * 31;
        C1125860fIL c1125860fIL2 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (c1125860fIL2 == null ? 0 : c1125860fIL2.hashCode())) * 31;
        C1125830fII c1125830fII = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (c1125830fII == null ? 0 : c1125830fII.hashCode())) * 31;
        C0IQO c0iqo = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (c0iqo == null ? 0 : c0iqo.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LJIIL;
        return iHashCode8 + (map != null ? map.hashCode() : 0);
    }

    public final C0IQO LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final C1125860fIL LIZJ() {
        return this.LJIIIZ;
    }

    public final C1125860fIL LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final Map<String, Object> LJFF() {
        return this.LJIIL;
    }

    public final C1125830fII LJI() {
        return this.LJIIJ;
    }

    public final C1125770fIC LJII() {
        return this.LJFF;
    }

    public final C1125850fIK LJIIIIZZ() {
        return this.LJII;
    }

    public final int LJIIIZ() {
        return this.LIZ;
    }

    public final C1125760fIB LJIIJ() {
        return this.LJI;
    }

    public final int LJIIJJI() {
        return this.LIZIZ;
    }

    public C1125800fIF() {
        this(0, 0, 0, 0, null, null, null, null, null, null, null, null, null);
    }

    public final String toString() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.be.big10", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("CoinPendantConf", "toString e:" + th);
            return "";
        }
    }

    public C1125800fIF(int i, int i2, int i3, int i4, String str, C1125770fIC c1125770fIC, C1125760fIB c1125760fIB, C1125850fIK c1125850fIK, C1125860fIL c1125860fIL, C1125860fIL c1125860fIL2, C1125830fII c1125830fII, C0IQO c0iqo, Map<String, ? extends Object> map) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = str;
        this.LJFF = c1125770fIC;
        this.LJI = c1125760fIB;
        this.LJII = c1125850fIK;
        this.LJIIIIZZ = c1125860fIL;
        this.LJIIIZ = c1125860fIL2;
        this.LJIIJ = c1125830fII;
        this.LJIIJJI = c0iqo;
        this.LJIIL = map;
    }
}

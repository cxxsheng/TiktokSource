package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iO1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244700iO1 {

    @SerializedName("timon_pasteboard_error_code")
    public int LIZ;

    @SerializedName("timon_pasteboard_fast_pass")
    public int LIZIZ;

    @SerializedName("timon_pasteboard_name")
    public String LIZJ;

    @SerializedName("timon_rule_action")
    public String LIZLLL;

    @SerializedName("timon_pasteboard_patterns_score")
    public String LJ;

    @SerializedName("timon_event_uuid")
    public String LJFF;

    @SerializedName("timon_pasteboard_api")
    public String LJI;

    @SerializedName("timon_pasteboard_has_read_content")
    public String LJII;

    @SerializedName("timon_pasteboard_is_cache")
    public String LJIIIIZZ;

    @SerializedName("timon_pasteboard_patterns")
    public String LJIIIZ;

    @SerializedName("timon_pasteboard_read_duration")
    public float LJIIJ;

    @SerializedName("pasteboard_repeat_read")
    public Integer LJIIJJI;

    @SerializedName("pasteboard_repeat_write")
    public Integer LJIIL;

    @SerializedName("bpea_cert_token")
    public String LJIILIIL;

    @SerializedName("pasteboard_read")
    public Integer LJIILJJIL;

    @SerializedName("pasteboard_write")
    public Integer LJIILL;

    @SerializedName("pasteboard_write_timestamp")
    public Long LJIILLIIL;

    @SerializedName("call_from_pasteboard_suite")
    public int LJIIZILJ;

    @SerializedName("is_initiative_read")
    public Integer LJIJ;

    @SerializedName("timon_pasteboard_same_as_cache")
    public Integer LJIJI;

    @SerializedName("timon_pasteboard_unit_disable")
    public int LJIJJ;

    @SerializedName("timon_pasteboard_read_permission")
    public int LJIJJLI;

    @SerializedName("timon_pasteboard_write_permission")
    public int LJIL;

    @SerializedName("read_timestamp_verify_intercept")
    public Boolean LJJ;

    @SerializedName("timon_pasteboard_mimetype")
    public String LJJI;

    @SerializedName("timon_pasteboard_description_classification_status")
    public Integer LJJIFFI;

    @SerializedName("timon_pasteboard_extra")
    public String LJJII;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, Float.valueOf(this.LJIIJ), this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, Integer.valueOf(this.LJIIZILJ), this.LJIJ, this.LJIJI, Integer.valueOf(this.LJIJJ), Integer.valueOf(this.LJIJJLI), Integer.valueOf(this.LJIL), this.LJJ, this.LJJI, this.LJJIFFI, this.LJJII};
    }

    public final void LJIIJ() {
        this.LIZIZ = 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244700iO1) {
            return CheckNpe.checkEqual(((C1244700iO1) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReportHelper$Event:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LJIIJJI;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final void LJFF() {
        this.LJIIIIZZ = ProfileManager.VERSION;
    }

    public C1244700iO1() {
        this(0, 0, "", "", null, "", "", "0", "0", "", 0.0f, null, null, null, null, null, null, 1, null, null, 0, -1, -1, null, null, null, null);
    }

    public final void LJ(String str) {
        this.LJIILIIL = str;
    }

    public final void LJI(Integer num) {
        this.LJIJI = num;
    }

    public final void LJII(Integer num) {
        this.LJJIFFI = num;
    }

    public final void LJIIIIZZ(int i) {
        this.LIZ = i;
    }

    public final void LJIIIZ(String str) {
        this.LJJII = str;
    }

    public final void LJIIJJI(String str) {
        this.LJII = str;
    }

    public final void LJIIL(String str) {
        this.LJJI = str;
    }

    public final void LJIILIIL(String str) {
        this.LJIIIZ = str;
    }

    public final void LJIILJJIL(String str) {
        this.LJ = str;
    }

    public final void LJIILL(Integer num) {
        this.LJIILJJIL = num;
    }

    public final void LJIILLIIL(float f) {
        this.LJIIJ = f;
    }

    public final void LJIIZILJ(Boolean bool) {
        this.LJJ = bool;
    }

    public final void LJIJ(Integer num) {
        this.LJIIJJI = num;
    }

    public final void LJIJI(int i) {
        this.LJIJJ = i;
    }

    public final void LJIJJ(Long l) {
        this.LJIILLIIL = l;
    }

    public final void LJIJJLI(Integer num) {
        this.LJIJ = num;
    }

    public C1244700iO1(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, float f, Integer num, Integer num2, String str9, Integer num3, Integer num4, Long l, int i3, Integer num5, Integer num6, int i4, int i5, int i6, Boolean bool, String str10, Integer num7, String str11) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = f;
        this.LJIIJJI = num;
        this.LJIIL = num2;
        this.LJIILIIL = str9;
        this.LJIILJJIL = num3;
        this.LJIILL = num4;
        this.LJIILLIIL = l;
        this.LJIIZILJ = i3;
        this.LJIJ = num5;
        this.LJIJI = num6;
        this.LJIJJ = i4;
        this.LJIJJLI = i5;
        this.LJIL = i6;
        this.LJJ = bool;
        this.LJJI = str10;
        this.LJJIFFI = num7;
        this.LJJII = str11;
    }
}

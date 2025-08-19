package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0iO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244780iO9 implements InterfaceC1243630iMI {

    @SerializedName(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)
    public String LIZ;

    @SerializedName("method_name")
    public String LIZIZ;

    @SerializedName("permission_status")
    public int LIZJ;

    @SerializedName("permission_type")
    public String LIZLLL;

    @SerializedName("privacy_api_params")
    public Map<String, ? extends Object> LJ;

    @SerializedName("api_id")
    public int LJFF;

    @SerializedName("is_valid")
    public boolean LJI;

    @SerializedName("is_downgrade")
    public boolean LJII;

    @SerializedName("bpea_info")
    public Map<String, String> LJIIIIZZ;

    @SerializedName("jsb_info")
    public JSBInfoData LJIIIZ;

    @SerializedName("scene_info")
    public String LJIIJ;

    @SerializedName("event_thread")
    public String LJIIJJI;

    @SerializedName("is_reflection")
    public boolean LJIIL;

    @SerializedName("scene_id")
    public Integer LJIILIIL;

    @SerializedName("hash_token")
    public Integer LJIILJJIL;

    @SerializedName("hash_token_type")
    public Integer LJIILL;

    @SerializedName("permission_result")
    public Map<String, C959060axJ> LJIILLIIL;

    @SerializedName("has_show_popup")
    public Boolean LJIIZILJ;

    @SerializedName("result_interval")
    public Long LJIJ;

    @SerializedName("is_silent_mode")
    public Boolean LJIJI;

    @SerializedName("silent_mode_duration")
    public Long LJIJJ;

    @SerializedName("id")
    public String LJIJJLI;

    @SerializedName("event_type")
    public String LJIL;

    @SerializedName("enable_auto_read_clip_board")
    public Boolean LJJ;

    @Override // X.InterfaceC1243630iMI
    public final String LIZIZ() {
        return "";
    }

    @Override // X.InterfaceC1243630iMI
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1243630iMI
    public final void LIZLLL() {
    }

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, Boolean.valueOf(this.LJIIL), this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244780iO9) {
            return CheckNpe.checkEqual(((C1244780iO9) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrivacyApiDataV2:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    @Override // X.InterfaceC1243630iMI
    public final JSONObject LIZ() {
        try {
            return new JSONObject(GsonUtils.LIZJ(this));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.timon_monitor_impl.call.stastics.PrivacyApiDataV2", "rd", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public C1244780iO9() {
        this("", "", 0, "", MapsKt__MapsKt.emptyMap(), -1, true, false, new LinkedHashMap(), null, null, null, false, -1, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJI(Boolean bool) {
        this.LJJ = bool;
    }

    public final void LJII(String str) {
        this.LJIL = str;
    }

    public final void LJIIIIZZ(String str) {
        this.LJIJJLI = str;
    }

    public final void LJIIIZ(Boolean bool) {
        this.LJIJI = bool;
    }

    public final void LJIIJ(Long l) {
        this.LJIJJ = l;
    }

    public final void LJ(C1244790iOA c1244790iOA) {
        this.LIZ = c1244790iOA.LIZJ();
        this.LIZIZ = c1244790iOA.LJIIJ();
        this.LIZJ = c1244790iOA.LJIILIIL();
        this.LIZLLL = c1244790iOA.LJIILJJIL();
        this.LJ = c1244790iOA.LJIILL();
        this.LJFF = c1244790iOA.LIZ();
        this.LJI = c1244790iOA.LJIL();
        this.LJII = c1244790iOA.LJIJJLI();
        this.LJIIIIZZ = c1244790iOA.LIZIZ();
        this.LJIIIZ = c1244790iOA.LJIIIZ();
        this.LJIIJ = c1244790iOA.LJIJ();
        this.LJIIJJI = c1244790iOA.LIZLLL();
        this.LJIIL = c1244790iOA.LJIJJ();
        this.LJIILIIL = c1244790iOA.LJIIZILJ();
        this.LJIILJJIL = c1244790iOA.LJII();
        this.LJIILL = c1244790iOA.LJIIIIZZ();
        this.LJIILLIIL = c1244790iOA.LJIIL();
        this.LJIIZILJ = c1244790iOA.LJI();
        this.LJIJ = c1244790iOA.LJIILLIIL();
    }

    public C1244780iO9(String str, String str2, int i, String str3, Map<String, ? extends Object> map, int i2, boolean z, boolean z2, Map<String, String> map2, JSBInfoData jSBInfoData, String str4, String str5, boolean z3, Integer num, Integer num2, Integer num3, Map<String, C959060axJ> map3, Boolean bool, Long l, Boolean bool2, Long l2, String str6, String str7, Boolean bool3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = map;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = map2;
        this.LJIIIZ = jSBInfoData;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = z3;
        this.LJIILIIL = num;
        this.LJIILJJIL = num2;
        this.LJIILL = num3;
        this.LJIILLIIL = map3;
        this.LJIIZILJ = bool;
        this.LJIJ = l;
        this.LJIJI = bool2;
        this.LJIJJ = l2;
        this.LJIJJLI = str6;
        this.LJIL = str7;
        this.LJJ = bool3;
    }
}

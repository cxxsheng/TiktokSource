package X;

import com.bytedance.timon_monitor_api.pipeline.JSBInfoData;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0iOA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244790iOA {

    @SerializedName(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)
    public final String LIZ;

    @SerializedName("method_name")
    public final String LIZIZ;

    @SerializedName("permission_status")
    public int LIZJ;

    @SerializedName("permission_type")
    public String LIZLLL;

    @SerializedName("privacy_api_params")
    public Map<String, ? extends Object> LJ;

    @SerializedName("api_id")
    public final int LJFF;

    @SerializedName("is_valid")
    public boolean LJI;

    @SerializedName("is_downgrade")
    public boolean LJII;

    @SerializedName("strategy_md5")
    public String LJIIIIZZ;

    @SerializedName("strategies")
    public List<C471670IUw> LJIIIZ;

    @SerializedName("bpea_info")
    public Map<String, String> LJIIJ;

    @SerializedName("jsb_info")
    public JSBInfoData LJIIJJI;

    @SerializedName("scene_info")
    public String LJIIL;

    @SerializedName("custom_info")
    public Map<String, String> LJIILIIL;

    @SerializedName("page_info")
    public List<C1242880iL5> LJIILJJIL;

    @SerializedName("event_thread")
    public String LJIILL;

    @SerializedName("event_process")
    public String LJIILLIIL;

    @SerializedName("stack")
    public String LJIIZILJ;

    @SerializedName("full_stack")
    public String LJIJ;

    @SerializedName("stack_traces")
    public List<Integer> LJIJI;

    @SerializedName("stack_hash_table")
    public Map<Integer, String> LJIJJ;

    @SerializedName("is_reflection")
    public boolean LJIJJLI;

    @SerializedName("ui_actions")
    public List<UIActionData> LJIL;

    @SerializedName("related_ui_action")
    public UIActionData LJJ;

    @SerializedName("scene_id")
    public Integer LJJI;

    @SerializedName("extra_params")
    public Map<String, Object> LJJIFFI;

    @SerializedName("async_config_enable")
    public boolean LJJII;

    @SerializedName("async_stack_enable")
    public boolean LJJIII;

    @SerializedName("async_stack_strategy_v2")
    public boolean LJJIIJ;

    @SerializedName("hash_token")
    public Integer LJJIIJZLJL;

    @SerializedName("hash_token_type")
    public Integer LJJIIZ;

    @SerializedName("legacy_background_time")
    public Long LJJIIZI;

    @SerializedName("legacy_is_background")
    public Boolean LJJIJ;

    @SerializedName("permission_result")
    public Map<String, C959060axJ> LJJIJIIJI;

    @SerializedName("has_show_popup")
    public Boolean LJJIJIIJIL;

    @SerializedName("result_interval")
    public Long LJJIJIL;

    @SerializedName("back2fore")
    public boolean LJJIJL;

    @SerializedName("msg_obj_null_count")
    public int LJJIJLIJ;

    @SerializedName("msg_obj_non_null_count")
    public int LJJIL;
    public transient Integer LJJIZ;
    public transient String LJJJ;
    public transient Throwable LJJJI;

    public final Object[] LJIIJJI() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ, Boolean.valueOf(this.LJIJJLI), this.LJIL, this.LJJ, this.LJJI, this.LJJIFFI, Boolean.valueOf(this.LJJII), Boolean.valueOf(this.LJJIII), Boolean.valueOf(this.LJJIIJ), this.LJJIIJZLJL, this.LJJIIZ, this.LJJIIZI, this.LJJIJ, this.LJJIJIIJI, this.LJJIJIIJIL, this.LJJIJIL, Boolean.valueOf(this.LJJIJL), Integer.valueOf(this.LJJIJLIJ), Integer.valueOf(this.LJJIL), this.LJJIZ, this.LJJJ, this.LJJJI};
    }

    public final void LJJII() {
        this.LJJIJL = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244790iOA) {
            return CheckNpe.checkEqual(((C1244790iOA) obj).LJIIJJI(), LJIIJJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIJJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrivacyApiData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIJJI());
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJIILL;
    }

    public final Map<String, Object> LJ() {
        return this.LJJIFFI;
    }

    public final String LJFF() {
        return this.LJIJ;
    }

    public final Boolean LJI() {
        return this.LJJIJIIJIL;
    }

    public final Integer LJII() {
        return this.LJJIIJZLJL;
    }

    public final Integer LJIIIIZZ() {
        return this.LJJIIZ;
    }

    public final JSBInfoData LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public final Map<String, C959060axJ> LJIIL() {
        return this.LJJIJIIJI;
    }

    public final int LJIILIIL() {
        return this.LIZJ;
    }

    public final String LJIILJJIL() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LJIILL() {
        return this.LJ;
    }

    public final Long LJIILLIIL() {
        return this.LJJIJIL;
    }

    public final Integer LJIIZILJ() {
        return this.LJJI;
    }

    public final String LJIJ() {
        return this.LJIIL;
    }

    public final List<C471670IUw> LJIJI() {
        return this.LJIIIZ;
    }

    public final boolean LJIJJ() {
        return this.LJIJJLI;
    }

    public final boolean LJIJJLI() {
        return this.LJII;
    }

    public final boolean LJIL() {
        return this.LJI;
    }

    public final void LJJ(boolean z) {
        this.LJJII = z;
    }

    public final void LJJI(boolean z) {
        this.LJJIII = z;
    }

    public final void LJJIFFI(boolean z) {
        this.LJJIIJ = z;
    }

    public final void LJJIII(Long l) {
        this.LJJIIZI = l;
    }

    public final void LJJIIJ(String str) {
        this.LJIILLIIL = str;
    }

    public final void LJJIIJZLJL(String str) {
        this.LJIILL = str;
    }

    public final void LJJIIZ(Map<String, Object> map) {
        this.LJJIFFI = map;
    }

    public final void LJJIIZI(String str) {
        this.LJIJ = str;
    }

    public final void LJJIJ(Boolean bool) {
        this.LJJIJIIJIL = bool;
    }

    public final void LJJIJIIJI(Integer num) {
        this.LJJIIJZLJL = num;
    }

    public final void LJJIJIIJIL(Integer num) {
        this.LJJIIZ = num;
    }

    public final void LJJIJIL(JSBInfoData jSBInfoData) {
        this.LJIIJJI = jSBInfoData;
    }

    public final void LJJIJL(int i) {
        this.LJJIL = i;
    }

    public final void LJJIJLIJ(int i) {
        this.LJJIJLIJ = i;
    }

    public final void LJJIL(List<C1242880iL5> list) {
        this.LJIILJJIL = list;
    }

    public final void LJJIZ(Map<String, C959060axJ> map) {
        this.LJJIJIIJI = map;
    }

    public final void LJJJ(int i) {
        this.LIZJ = i;
    }

    public final void LJJJI(String str) {
        this.LIZLLL = str;
    }

    public final void LJJJIL(Map<String, ? extends Object> map) {
        this.LJ = map;
    }

    public final void LJJJJ(boolean z) {
        this.LJIJJLI = z;
    }

    public final void LJJJJI(UIActionData uIActionData) {
        this.LJJ = uIActionData;
    }

    public final void LJJJJIZL(Long l) {
        this.LJJIJIL = l;
    }

    public final void LJJJJJ(Integer num) {
        this.LJJI = num;
    }

    public final void LJJJJJL(String str) {
        this.LJIIL = str;
    }

    public final void LJJJJL(String str) {
        this.LJIIZILJ = str;
    }

    public final void LJJJJLI(Map<Integer, String> map) {
        this.LJIJJ = map;
    }

    public final void LJJJJLL(List<Integer> list) {
        this.LJIJI = list;
    }

    public final void LJJJJZ(List<C471670IUw> list) {
        this.LJIIIZ = list;
    }

    public final void LJJJJZI(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJJJLIIL(List<UIActionData> list) {
        this.LJIL = list;
    }

    public final void LJJJLL(Boolean bool) {
        this.LJJIJ = bool;
    }

    public final void LJJJLZIJ(boolean z) {
        this.LJII = z;
    }

    public final void LJJJZ(boolean z) {
        this.LJI = z;
    }

    public C1244790iOA(String str, String str2, int i, String str3, Map<String, ? extends Object> map, int i2, boolean z, boolean z2, String str4, List<C471670IUw> list, Map<String, String> map2, JSBInfoData jSBInfoData, String str5, Map<String, String> map3, List<C1242880iL5> list2, String str6, String str7, String str8, String str9, List<Integer> list3, Map<Integer, String> map4, boolean z3, List<UIActionData> list4, UIActionData uIActionData, Integer num, Map<String, Object> map5, boolean z4, boolean z5, boolean z6, Integer num2, Integer num3, Long l, Boolean bool, Map<String, C959060axJ> map6, Boolean bool2, Long l2, boolean z7, int i3, int i4, Integer num4, String str10, Throwable th) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = map;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = list;
        this.LJIIJ = map2;
        this.LJIIJJI = jSBInfoData;
        this.LJIIL = str5;
        this.LJIILIIL = map3;
        this.LJIILJJIL = list2;
        this.LJIILL = str6;
        this.LJIILLIIL = str7;
        this.LJIIZILJ = str8;
        this.LJIJ = str9;
        this.LJIJI = list3;
        this.LJIJJ = map4;
        this.LJIJJLI = z3;
        this.LJIL = list4;
        this.LJJ = uIActionData;
        this.LJJI = num;
        this.LJJIFFI = map5;
        this.LJJII = z4;
        this.LJJIII = z5;
        this.LJJIIJ = z6;
        this.LJJIIJZLJL = num2;
        this.LJJIIZ = num3;
        this.LJJIIZI = l;
        this.LJJIJ = bool;
        this.LJJIJIIJI = map6;
        this.LJJIJIIJIL = bool2;
        this.LJJIJIL = l2;
        this.LJJIJL = z7;
        this.LJJIJLIJ = i3;
        this.LJJIL = i4;
        this.LJJIZ = num4;
        this.LJJJ = str10;
        this.LJJJI = th;
    }
}

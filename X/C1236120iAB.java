package X;

import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iAB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236120iAB {
    public final transient Map<String, Object> LIZ = new LinkedHashMap();

    @SerializedName("sec_result_level")
    public final int LIZIZ;

    @SerializedName("sec_result_action")
    public final String LIZJ;

    @SerializedName("current_page")
    public final String LIZLLL;

    @SerializedName("cert_token")
    public final String LJ;

    @SerializedName("to_handle_package")
    public final String LJFF;

    @SerializedName("traffic_url_scheme")
    public final String LJI;

    @SerializedName("traffic_url_host")
    public final String LJII;

    @SerializedName("traffic_url_path")
    public final String LJIIIIZZ;

    @SerializedName("traffic_action")
    public final String LJIIIZ;

    @SerializedName("traffic_data_type")
    public final String LJIIJ;

    @SerializedName("traffic_category")
    public final String LJIIJJI;

    @SerializedName("traffic_jump_class")
    public final String LJIIL;

    @SerializedName("happens_time")
    public final long LJIILIIL;

    @SerializedName("traffic_url_query_keys")
    public String LJIILJJIL;

    @SerializedName("traffic_url_query_infos")
    public String LJIILL;

    @SerializedName("traffic_bundle_keys")
    public String LJIILLIIL;

    @SerializedName("traffic_bundle_infos")
    public String LJIIZILJ;

    @SerializedName("extra_data")
    public Map<String, ? extends Object> LJIJ;

    @SerializedName("stack_trace")
    public String LJIJI;

    @SerializedName("popup_action")
    public String LJIJJ;

    @SerializedName("hit_scene")
    public String LJIJJLI;

    @SerializedName("ug_last_id")
    public String LJIL;

    @SerializedName("ug_present_id")
    public String LJJ;

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject(C1242220iK1.LIZJ(this));
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public final String LIZ(Intent intent) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Pair pairLIZ = C02G7.LIZ(C0H25.LIZ(intent), C1236480iAl.LIZIZ.LJIIJJI().LIZ());
        try {
            Gson gson = C1242220iK1.LIZ;
            this.LJIILLIIL = C1242220iK1.LIZJ(pairLIZ.getFirst());
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ju.con37.UnitEvent", "extractBundleExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1235250i8m.LIZ("JumpEventReporter", "applyBundleExtra: ", thM1869exceptionOrNullimpl);
        }
        try {
            Gson gson2 = C1242220iK1.LIZ;
            this.LJIIZILJ = C1242220iK1.LIZJ(pairLIZ.getSecond());
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.ju.con37.UnitEvent", "extractBundleExtra", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            C1235250i8m.LIZ("JumpEventReporter", "applyBundleExtra: ", thM1869exceptionOrNullimpl2);
        }
        return this.LJIIZILJ;
    }

    public final void LIZIZ(Uri uri) {
        if (uri != null) {
            List<String> listLIZJ = C1236480iAl.LIZIZ.LJIIJJI().LIZJ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : C02G7.LIZIZ(uri).entrySet()) {
                if (listLIZJ.isEmpty() || listLIZJ.contains(entry.getKey())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
                linkedHashMap.put(entry.getKey(), C02G6.LIZ((String) entry.getValue()));
            }
            this.LJIILJJIL = C1242220iK1.LIZJ(linkedHashMap);
            this.LJIILL = C1242220iK1.LIZJ(linkedHashMap2);
        }
    }

    public C1236120iAB(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, long j, String str12, String str13, String str14, String str15, Map<String, ? extends Object> map, String str16, String str17, String str18, String str19, String str20) {
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = str10;
        this.LJIIL = str11;
        this.LJIILIIL = j;
        this.LJIILJJIL = str12;
        this.LJIILL = str13;
        this.LJIILLIIL = str14;
        this.LJIIZILJ = str15;
        this.LJIJ = map;
        this.LJIJI = str16;
        this.LJIJJ = str17;
        this.LJIJJLI = str18;
        this.LJIL = str19;
        this.LJJ = str20;
    }
}

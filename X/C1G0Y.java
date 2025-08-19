package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1G0Y, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G0Y {
    public Integer LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public Aweme LJ;
    public String LJFF;
    public SimplePromotion LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ = "";
    public C2329411G0a LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public Map<String, String> LJIL;
    public String LJJ;
    public Long LJJI;

    public final void LIZ(C19408410pj c19408410pj) {
        String str;
        Aweme aweme;
        SimplePromotion simplePromotion;
        String str2;
        JSONObject jSONObjectLJ;
        String strOptString;
        JSONObject extraInfoJson;
        String str3;
        String ecomJsonStr;
        String strLIZ;
        String str4;
        String str5;
        String str6;
        String str7;
        String strLIZLLL;
        Integer numLIZJ;
        JSONObject jSONObject;
        Long creativeId;
        String string;
        String str8;
        JSONObject jSONObjectLJ2;
        if (c19408410pj != null) {
            Object obj = c19408410pj.LJ.get("PARAM_AWEME_ID");
            String strLJ = null;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            this.LJFF = str;
            this.LJJI = Long.valueOf(System.currentTimeMillis());
            this.LIZLLL = TextUtils.equals(c19408410pj.LIZJ.getUid(), AccountProxyService.userService().getCurUserId());
            Object obj2 = c19408410pj.LJ.get("PARAM_AWEME");
            if (obj2 instanceof Aweme) {
                aweme = (Aweme) obj2;
            } else {
                aweme = null;
            }
            this.LJ = aweme;
            boolean z = c19408410pj.LJ.get("PARAM_USER_ID") instanceof String;
            Object obj3 = c19408410pj.LJ.get("PARAM_SIMPLE_PROMOTION");
            if (obj3 instanceof SimplePromotion) {
                simplePromotion = (SimplePromotion) obj3;
            } else {
                simplePromotion = null;
            }
            this.LJI = simplePromotion;
            Object obj4 = c19408410pj.LJ.get("PARAM_ECOM_EXTRA");
            if (obj4 instanceof String) {
                str2 = (String) obj4;
            } else {
                str2 = null;
            }
            SimplePromotion simplePromotion2 = this.LJI;
            if ((simplePromotion2 == null || (strOptString = simplePromotion2.getProductId()) == null) && ((jSONObjectLJ = C1027390cjW.LJ(str2)) == null || (strOptString = jSONObjectLJ.optString("pre_product_id")) == null)) {
                Aweme aweme2 = this.LJ;
                if (aweme2 != null && (extraInfoJson = aweme2.getExtraInfoJson()) != null) {
                    strOptString = extraInfoJson.optString("ecom_plant_product_id");
                } else {
                    strOptString = null;
                }
            }
            this.LJIIL = strOptString;
            String strOptString2 = this.LJFF;
            if (strOptString2 == null) {
                JSONObject jSONObjectLJ3 = C1027390cjW.LJ(str2);
                if (jSONObjectLJ3 != null) {
                    strOptString2 = jSONObjectLJ3.optString("pre_group_id");
                } else {
                    strOptString2 = null;
                }
            }
            this.LJIILIIL = strOptString2;
            Object obj5 = c19408410pj.LJ.get("PARAM_LIVE_ROOM_ID");
            if (obj5 instanceof String) {
                str3 = (String) obj5;
            } else {
                str3 = null;
            }
            this.LJIILJJIL = str3;
            Aweme aweme3 = this.LJ;
            String str9 = "";
            if (aweme3 == null || (ecomJsonStr = aweme3.getEcomJsonStr()) == null) {
                ecomJsonStr = "";
            }
            this.LJIJJLI = ecomJsonStr;
            this.LJIL = C1027220cjF.LIZIZ().getCommerceEventParams(this.LJ);
            Aweme aweme4 = this.LJ;
            if (aweme4 == null) {
                strLIZ = "";
            } else {
                strLIZ = AwemeRawAdExtensions.LIZ(aweme4);
            }
            this.LJJ = strLIZ;
            Object obj6 = c19408410pj.LJ.get("PARAM_ENTER_FROM");
            if (!(obj6 instanceof String) || (str4 = (String) obj6) == null) {
                if (this.LIZLLL) {
                    str4 = "personal_homepage";
                } else {
                    str4 = "others_homepage";
                }
            }
            this.LJII = str4;
            Object obj7 = c19408410pj.LJ.get("PARAM_ENTER_METHOD");
            if (obj7 instanceof String) {
                str5 = (String) obj7;
            } else {
                str5 = null;
            }
            this.LJIIIIZZ = str5;
            Object obj8 = c19408410pj.LJ.get("PARAM_METHOD_FROM");
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            if (Intrinsics.areEqual(obj8, "click_title")) {
                str6 = "click_name";
            } else if (Intrinsics.areEqual(obj8, "click_avatar")) {
                str6 = "click_head";
            } else {
                str6 = this.LJIIIIZZ;
            }
            this.LJIIIIZZ = str6;
            Object obj9 = c19408410pj.LJ.get("PARAM_ENTER_FROM_MERGE");
            if (!(obj9 instanceof String) || (str7 = (String) obj9) == null) {
                str7 = this.LJII;
            }
            this.LJIIIZ = str7;
            String str10 = this.LJIIIIZZ;
            if (str10 == null) {
                if (this.LIZLLL) {
                    str10 = "click_personal_store";
                } else {
                    str10 = "click_others_store";
                }
            }
            this.LJIIJ = str10;
            String str11 = "live";
            int adType = 0;
            if (!StringsKt__StringsJVMKt.equals$default(this.LJII, "live", false, 2, null)) {
                if (!C1027390cjW.LIZ(this.LJFF) && !StringsKt__StringsJVMKt.equals$default(this.LJII, "homepage_hot", false, 2, null) && !StringsKt__StringsJVMKt.equals$default(this.LJII, "homepage_follow", false, 2, null)) {
                    str11 = "others";
                } else {
                    str11 = UGCMonitor.TYPE_VIDEO;
                }
            }
            this.LJIIJJI = str11;
            Object obj10 = c19408410pj.LJ.get("PARAM_SILENT");
            if ((obj10 instanceof String) && (str8 = (String) obj10) != null && (jSONObjectLJ2 = C1027390cjW.LJ(str8)) != null) {
                this.LJIILLIIL = jSONObjectLJ2.optString("search_params", "");
                this.LJIJJ = jSONObjectLJ2.optString("entrance_info", "");
                this.LJIILL = jSONObjectLJ2.optString("search_jump", "");
                this.LJIIZILJ = jSONObjectLJ2.optString("previous_page", "");
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = this.LJIJJ;
            Aweme aweme5 = this.LJ;
            if (aweme5 != null) {
                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null || (jSONObject = C1027390cjW.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5);
                    if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null && (string = creativeId.toString()) != null) {
                        str9 = string;
                    }
                    jSONObject.put("cid", str9);
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5);
                    if (awemeRawAdLIZIZ2 != null) {
                        adType = awemeRawAdLIZIZ2.getAdType();
                    }
                    jSONObject.put("ad_type", adType);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pr.sho28.sho52", "apadi", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("CommerceService " + e);
                }
            }
            this.LJIJJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            String str12 = c19408410pj.LIZLLL.cardData;
            if ((!Intrinsics.areEqual(this.LJIJ, str12)) && str12 != null) {
                C2329411G0a c2329411G0a = (C2329411G0a) GsonProtectorUtils.fromJson(new Gson(), str12, C2329411G0a.class);
                this.LJIJI = c2329411G0a;
                if (c2329411G0a != null) {
                    strLIZLLL = c2329411G0a.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                this.LIZJ = strLIZLLL;
                C2329411G0a c2329411G0a2 = this.LJIJI;
                if (c2329411G0a2 != null) {
                    numLIZJ = c2329411G0a2.LIZJ();
                } else {
                    numLIZJ = null;
                }
                this.LIZ = numLIZJ;
                C2329411G0a c2329411G0a3 = this.LJIJI;
                if (c2329411G0a3 != null) {
                    strLJ = c2329411G0a3.LJ();
                }
                this.LIZIZ = strLJ;
                this.LJIJ = str12;
            }
        }
    }
}

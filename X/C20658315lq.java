package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodParams;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.BenefitInfo;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.BenefitPoint;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20658315lq {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Bundle bundle) {
        JSONObject jSONObjectLJ;
        String strOptString;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("request_additions");
        if (string == null || (jSONObjectLJ = C1027390cjW.LJ(string)) == null || (strOptString = jSONObjectLJ.optString("marketing_channel")) == null) {
            return "";
        }
        return strOptString;
    }

    public static String LIZJ(Bundle bundle) {
        JSONObject jSONObjectLJ;
        JSONObject jSONObjectLJ2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://ec_goods_detail/");
        c1440650nU4.LIZLLL("author_id", bundle.getString("author_id"));
        c1440650nU4.LIZLLL("kol_id", bundle.getString("author_id"));
        c1440650nU4.LIZLLL("sec_author_id", bundle.getString("sec_author_id"));
        c1440650nU4.LIZLLL("promotion_id", bundle.getString("promotion_id"));
        c1440650nU4.LIZLLL("product_id", bundle.getString("product_id"));
        c1440650nU4.LIZLLL("commodity_id", bundle.getString("promotion_id"));
        c1440650nU4.LIZLLL("commodity_type", String.valueOf(bundle.getLong("promotion_source", -1L)));
        c1440650nU4.LIZJ("promotion_source", bundle.getLong("promotion_source", -1L));
        c1440650nU4.LIZLLL("enter_method", bundle.getString("enter_method"));
        c1440650nU4.LIZLLL("item_id", bundle.getString("item_id"));
        String string = bundle.getString("meta_param", "");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (string != null && (jSONObjectLJ = C1027390cjW.LJ(string)) != null) {
            String strOptString = jSONObjectLJ.optString("entrance_info");
            if (strOptString != null && C1027390cjW.LIZ(strOptString) && (jSONObjectLJ2 = C1027390cjW.LJ(strOptString)) != null) {
                jSONObjectLJ2.put("share_content", "product_detail");
                jSONObjectLJ2.put("share_object", "chat_merge");
                jSONObjectLJ.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ2));
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
        }
        c1440650nU4.LIZLLL("meta_params", C1027810ckC.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "chat_merge"));
        c1440650nU4.LIZLLL("source_page", "chat");
        AnchorV3GoodParams anchorV3GoodParams = AnchorV3GoodParams.INSTANCE;
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(bundle.getString("source_page"), "good");
        anchorV3GoodParams.getClass();
        C1094460eTh.LIZ(c1440650nU4, mapLIZ);
        c1440650nU4.LIZLLL("request_additions", bundle.getString("request_additions"));
        c1440650nU4.LIZIZ("channel_type", bundle.getInt("channel_type", 0));
        c1440650nU4.LIZLLL("channel_id", bundle.getString("channel_id"));
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        return strLJ;
    }

    public static JSONObject LIZ(Bundle bundle) {
        String string;
        JSONObject jSONObjectLJ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("button_location", bundle.getString("button_location", "product_card"));
            jSONObject.put("log_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            jSONObject.put("shop_id", bundle.getString("shop_id"));
            jSONObject.put("ecom_scene_id", bundle.getString("ecom_scene_id"));
            jSONObject.put("contact_list", bundle.getString("contact_list"));
            jSONObject.put("ngroup_buy_token", bundle.getString("ngroup_buy_token"));
            jSONObject.put("share_extra_info", bundle.getString("share_extra_info"));
            jSONObject.put("enter_from", bundle.getString("source_page"));
            jSONObject.put("shop_id", bundle.getString("shop_id"));
            jSONObject.put("author_id", bundle.getString("author_id"));
            jSONObject.put("kol_id", bundle.getString("kol_id"));
            jSONObject.put("sec_author_id", bundle.getString("sec_author_id"));
            jSONObject.put("promotion_id", bundle.getString("promotion_id"));
            jSONObject.put("product_id", bundle.getString("product_id"));
            jSONObject.put("commodity_id", bundle.getString("promotion_id"));
            jSONObject.put("commodity_type", String.valueOf(bundle.getLong("promotion_source", -1L)));
            jSONObject.put("enter_method", bundle.getString("enter_method"));
            jSONObject.put("item_id", bundle.getString("item_id"));
            jSONObject.put("request_additions", bundle.getString("request_additions"));
            jSONObject.put("channel_id", bundle.getString("channel_id"));
            jSONObject.put("channel_type", String.valueOf(bundle.getInt("channel_type", 0)));
            jSONObject.put("meta_params", bundle.getString("meta_param"));
            String string2 = bundle.getString("meta_param");
            if (C1027390cjW.LIZ(string2) && (jSONObjectLJ = C1027390cjW.LJ(string2)) != null) {
                string = jSONObjectLJ.optString("enter_from");
                Intrinsics.checkNotNullExpressionValue(string, "optString(...)");
            } else {
                string = "";
            }
            InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
            String string3 = bundle.getString("share_action_type");
            if (!C1027390cjW.LIZ(string)) {
                string = bundle.getString("source_page");
            }
            String strLIZLLL = shareService.LIZLLL(bundle, string3, string);
            if (strLIZLLL != null) {
                JSONObject jSONObject3 = new JSONObject(strLIZLLL);
                jSONObject3.put("channel_id", bundle.getString("channel_id"));
                jSONObject3.put("channel_type", bundle.getInt("channel_type"));
                jSONObject.put("ecom_share_track_params", String.valueOf(jSONObject3));
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.goo10", "gbeshexpar", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    public static void LIZLLL(C20660015m7 dto, AnchorV3GoodSharePackage sharePackage) {
        Object objCreateFailure;
        BenefitInfo benefitInfoLIZIZ;
        int iIntValue;
        Integer crowdType;
        int iIntValue2;
        Integer contactType;
        String contactId;
        String des;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(dto, "dto");
        try {
            C20661015mH c20661015mHLIZ = dto.LIZ();
            objCreateFailure = null;
            if (c20661015mHLIZ != null && (benefitInfoLIZIZ = c20661015mHLIZ.LIZIZ()) != null) {
                Bundle extras = sharePackage.getExtras();
                extras.putBoolean("has_benefit", true);
                extras.putString("benefit_title", benefitInfoLIZIZ.getTitle());
                extras.putString("benefit_sub_title", benefitInfoLIZIZ.getSubTitle());
                extras.putString("benefit_sub_title_high", benefitInfoLIZIZ.getSubTitleHigh());
                extras.putString("benefit_land_page_dec", benefitInfoLIZIZ.getLandPageDec());
                extras.putString("benefit_land_page", benefitInfoLIZIZ.getLandPage());
                extras.putString("benefit_group_info", benefitInfoLIZIZ.getGroupInfo());
                extras.putString("edit_text", benefitInfoLIZIZ.getEditText());
                List<BenefitPoint> benefitPoint = benefitInfoLIZIZ.getBenefitPoint();
                if (benefitPoint != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(benefitPoint, 10));
                    for (BenefitPoint benefitPoint2 : benefitPoint) {
                        if (benefitPoint2 != null) {
                            des = benefitPoint2.getDes();
                        } else {
                            des = null;
                        }
                        arrayList.add(des);
                    }
                    extras.putStringArray("benefit_des_list", (String[]) arrayList.toArray(new String[0]));
                }
                List<BenefitPoint> benefitPoint3 = benefitInfoLIZIZ.getBenefitPoint();
                if (benefitPoint3 != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(benefitPoint3, 10));
                    for (BenefitPoint benefitPoint4 : benefitPoint3) {
                        if (benefitPoint4 != null) {
                            contactId = benefitPoint4.getContactId();
                        } else {
                            contactId = null;
                        }
                        arrayList2.add(contactId);
                    }
                    extras.putStringArray("benefit_contact_id_list", (String[]) arrayList2.toArray(new String[0]));
                }
                List<BenefitPoint> benefitPoint5 = benefitInfoLIZIZ.getBenefitPoint();
                if (benefitPoint5 != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(benefitPoint5, 10));
                    for (BenefitPoint benefitPoint6 : benefitPoint5) {
                        if (benefitPoint6 != null && (contactType = benefitPoint6.getContactType()) != null) {
                            iIntValue2 = contactType.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        arrayList3.add(Integer.valueOf(iIntValue2));
                    }
                    extras.putIntArray("benefit_user_type_list", CollectionsKt___CollectionsKt.toIntArray(arrayList3));
                }
                List<BenefitPoint> benefitPoint7 = benefitInfoLIZIZ.getBenefitPoint();
                if (benefitPoint7 != null) {
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(benefitPoint7, 10));
                    for (BenefitPoint benefitPoint8 : benefitPoint7) {
                        if (benefitPoint8 != null && (crowdType = benefitPoint8.getCrowdType()) != null) {
                            iIntValue = crowdType.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        arrayList4.add(Integer.valueOf(iIntValue));
                    }
                    extras.putIntArray("benefit_crowd_type_list", CollectionsKt___CollectionsKt.toIntArray(arrayList4));
                }
                Map<String, String> extra = benefitInfoLIZIZ.getExtra();
                if (extra != null) {
                    String str = extra.get("page_scene");
                    if (str != null) {
                        extras.putString("page_scene", str);
                    }
                    String str2 = extra.get("group_status");
                    if (str2 != null) {
                        extras.putString("group_status", str2);
                    }
                }
                objCreateFailure = extras;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.goo10", "pubeni", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C344170DUm.LIZJ(thM1869exceptionOrNullimpl.toString());
        }
    }
}

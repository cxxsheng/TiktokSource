package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.167e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207647167e {
    public static String LIZ = "";

    public static Map LIZ(PoiBundle poiBundle) throws JSONException {
        String str;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        String str6;
        int i2;
        String string;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        Object objCreateFailure;
        List<String> listLJJJ;
        String str12;
        String str13;
        Object objCreateFailure2;
        String str14;
        String str15;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str16 = "";
        if (poiBundle != null) {
            poiBundle.poiChannel = "";
            poiBundle.previousPageExtra = poiBundle.from;
            poiBundle.fromExtra = "poi_page";
            if (!poiBundle.isGrouponAnchor && !poiBundle.isMiniShowAnchor && !Intrinsics.areEqual(poiBundle.enterSource, "poi_collect")) {
                str15 = null;
            } else {
                str15 = poiBundle.grouponProductId;
            }
            poiBundle.topSpuId = str15;
            C1919760zwp c1919760zwpLIZJ = HostServiceUtilsKt.LJIIJJI().LIZJ(poiBundle.awemeid);
            String str17 = c1919760zwpLIZJ.LIZ;
            if (str17 == null) {
                str17 = "";
            }
            poiBundle.adCreativeId = str17;
            String str18 = c1919760zwpLIZJ.LIZIZ;
            if (str18 == null) {
                str18 = "";
            }
            poiBundle.adLogExtra = str18;
            String str19 = c1919760zwpLIZJ.LIZJ;
            if (str19 == null) {
                str19 = "";
            }
            poiBundle.adGroupId = str19;
        }
        if (poiBundle != null) {
            str = poiBundle.from;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        if (poiBundle != null) {
            str2 = poiBundle.poiId;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("poi_id", str2);
        if (poiBundle != null) {
            str3 = poiBundle.topSpuId;
        } else {
            str3 = null;
        }
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("top_spu_id", str3);
        linkedHashMap.put("extensions", "all");
        linkedHashMap.put("display_style", 2);
        boolean z = false;
        if (poiBundle != null && poiBundle.isPreviewMode) {
            i = 1;
        } else {
            i = 0;
        }
        linkedHashMap.put("is_preview", Integer.valueOf(i));
        InterfaceC207655167m interfaceC207655167mLJIIJJI = HostServiceUtilsKt.LJIIJJI();
        if (poiBundle != null) {
            str4 = poiBundle.awemeid;
        } else {
            str4 = null;
        }
        linkedHashMap.put("from_ads", Integer.valueOf(interfaceC207655167mLJIIJJI.LJFF(str4)));
        if (poiBundle != null) {
            str5 = poiBundle.awemeid;
        } else {
            str5 = null;
        }
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("item_id", str5);
        linkedHashMap.put("scene_type", 1);
        linkedHashMap.put("detail_struct_type", 2);
        String str20 = C11HP.LIZ;
        JSONObject jSONObjectPut = new JSONObject().put("pic_large_shrink", C11HP.LIZ).put("pic_medium_shrink", C11HP.LIZIZ).put("tag_rate_shrink", C11HP.LIZJ);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …Y, TAG_RATE_SHRINK_VALUE)");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "PoiImageSizeConfig.getPo…ShrinkConfig().toString()");
        linkedHashMap.put("img_shrink", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        linkedHashMap.put("need_highlight_videos", 0);
        if (poiBundle != null) {
            str6 = poiBundle.enterSource;
        } else {
            str6 = null;
        }
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("enter_source", str6);
        if (poiBundle != null && poiBundle.isGrouponAnchor) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        linkedHashMap.put("is_indirect_poi", Integer.valueOf(i2));
        linkedHashMap.put("city_code", HostServiceUtilsKt.LJIILL().getCurrentCityCode());
        linkedHashMap.put("detail_color_type", 1);
        if (poiBundle == null || (string = Integer.valueOf(poiBundle.spuPlatformSources).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("spu_platform_sources", string);
        linkedHashMap.put("disable_liveroom_loader", Long.valueOf(HostServiceUtilsKt.LJJLIIIJILLIZJL().LJII()));
        if (poiBundle != null) {
            str7 = poiBundle.sessionId;
        } else {
            str7 = null;
        }
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("poi_enter_id", str7);
        if (poiBundle != null) {
            if (poiBundle.hasActivity) {
                str14 = ProfileManager.VERSION;
            } else {
                str14 = "0";
            }
            linkedHashMap.put("has_activity", str14);
        }
        if (poiBundle != null) {
            str8 = poiBundle.tabId;
        } else {
            str8 = null;
        }
        if (str8 == null) {
            str8 = "";
        }
        linkedHashMap.put("tab_id", str8);
        if (poiBundle != null) {
            str9 = poiBundle.tabScene;
        } else {
            str9 = null;
        }
        if (str9 == null) {
            str9 = "";
        }
        linkedHashMap.put("tab_scene", str9);
        if (poiBundle != null) {
            str10 = poiBundle.scrollToComponent;
        } else {
            str10 = null;
        }
        if (str10 == null) {
            str10 = "";
        }
        linkedHashMap.put("scroll_to_component", str10);
        if (poiBundle != null) {
            str11 = poiBundle.scrollToSubview;
        } else {
            str11 = null;
        }
        if (str11 == null) {
            str11 = "";
        }
        linkedHashMap.put("scroll_to_subview", str11);
        linkedHashMap.put("show_rate_digg_hint", Integer.valueOf(!HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "has_show_digg_tip", false) ? 1 : 0));
        linkedHashMap.put("is_new_interaction", ProfileManager.VERSION);
        linkedHashMap.put("trip_head_image_expand_opt", 3);
        try {
            objCreateFailure = (String) PoiTempo2JsonConfig.LIZIZ.getValue();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.api.poi86", "bubizp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        if (objCreateFailure == null) {
            objCreateFailure = "";
        }
        linkedHashMap.put("poi_tempo2_json_config", objCreateFailure);
        if (poiBundle != null && (str13 = poiBundle.searchParams) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str13);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("enter_from", jSONObject.opt("enter_from"));
                jSONObject2.putOpt("enter_method", jSONObject.opt("enter_method"));
                jSONObject2.putOpt("search_keyword", jSONObject.opt("search_keyword"));
                jSONObject2.putOpt("token_type", jSONObject.opt("token_type"));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "reqSearchParams.toString()");
                linkedHashMap.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.lo.p.new1.api.poi86", "bubizp", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Result.m1865boximpl(objCreateFailure2);
        }
        if (poiBundle != null && (str12 = poiBundle.forwardParams) != null) {
            linkedHashMap.put("forward_params", str12);
        }
        if (poiBundle != null) {
            try {
                PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
                if (poiSettingLIZ != null) {
                    listLJJJ = poiSettingLIZ.LJJJ();
                } else {
                    listLJJJ = null;
                }
                if (listLJJJ == null || listLJJJ.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    JSONObject jSONObject3 = new JSONObject();
                    for (String str21 : listLJJJ) {
                        Object objLIZIZ = C207646167d.LIZIZ(poiBundle, str21);
                        if (objLIZIZ != null && C028N.LIZ(objLIZIZ.toString())) {
                            jSONObject3.put(str21, objLIZIZ);
                        }
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "jsonObject.toString()");
                    str16 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.lo.p.new1.api.poi86", "gvabsck", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                if (thM1869exceptionOrNullimpl != null) {
                    HostServiceUtilsKt.LJJLIIIJJI().ensureNotReachHere(thM1869exceptionOrNullimpl, "get value by schemakey failed");
                }
            }
        }
        LIZ = str16;
        return linkedHashMap;
    }
}

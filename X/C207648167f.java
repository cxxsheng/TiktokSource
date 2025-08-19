package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.common.utils.JsonParseUtils;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.poi.utils.backtopage.PageStackLifecycle;
import com.bytedance.locallife.poi.utils.backtopage.PoiPageControl;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.bean.BackToPoiParam;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.167f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207648167f {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final JSONObject LIZJ(JSONObject... objs) throws JSONException {
        Intrinsics.checkNotNullParameter(objs, "objs");
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : objs) {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "obj.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
        }
        return jSONObject;
    }

    public static JSONObject LJ(String str) {
        Object objCreateFailure;
        try {
            if (str == null) {
                str = "{}";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.con.mob.poi17", "safpa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new JSONObject();
        }
        return (JSONObject) objCreateFailure;
    }

    public static String LIZ(PoiBundle poiBundle) {
        String strLIZJ;
        List<BackToPoiParam> list;
        String strLIZIZ;
        boolean z = true;
        if (PoiPageControl.b.getValue().intValue() == 1) {
            String str = poiBundle.carryExtraParams;
            if (str == null) {
                return "";
            }
            return str;
        }
        String str2 = poiBundle.carryExtraParams;
        if (str2 != null) {
            try {
                if (C028N.LIZ(str2)) {
                    HashMap map = (HashMap) GsonProtectorUtils.fromJson(JsonParseUtils.LIZ(), str2, (Class) new HashMap().getClass());
                    String str3 = poiBundle.lifeBdxTag;
                    PageStackLifecycle pageStackLifecycleLIZ = C1908740zf3.LIZ();
                    pageStackLifecycleLIZ.getClass();
                    if (str3 != null && str3.length() != 0) {
                        z = false;
                    }
                    if (z || (list = (List) pageStackLifecycleLIZ.d.getValue()) == null) {
                        strLIZJ = "";
                    } else {
                        for (BackToPoiParam backToPoiParam : list) {
                            if (backToPoiParam == null || (strLIZIZ = backToPoiParam.LIZIZ()) == null) {
                                strLIZIZ = "";
                            }
                            if (Intrinsics.areEqual(str3, strLIZIZ)) {
                                if (backToPoiParam != null) {
                                    strLIZJ = backToPoiParam.LIZJ();
                                } else {
                                    strLIZJ = null;
                                }
                            }
                        }
                        strLIZJ = "";
                    }
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    String json = GsonProtectorUtils.toJson(JsonParseUtils.LIZ(), map);
                    Intrinsics.checkNotNullExpressionValue(json, "toJSONString(carryExtraMap)");
                    return json;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.mob.poi17", "gecar5exp", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZIZ(e);
            }
        }
        return "";
    }

    public static String LIZIZ(PoiStruct poiStruct, PoiBundle poiBundle) throws JSONException {
        String cityCode;
        String str;
        String str2 = poiBundle.enterMethod;
        String str3 = "";
        if (str2 == null && (str2 = poiBundle.clickMethod) == null) {
            str2 = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("initial_container", "poi_page");
        String str4 = poiBundle.from;
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("initial_container_enter_page", str4);
        jSONObject.put("initial_container_enter_method", str2);
        String str5 = poiBundle.awemeid;
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("initial_group_id", str5);
        String str6 = poiBundle.poiId;
        if (str6 == null) {
            str6 = "";
        }
        jSONObject.put("initial_page_poi_id", str6);
        String str7 = poiBundle.backendType;
        if (str7 != null) {
            str3 = str7;
        }
        jSONObject.put("initial_page_poi_backend_type", str3);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        if (poiStruct != null) {
            cityCode = poiStruct.getCityCode();
        } else {
            cityCode = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(cityCode)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("initial_page_poi_device_samecity", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static void LIZLLL(long j, PoiBundle poiBundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (j > 0) {
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", "poi_page");
            c1909230zfq.LJ("city_info", HostServiceUtilsKt.LJIILL().LIZLLL());
            String str8 = null;
            if (poiBundle != null) {
                str = poiBundle.from;
            } else {
                str = null;
            }
            c1909230zfq.LJ("enter_method", str);
            c1909230zfq.LIZIZ(j, "duration");
            if (poiBundle != null) {
                str2 = poiBundle.poiId;
            } else {
                str2 = null;
            }
            c1909230zfq.LJ("poi_id", str2);
            if (poiBundle != null) {
                str3 = poiBundle.poiType;
            } else {
                str3 = null;
            }
            c1909230zfq.LJ("poi_type", str3);
            if (poiBundle != null) {
                str4 = poiBundle.awemeid;
            } else {
                str4 = null;
            }
            c1909230zfq.LJ("group_id", str4);
            if (poiBundle != null) {
                str5 = poiBundle.authorId;
            } else {
                str5 = null;
            }
            c1909230zfq.LJ("author_id", str5);
            if (poiBundle != null) {
                str6 = poiBundle.poiChannel;
            } else {
                str6 = null;
            }
            c1909230zfq.LJ("poi_channel", str6);
            c1909230zfq.LJ("page_type", "list");
            if (poiBundle != null) {
                str7 = poiBundle.backendType;
            } else {
                str7 = null;
            }
            c1909230zfq.LJ("is_important_poi", C1A17.LIZ(str7));
            if (poiBundle != null) {
                str8 = poiBundle.from;
            }
            c1909230zfq.LJ("previous_page", str8);
            C1908660zev.LIZIZ(poiBundle, "stay_time", c1909230zfq);
        }
    }
}

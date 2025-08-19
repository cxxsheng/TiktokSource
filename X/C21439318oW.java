package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.core.vmsdk.VmSdkConfig;
import com.bytedance.android.ec.core.vmsdk.VmSdkService;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.livesdk.livecommerce.network.monitor.ECMonitorPathWhiteList;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18oW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21439318oW {
    public static final C21439318oW LIZ = new C21439318oW();
    public static ECMonitorPathWhiteList LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.18oX] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.18oY] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.18oX] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.18oY] */
    @JvmStatic
    public static final void LIZ(C21386718g2<Object> monitorData, String apiUrl) throws JSONException {
        String strLJIJJ;
        String strLJIJJ2;
        String strLJIJJ3;
        String strLJIJJ4;
        List<String> paths;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        LIZ.getClass();
        String path = Uri.parse(apiUrl).getPath();
        String str = "";
        if (path == null) {
            path = "";
        }
        monitorData.LJ = path;
        C967900bBZ c967900bBZ = monitorData.LJIIIIZZ;
        if (c967900bBZ == null || c967900bBZ.LIZIZ() == null) {
            C967900bBZ c967900bBZ2 = monitorData.LJIIIIZZ;
            if (c967900bBZ2 == null) {
                c967900bBZ2 = new C967900bBZ(null, null, null);
            }
            monitorData.LJIIIIZZ = C967900bBZ.LIZ(c967900bBZ2, path);
        }
        boolean ec_live_enable_api_jsverify_helper = ECSettingKeys.getEC_LIVE_ENABLE_API_JSVERIFY_HELPER();
        String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
        if (ec_live_enable_api_jsverify_helper) {
            try {
                Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
                if (applicationContext != null) {
                    VmSdkService vmSdkService = VmSdkService.getInstance();
                    String strLJIIIZ = VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().LJIIIZ();
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "";
                    }
                    JsWorkerWrapper jsWorker = vmSdkService.getJsWorker(applicationContext, new VmSdkConfig(strLJIIIZ, "ecom_live_api_monitor", false, null, null, 508));
                    if (jsWorker != null) {
                        String[] strArr = new String[5];
                        C967900bBZ c967900bBZ3 = monitorData.LJIIIIZZ;
                        if (c967900bBZ3 == null || (strLJIJJ = C337620D5h.LJIJJ(c967900bBZ3)) == null) {
                            strLJIJJ = "";
                        }
                        strArr[0] = strLJIJJ;
                        C967930bBc c967930bBc = monitorData.LJIIIZ;
                        if (c967930bBc == null || (strLJIJJ2 = C337620D5h.LJIJJ(c967930bBc)) == null) {
                            strLJIJJ2 = "";
                        }
                        strArr[1] = strLJIJJ2;
                        strArr[2] = String.valueOf(monitorData.LIZLLL);
                        C1293220jeH c1293220jeH = monitorData.LJIIJ;
                        if (c1293220jeH == null || (strLJIJJ3 = C337620D5h.LJIJJ(c1293220jeH)) == null) {
                            strLJIJJ3 = "";
                        }
                        strArr[3] = strLJIJJ3;
                        C967910bBa c967910bBa = monitorData.LJIIJJI;
                        if (c967910bBa != null && (strLJIJJ4 = C337620D5h.LJIJJ(c967910bBa)) != null) {
                            str = strLJIJJ4;
                        }
                        strArr[4] = str;
                        jsWorker.executeJsFunction("app.monitor", strArr);
                    }
                }
                if (monitorData.LIZLLL == 0 && monitorData.LIZJ == 0) {
                    C2214481Bf1.LIZ.getClass();
                    C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("Live");
                    ?? r1 = new Object() { // from class: X.18oY

                        @SerializedName("host")
                        public String LIZ;

                        @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
                        public String LIZIZ;

                        @SerializedName("log_id")
                        public String LIZJ;

                        @SerializedName("status_code")
                        public Integer LIZLLL;

                        @SerializedName("status_msg")
                        public String LJ;

                        public final void LIZ(String str3) {
                            this.LIZJ = str3;
                        }

                        public final void LIZIZ(String str3) {
                            this.LIZIZ = str3;
                        }

                        public final void LIZJ(Integer num) {
                            this.LIZLLL = num;
                        }

                        public final void LIZLLL(String str3) {
                            this.LJ = str3;
                        }
                    };
                    r1.LIZIZ(monitorData.LJ);
                    r1.LIZJ(Integer.valueOf(monitorData.LIZJ));
                    r1.LIZLLL(monitorData.LJI);
                    String str3 = monitorData.LJII;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    r1.LIZ(str2);
                    c2214471Bf0LIZ.LIZJ(null, r1);
                    return;
                }
                C2214481Bf1.LIZ.getClass();
                C2214471Bf0 c2214471Bf0LIZ2 = C2214481Bf1.LIZ("Live");
                ?? r12 = new Object() { // from class: X.18oX

                    @SerializedName("host")
                    public String LIZ;

                    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
                    public String LIZIZ;

                    @SerializedName("log_id")
                    public String LIZJ;

                    @SerializedName("error_code")
                    public Integer LIZLLL;

                    @SerializedName("status_code")
                    public Integer LJ;

                    @SerializedName("status_msg")
                    public String LJFF;

                    public final void LIZ(Integer num) {
                        this.LIZLLL = num;
                    }

                    public final void LIZIZ(String str4) {
                        this.LIZJ = str4;
                    }

                    public final void LIZJ(String str4) {
                        this.LIZIZ = str4;
                    }

                    public final void LIZLLL(Integer num) {
                        this.LJ = num;
                    }

                    public final void LJ(String str4) {
                        this.LJFF = str4;
                    }
                };
                r12.LIZJ(monitorData.LJ);
                r12.LIZLLL(Integer.valueOf(monitorData.LIZJ));
                r12.LJ(monitorData.LJI);
                r12.LIZ(Integer.valueOf(monitorData.LIZLLL));
                String str4 = monitorData.LJII;
                if (str4 != null) {
                    str2 = str4;
                }
                r12.LIZIZ(str2);
                c2214471Bf0LIZ2.LIZIZ(null, r12);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.n.ecn2", "molivcom7apivmsdk", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return;
            }
        }
        if (EComABUtils.enableCommonNetworkReport()) {
            if (LIZIZ == null) {
                JsonUtil jsonUtil = JsonUtil.INSTANCE;
                String strEnableCommonNetworkReportPaths = EComABUtils.enableCommonNetworkReportPaths();
                Intrinsics.checkNotNullExpressionValue(strEnableCommonNetworkReportPaths, "enableCommonNetworkReportPaths(...)");
                ECMonitorPathWhiteList eCMonitorPathWhiteList = (ECMonitorPathWhiteList) jsonUtil.fromJson(strEnableCommonNetworkReportPaths, ECMonitorPathWhiteList.class);
                if (eCMonitorPathWhiteList == null) {
                    eCMonitorPathWhiteList = new ECMonitorPathWhiteList();
                }
                LIZIZ = eCMonitorPathWhiteList;
            }
            ECMonitorPathWhiteList eCMonitorPathWhiteList2 = LIZIZ;
            if (eCMonitorPathWhiteList2 != null && (paths = eCMonitorPathWhiteList2.getPaths()) != null && (!paths.isEmpty()) && !paths.contains(monitorData.LJ)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("http_code", monitorData.LIZIZ);
                jSONObject.put("status_code", monitorData.LIZJ);
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, monitorData.LJ);
                jSONObject.put("error_code", monitorData.LIZLLL);
                String str5 = monitorData.LJII;
                if (str5 == null) {
                    str5 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                jSONObject.put("log_id", str5);
                String str6 = (String) ((HashMap) monitorData.LJIIL).get("request_scene");
                if (str6 != null) {
                    str = str6;
                }
                jSONObject.put("request_scene", str);
                ECMonitorService.Companion.monitorEvent("ec_live_common_network", jSONObject, new JSONObject().put("duration", monitorData.LJFF), null);
                if (monitorData.LIZLLL == 0 && monitorData.LIZJ == 0) {
                    C2214481Bf1.LIZ.getClass();
                    C2214471Bf0 c2214471Bf0LIZ3 = C2214481Bf1.LIZ("Live");
                    ?? r13 = new Object() { // from class: X.18oY

                        @SerializedName("host")
                        public String LIZ;

                        @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
                        public String LIZIZ;

                        @SerializedName("log_id")
                        public String LIZJ;

                        @SerializedName("status_code")
                        public Integer LIZLLL;

                        @SerializedName("status_msg")
                        public String LJ;

                        public final void LIZ(String str32) {
                            this.LIZJ = str32;
                        }

                        public final void LIZIZ(String str32) {
                            this.LIZIZ = str32;
                        }

                        public final void LIZJ(Integer num) {
                            this.LIZLLL = num;
                        }

                        public final void LIZLLL(String str32) {
                            this.LJ = str32;
                        }
                    };
                    r13.LIZIZ(monitorData.LJ);
                    r13.LIZJ(Integer.valueOf(monitorData.LIZJ));
                    r13.LIZLLL(monitorData.LJI);
                    String str7 = monitorData.LJII;
                    if (str7 != null) {
                        str2 = str7;
                    }
                    r13.LIZ(str2);
                    c2214471Bf0LIZ3.LIZJ(null, r13);
                    return;
                }
                C2214481Bf1.LIZ.getClass();
                C2214471Bf0 c2214471Bf0LIZ4 = C2214481Bf1.LIZ("Live");
                ?? r14 = new Object() { // from class: X.18oX

                    @SerializedName("host")
                    public String LIZ;

                    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
                    public String LIZIZ;

                    @SerializedName("log_id")
                    public String LIZJ;

                    @SerializedName("error_code")
                    public Integer LIZLLL;

                    @SerializedName("status_code")
                    public Integer LJ;

                    @SerializedName("status_msg")
                    public String LJFF;

                    public final void LIZ(Integer num) {
                        this.LIZLLL = num;
                    }

                    public final void LIZIZ(String str42) {
                        this.LIZJ = str42;
                    }

                    public final void LIZJ(String str42) {
                        this.LIZIZ = str42;
                    }

                    public final void LIZLLL(Integer num) {
                        this.LJ = num;
                    }

                    public final void LJ(String str42) {
                        this.LJFF = str42;
                    }
                };
                r14.LIZJ(monitorData.LJ);
                r14.LIZLLL(Integer.valueOf(monitorData.LIZJ));
                r14.LJ(monitorData.LJI);
                r14.LIZ(Integer.valueOf(monitorData.LIZLLL));
                String str8 = monitorData.LJII;
                if (str8 != null) {
                    str2 = str8;
                }
                r14.LIZIZ(str2);
                c2214471Bf0LIZ4.LIZIZ(null, r14);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.n.ecn2", "molivcom7apirebe", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e2);
            }
        }
    }
}

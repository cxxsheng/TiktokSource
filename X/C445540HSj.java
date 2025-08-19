package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IMultipartUploader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445540HSj {
    public static String LIZ = "https://mon.zijieapi.com/monitor/collect/c/logcollect";

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0142: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:57:0x0157 (LINE:117899586), block:B:50:0x0142 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0150: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:57:0x0157 (LINE:117899600), block:B:55:0x0150 */
    public static boolean LIZ(String str, String str2, String str3, List list, String str4, JSONObject jSONObject, C1284750jQc c1284750jQc) {
        C1284750jQc c1284750jQc2;
        C1284750jQc c1284750jQc3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        HttpResponse httpResponseFinish;
        try {
            IHttpService iHttpService = (IHttpService) C1283360jON.LIZ(IHttpService.class);
            HashMap map = new HashMap();
            map.put(Scene.SCENE_SERVICE, str4);
            IMultipartUploader iMultipartUploaderBuildMultipartUpload = iHttpService.buildMultipartUpload(LIZ, "UTF-8", false, map);
            iMultipartUploaderBuildMultipartUpload.addFormField("aid", str);
            iMultipartUploaderBuildMultipartUpload.addFormField("verify_info", C467910IGk.LIZ());
            iMultipartUploaderBuildMultipartUpload.addFormField("device_id", str2);
            iMultipartUploaderBuildMultipartUpload.addFormField("os", "Android");
            iMultipartUploaderBuildMultipartUpload.addFormField("process_name", str3);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                File file = new File((String) it.next());
                if (file.exists()) {
                    HashMap map2 = new HashMap();
                    map2.put("logtype", "alog");
                    map2.put(Scene.SCENE_SERVICE, str4);
                    map2.put("env", "params.txt");
                    iMultipartUploaderBuildMultipartUpload.addFilePart(file.getName(), file, (String) null, map2);
                }
            }
            HashMap map3 = new HashMap();
            map3.put("filetype", "common_params");
            map3.put("logtype", "env");
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("defaultData", "none commonParams");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.alo.ne.AlogUploadService", "uploadAlogFiles", "org/json/JSONException", ProfileManager.VERSION);
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            iMultipartUploaderBuildMultipartUpload.addFilePart("params.txt", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "text/plain", map3);
            httpResponseFinish = iMultipartUploaderBuildMultipartUpload.finish();
            try {
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.apm.alo.ne.AlogUploadService", "uploadAlogFiles", "org/json/JSONException", ProfileManager.VERSION);
                if (c1284750jQc != null) {
                    c1284750jQc.LIZ(false, 7, e2, null);
                    return false;
                }
            }
        } catch (IOException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.apm.alo.ne.AlogUploadService", "uploadAlogFiles", "java/io/IOException", ProfileManager.VERSION);
            if (c1284750jQc3 != null) {
                c1284750jQc3.LIZ(false, 8, e3, null);
                return false;
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.apm.alo.ne.AlogUploadService", "uploadAlogFiles", "java/lang/Exception", ProfileManager.VERSION);
            if (c1284750jQc2 != null) {
                c1284750jQc2.LIZ(false, 10, e4, null);
            }
        }
        if (httpResponseFinish.getResponseBytes() == null) {
            if (c1284750jQc != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ALOG_UPLOAD_RESPONSE", "null");
                jSONObject3.put("ALOG_UPLOAD_STATUS", httpResponseFinish.getStatusCode());
                c1284750jQc.LIZ(false, 11, null, jSONObject3);
            }
            return false;
        }
        JSONObject jSONObject4 = new JSONObject(new String(httpResponseFinish.getResponseBytes()));
        int iOptInt = jSONObject4.optInt("errno", -1);
        if (iOptInt == 200) {
            String strOptString = jSONObject4.optString("message");
            if (!"long escape".equals(strOptString) && !"drop data".equals(strOptString)) {
                if (c1284750jQc != null) {
                    c1284750jQc.LIZ(true, -1, null, jSONObject4);
                }
                return true;
            }
            c1284750jQc.LIZ(false, 13, null, jSONObject4);
            return false;
        }
        if (c1284750jQc != null) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("info", iOptInt);
            c1284750jQc.LIZ(false, 6, null, jSONObject5);
            return false;
        }
        return false;
    }
}

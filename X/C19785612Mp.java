package X;

import Y.AObjectS103S1100000_39;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.effectplatform.EPRequestInterceptor;
import com.ss.android.ugc.aweme.effectplatform.EffectNetworkAPI;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.android.ugc.effectmanager.knadapt.InputStreamByteRead;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.12Mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19785612Mp implements IEffectNetWorker {
    public HashMap<String, String> LIZ;
    public HashMap<String, List<String>> LIZIZ;
    public List<Interceptor> LIZJ;

    public final String LIZIZ(SsResponse<TypedInput> ssResponse) {
        if (Lists.notEmpty(ssResponse.headers())) {
            for (Header header : ssResponse.headers()) {
                if ("x-tt-logid".equalsIgnoreCase(header.getName())) {
                    return header.getValue();
                }
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
    public InputStream execute(EffectRequest effectRequest) {
        SsResponse<TypedInput> ssResponseExecute;
        String strLIZ;
        InputStream inputStreamIn;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InputStream inputStreamIn2 = null;
        try {
            Pair<String, String> url = UrlUtils.parseUrl(effectRequest.getUrl(), linkedHashMap);
            String str = (String) url.first;
            String str2 = (String) url.second;
            linkedHashMap.remove("lx");
            linkedHashMap.remove("ly");
            linkedHashMap.remove("lx_last");
            linkedHashMap.remove("ly_last");
            boolean zIsUseCommonParams = effectRequest.isUseCommonParams();
            C0GH8 c0gh8 = new C0GH8();
            c0gh8.LIZ = zIsUseCommonParams;
            LinkedList linkedList = new LinkedList();
            List<Interceptor> list = this.LIZJ;
            if (list != null) {
                linkedList.addAll(list);
            }
            linkedList.add(new EPRequestInterceptor());
            c0gh8.LIZIZ = linkedList;
            C0GH8 c0gh82 = new C0GH8();
            c0gh82.LIZ = zIsUseCommonParams;
            c0gh82.LIZIZ = this.LIZJ;
            EffectNetworkAPI effectNetworkAPI = (EffectNetworkAPI) C19870712i6.LIZ(new AObjectS103S1100000_39(str, c0gh8, 0), new AObjectS103S1100000_39(str, c0gh82, 1));
            if (zIsUseCommonParams) {
                linkedHashMap.put("game_version", "1.0");
                LIZ(linkedHashMap, str2);
            }
            if ("POST".equals(effectRequest.getHttpMethod())) {
                ssResponseExecute = effectNetworkAPI.doPost(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, effectRequest.getParams(), null).execute();
            } else {
                ssResponseExecute = effectNetworkAPI.doGet(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap).execute();
            }
            List<Header> listHeaders = ssResponseExecute.headers();
            if (listHeaders != null) {
                HashMap map = new HashMap();
                for (Header header : listHeaders) {
                    if (header != null && !TextUtils.isEmpty(header.getName()) && !TextUtils.isEmpty(header.getValue())) {
                        if ("x-tt-logid".equals(header.getName())) {
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("x-tt-logid");
                            sb.append(header.getValue());
                            C1G59.LIZJ(c418520GMl, StringBuilderCache.release(sb));
                        }
                        map.put(header.getName(), header.getValue());
                    }
                }
                effectRequest.setResponseHeaders(map);
            }
            if (ssResponseExecute.isSuccessful()) {
                inputStreamIn2 = ssResponseExecute.body().in();
                effectRequest.setContentLength(ssResponseExecute.body().length());
            } else {
                if (ssResponseExecute.errorBody() != null && (inputStreamIn = ssResponseExecute.errorBody().in()) != null) {
                    strLIZ = C2315881FeB.LIZ(new InputStreamByteRead(inputStreamIn));
                } else {
                    strLIZ = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("statusCode:");
                sb2.append(ssResponseExecute.code());
                sb2.append("errorMsg:");
                sb2.append(strLIZ);
                effectRequest.setErrorMsg(StringBuilderCache.release(sb2));
            }
            effectRequest.setLogId(LIZIZ(ssResponseExecute));
            return inputStreamIn2;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eff1.ttn10", "exe", "java/io/IOException", ProfileManager.VERSION);
            effectRequest.setErrorMsg(e.getMessage());
            return inputStreamIn2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.eff1.ttn10", "exe", "java/lang/Exception", ProfileManager.VERSION);
            effectRequest.setErrorMsg(e2.getMessage());
            return inputStreamIn2;
        }
    }

    public final void LIZ(HashMap<String, String> map, String str) {
        HashMap<String, String> map2;
        if (map.size() == 0 || (map2 = this.LIZ) == null || map2.size() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = map.get("panel");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        HashMap<String, List<String>> map3 = this.LIZIZ;
        if (map3 != null && map3.size() != 0) {
            if (!this.LIZIZ.containsKey(str2)) {
                return;
            }
            List<String> list = this.LIZIZ.get(str2);
            if (C676810QZw.LIZ(list)) {
                map.putAll(this.LIZ);
                return;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    map.putAll(this.LIZ);
                }
            }
            return;
        }
        map.putAll(this.LIZ);
    }
}

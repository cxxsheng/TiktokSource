package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenUnionDepend;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.network.CommonApi;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0HwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461390HwM {
    public static Header LIZIZ() {
        try {
            Pair<String, String> requestTagHeader = TokenUnionConfigManager.getInstance().getRequestTagHeader(true);
            if (requestTagHeader != null) {
                return new Header((String) requestTagHeader.first, (String) requestTagHeader.second);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.n.net20", "getTagHeader", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("NetworkUtil", th.getLocalizedMessage());
            return null;
        }
    }

    public static int LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null || !uri.getQueryParameterNames().contains("need_token_params")) {
                return -1;
            }
            String queryParameter = uri.getQueryParameter("need_token_params");
            if (queryParameter.equals("0")) {
                return 0;
            }
            if (!queryParameter.equals(ProfileManager.VERSION)) {
                return -1;
            }
            return 1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.n.net20", "getTokenFlagByUrl", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("NetworkUtil", th.getLocalizedMessage());
        }
        return -1;
    }

    public static String LIZ(String str) throws Exception {
        HashMap map = new HashMap();
        String strLIZ = C602302Gk.LIZ(str);
        TokenUnionConfigManager tokenUnionConfigManager = TokenUnionConfigManager.getInstance();
        if (tokenUnionConfigManager.LIZ != null && !TextUtils.isEmpty(strLIZ)) {
            strLIZ = tokenUnionConfigManager.LIZ.addCommonParams(strLIZ, true);
        }
        ArrayList arrayList = new ArrayList();
        Header headerLIZIZ = LIZIZ();
        if (headerLIZIZ != null) {
            arrayList.add(headerLIZIZ);
        }
        Call<String> dataForPost = ((CommonApi) RetrofitUtils.getSsRetrofit("https://polaris.zijieapi.com").create(CommonApi.class)).getDataForPost(strLIZ, map, arrayList);
        SsResponse<String> ssResponse = null;
        if (dataForPost != null && !TextUtils.isEmpty(strLIZ)) {
            try {
                SsResponse<String> ssResponseExecute = dataForPost.execute();
                C461510HwY.LIZIZ("NetworkUtil", "execute, response: " + ssResponseExecute.body());
                LJ(strLIZ, ssResponseExecute, null);
                ssResponse = ssResponseExecute;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.n.net20", "exe", "java/lang/Exception", ProfileManager.VERSION);
                LJ(strLIZ, null, e);
                C461510HwY.LIZ("NetworkUtil", "execute meet exception: " + e);
                throw e;
            }
        }
        return ssResponse.body();
    }

    public static boolean LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        TokenUnionConfigManager tokenUnionConfigManager = TokenUnionConfigManager.getInstance();
        tokenUnionConfigManager.getClass();
        HashSet hashSet = new HashSet();
        if (tokenUnionConfigManager.LIZJ) {
            Set<String> hashSet2 = new HashSet<>();
            ITokenUnionDepend iTokenUnionDepend = tokenUnionConfigManager.LIZ;
            if (iTokenUnionDepend == null || (hashSet2 = iTokenUnionDepend.addBlockPathPrefix()) != null) {
                hashSet.addAll(hashSet2);
            }
            if (tokenUnionConfigManager.LJIIIIZZ != null) {
                hashSet.addAll(tokenUnionConfigManager.LJIIIIZZ);
            }
        }
        if (hashSet.size() > 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!TextUtils.isEmpty(str2) && str.startsWith(str2)) {
                    C461510HwY.LIZIZ("NetworkUtil", "isMatchPath() 命中黑名单，返回false");
                    return false;
                }
            }
        }
        TokenUnionConfigManager tokenUnionConfigManager2 = TokenUnionConfigManager.getInstance();
        tokenUnionConfigManager2.getClass();
        HashSet hashSet3 = new HashSet();
        if (tokenUnionConfigManager2.LIZJ) {
            Set<String> hashSet4 = new HashSet<>();
            ITokenUnionDepend iTokenUnionDepend2 = tokenUnionConfigManager2.LIZ;
            if (iTokenUnionDepend2 == null || (hashSet4 = iTokenUnionDepend2.addInterceptPathPrefix()) != null) {
                hashSet3.addAll(hashSet4);
            }
            if (tokenUnionConfigManager2.LJI != null) {
                hashSet3.addAll(tokenUnionConfigManager2.LJI);
            }
        }
        if (hashSet3.size() <= 0) {
            return false;
        }
        Iterator it2 = hashSet3.iterator();
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            if (!TextUtils.isEmpty(str3) && str.startsWith(str3)) {
                return true;
            }
        }
        return false;
    }

    public static void LJ(String str, SsResponse<String> ssResponse, Exception exc) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            Uri uri = Uri.parse(str);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath());
            jSONObject.put("host", uri.getHost());
            int i = 0;
            if (ssResponse != null) {
                jSONObject.put("success", 1);
                jSONObject.put("status_code", ssResponse.raw().getStatus());
                JSONObject jSONObject2 = new JSONObject(ssResponse.body());
                int iOptInt = jSONObject2.optInt("err_no", -1);
                if (iOptInt == 0) {
                    i = 1;
                }
                jSONObject.put("server_success", i);
                jSONObject.put("server_err_num", iOptInt);
                jSONObject.put("server_error_msg", jSONObject2.optString("err_tips"));
            } else {
                jSONObject.put("success", 0);
                jSONObject.put("error_code", -1);
                jSONObject.put("error_msg", exc.getMessage());
            }
            TokenUnionConfigManager.getInstance().onAppLogEvent("luckydog_device_union_request", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.n.net20", "onNetworkRequestEvent", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZ("NetworkUtil", th.getMessage());
        }
    }
}

package Y;

import X.C1429530nC8;
import X.C1429540nC9;
import X.C1440620nU1;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.ApiHookImpl;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.impl.interceptor.RequestInterceptorConstants;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.Function;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AFunctionS36S1300000_30 implements Function {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object apply$1(AFunctionS36S1300000_30 aFunctionS36S1300000_30, Object obj) throws IOException {
        String str = aFunctionS36S1300000_30.s0;
        JSONObject jSONObject = (JSONObject) aFunctionS36S1300000_30.l1;
        JSONObject jSONObject2 = (JSONObject) aFunctionS36S1300000_30.l2;
        JSONObject jSONObject3 = (JSONObject) aFunctionS36S1300000_30.l3;
        if (TextUtils.equals((String) obj, "post")) {
            String strLJIIIIZZ = C1429540nC9.LJIIIIZZ(str, jSONObject2);
            ArrayList arrayList = new ArrayList();
            if (jSONObject3 != null) {
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(new C1440620nU1(next, jSONObject3.optString(next, "")));
                }
            }
            List<C1440620nU1> listLIZLLL = RequestInterceptorConstants.LIZLLL(arrayList);
            String strLIZ = ApiHookImpl.LIZ(strLJIIIIZZ);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator it = ((ArrayList) listLIZLLL).iterator();
            while (it.hasNext()) {
                C1440620nU1 c1440620nU1 = (C1440620nU1) it.next();
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                try {
                    String strEncode = URLEncoder.encode(c1440620nU1.a, "UTF-8");
                    String strEncode2 = URLEncoder.encode(c1440620nU1.b, "UTF-8");
                    byteArrayOutputStream.write(strEncode.getBytes(Charset.forName("UTF-8")));
                    byteArrayOutputStream.write(61);
                    byteArrayOutputStream.write(strEncode2.getBytes(Charset.forName("UTF-8")));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.fet31", "hpo", "java/io/IOException", ProfileManager.VERSION);
                    throw new RuntimeException(e);
                }
            }
            return Base64.encodeToString(((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).post(strLIZ, C1429540nC9.LJIIIZ(jSONObject), "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).LIZ().LJ, 2);
        }
        return Base64.encodeToString(((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).get(C1429540nC9.LJIIIIZZ(str, jSONObject2), C1429540nC9.LJIIIZ(jSONObject)).LIZ().LJ, 2);
    }

    public static final Object apply$0(AFunctionS36S1300000_30 aFunctionS36S1300000_30, Object obj) throws IOException {
        boolean zEquals;
        byte[] byteArray;
        String str;
        String str2 = aFunctionS36S1300000_30.s0;
        JSONObject jSONObject = (JSONObject) aFunctionS36S1300000_30.l1;
        JSONObject jSONObject2 = (JSONObject) aFunctionS36S1300000_30.l2;
        JSONObject jSONObject3 = (JSONObject) aFunctionS36S1300000_30.l3;
        String str3 = (String) obj;
        if (str2.contains("aweme/v1/user/") && !TextUtils.isEmpty(jSONObject.optString("sec_user_id"))) {
            jSONObject.remove("anchor_id");
        }
        if (TextUtils.equals(str3, "post")) {
            String strLJIIIIZZ = C1429530nC8.LJIIIIZZ(str2, jSONObject);
            if (jSONObject2 == null) {
                zEquals = false;
            } else {
                zEquals = TextUtils.equals(jSONObject2.optString("Content-Type"), "application/json");
            }
            if (zEquals) {
                byteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(RequestInterceptorConstants.LIZJ(jSONObject3)).getBytes();
                str = "application/json; charset=UTF-8";
            } else {
                ArrayList arrayList = new ArrayList();
                if (jSONObject3 != null) {
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        arrayList.add(new C1440620nU1(next, jSONObject3.optString(next, "")));
                    }
                }
                List<C1440620nU1> listLIZLLL = RequestInterceptorConstants.LIZLLL(arrayList);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterator it = ((ArrayList) listLIZLLL).iterator();
                while (it.hasNext()) {
                    C1440620nU1 c1440620nU1 = (C1440620nU1) it.next();
                    if (byteArrayOutputStream.size() > 0) {
                        byteArrayOutputStream.write(38);
                    }
                    try {
                        String strEncode = URLEncoder.encode(c1440620nU1.a, "UTF-8");
                        String strEncode2 = URLEncoder.encode(c1440620nU1.b, "UTF-8");
                        byteArrayOutputStream.write(strEncode.getBytes(Charset.forName("UTF-8")));
                        byteArrayOutputStream.write(61);
                        byteArrayOutputStream.write(strEncode2.getBytes(Charset.forName("UTF-8")));
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.fet25", "hpo", "java/io/IOException", ProfileManager.VERSION);
                        throw new RuntimeException(e);
                    }
                }
                byteArray = byteArrayOutputStream.toByteArray();
                str = "application/x-www-form-urlencoded; charset=UTF-8";
            }
            return new JSONObject(new String(((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).post(ApiHookImpl.LIZ(strLJIIIIZZ), C1429530nC8.LJIIIZ(jSONObject2), str, byteArray).LIZ().LJ));
        }
        return new JSONObject(new String(((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).get(C1429530nC8.LJIIIIZZ(str2, jSONObject), C1429530nC8.LJIIIZ(jSONObject2)).LIZ().LJ));
    }

    public AFunctionS36S1300000_30(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
        this.l2 = jSONObject2;
        this.l3 = jSONObject3;
    }
}

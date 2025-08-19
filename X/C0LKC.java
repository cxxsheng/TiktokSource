package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0LKC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKC {
    public final String LIZ;
    public final String LIZIZ;

    public static Map LIZIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                linkedHashMap.put(next, jSONObject.optString(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.ope52.ope53", "tma", "java/lang/Exception", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    public C0LKC(String method, String dataJson) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(dataJson, "dataJson");
        this.LIZ = method;
        this.LIZIZ = dataJson;
    }

    public final void LIZ(FragmentActivity activity, final OpenPlatformMethodListener openPlatformMethodListener) {
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(this.LIZ, "authImMessage")) {
            C0LKA c0lka = new C0LKA();
            c0lka.LIZLLL = 1001;
            try {
                JSONObject jSONObject = new JSONObject(this.LIZIZ);
                String strOptString = jSONObject.optString("clientKey");
                String strOptString2 = jSONObject.optString("openId");
                String strOptString3 = jSONObject.optString("imExtra");
                String strOptString4 = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                String strOptString5 = jSONObject.optString("query");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mob");
                c0lka.LIZ = strOptString;
                Intrinsics.checkNotNull(strOptString2);
                Intrinsics.checkNotNull(strOptString3);
                Intrinsics.checkNotNull(strOptString4);
                Intrinsics.checkNotNull(strOptString5);
                c0lka.LIZJ = new C0LK5(strOptString2, strOptString3, strOptString4, strOptString5);
                c0lka.LJ = "micro_app";
                if (jSONObjectOptJSONObject == null) {
                    mapLIZIZ = null;
                } else {
                    mapLIZIZ = LIZIZ(jSONObjectOptJSONObject);
                }
                c0lka.LJFF = mapLIZIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.ope52.ope53", "han", "java/lang/Exception", ProfileManager.VERSION);
            }
            OpenPlatformServiceImpl.LJJIII().LJI(activity, c0lka, new C0LIX() { // from class: X.0LKD
                @Override // X.C0LIX
                public final void onResult(boolean z, int i, String str, JSONObject jSONObject2) {
                    OpenPlatformMethodListener openPlatformMethodListener2 = openPlatformMethodListener;
                    if (openPlatformMethodListener2 != null) {
                        openPlatformMethodListener2.onResult(z, i, str, jSONObject2);
                    }
                }
            });
        }
    }
}

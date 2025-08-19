package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C815770Vsa implements IJavaMethod {
    public WeakReference<Context> mContextRef;

    public C815770Vsa(WeakReference<Context> weakReference) {
        this.mContextRef = weakReference;
    }

    public static Activity contextToActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return contextToActivity(((ContextWrapper) context).getBaseContext());
    }

    public boolean checkActivityIsActive(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            return ((AbsActivity) activity).isActive();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.met.ope15", "chacisact2", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.Context] */
    public void open(JSONObject jSONObject) {
        Activity activityContextToActivity;
        try {
            WeakReference<Context> weakReference = this.mContextRef;
            Activity activity = null;
            if (weakReference != null) {
                activity = weakReference.get();
            }
            if (((!(activity instanceof Activity) || (activityContextToActivity = activity) == null) && (activityContextToActivity = contextToActivity(activity)) == null) || !checkActivityIsActive(activityContextToActivity)) {
                return;
            }
            String strOptString = jSONObject.optString("type");
            if (StringUtils.isEmpty(strOptString) || strOptString.indexOf(58) >= 0) {
                return;
            }
            new StringBuilder();
            C1440650nU4 c1440650nU4 = new C1440650nU4(O.C(C811950VmQ.LIZ().getSSLocalScheme(), "://", strOptString));
            generateUrl(jSONObject.optJSONObject("args"), c1440650nU4);
            C811950VmQ.LIZ().startAdsAppActivity(activityContextToActivity, c1440650nU4.LJ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.met.ope15", "op", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        open(jsMsg.params);
        jSONObject.put("code", 1);
    }

    private void generateUrl(JSONObject jSONObject, C1440650nU4 c1440650nU4) throws JSONException {
        if (jSONObject != null && jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof Integer) {
                    c1440650nU4.LIZIZ(next, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    c1440650nU4.LIZJ(next, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    c1440650nU4.LIZ(next, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    c1440650nU4.LIZLLL(next, (String) obj);
                } else if (obj instanceof Boolean) {
                    c1440650nU4.LIZLLL(next, obj.toString());
                } else if (obj instanceof JSONObject) {
                    generateUrl((JSONObject) obj, c1440650nU4);
                }
            }
        }
    }
}

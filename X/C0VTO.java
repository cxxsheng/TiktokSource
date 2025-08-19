package X;

import android.content.Context;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VTO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VTO implements IJavaMethod {
    public final WeakReference<Context> a;

    public C0VTO(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        String strOptString;
        int i;
        JSONObject jSONObject2 = jsMsg.params;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString(MiPushMessage.KEY_CONTENT);
        } else {
            strOptString = null;
        }
        Context contextLIZJ = C537890KwS.LIZJ(this.a);
        if (contextLIZJ != null && !StringUtils.isEmpty(strOptString)) {
            ClipboardCompat.setText(contextLIZJ, "", strOptString);
            i = 1;
        } else {
            i = 0;
        }
        jSONObject.put("code", i);
    }
}

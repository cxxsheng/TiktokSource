package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.ies.web.jsbridge.JsMsg;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0abj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945680abj extends C942730aWy {
    public final DialogFragment d;

    public C945680abj(WeakReference<Context> weakReference, DialogFragment dialogFragment) {
        super(weakReference);
        this.d = dialogFragment;
    }

    @Override // X.AbstractC1481590oY6, com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException, NumberFormatException {
        super.call(jsMsg, jSONObject);
        if (TextUtils.equals(jsMsg.params.optString("type"), "gift_panel")) {
            this.d.dismissAllowingStateLoss();
        }
    }
}

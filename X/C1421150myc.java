package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.browser.container.HybridContainerManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import org.json.JSONObject;

/* renamed from: X.0myc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421150myc extends BaseStatelessMethod<JSONObject, Object> {
    public final DialogFragment a;
    public final Activity b;

    public C1421150myc(Activity activity) {
        this.b = activity;
    }

    public C1421150myc(HybridDialog hybridDialog) {
        this.a = hybridDialog;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext callContext) throws JsBridgeException {
        String strOptString = jSONObject.optString("containerID");
        if (!TextUtils.isEmpty(strOptString)) {
            if (!HybridContainerManager.LIZ(strOptString)) {
                terminate("containerID is invalid");
                return null;
            }
            return null;
        }
        DialogFragment dialogFragment = this.a;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
            return null;
        }
        Activity activity = this.b;
        if (activity != null) {
            activity.finish();
            return null;
        }
        terminate();
        return null;
    }
}

package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.browser.container.HybridContainerManager;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0myb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1421140myb extends BaseStatelessMethod<JSONObject, Object> {
    public final DialogFragment a;
    public final Activity b;

    public C1421140myb(Activity activity, DialogFragment dialogFragment) {
        this.a = dialogFragment;
        this.b = activity;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(JSONObject jSONObject, CallContext context) throws JsBridgeException {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = params.optString("containerID");
        String strOptString2 = params.optString("schema");
        if (!TextUtils.isEmpty(strOptString)) {
            Lazy lazy = HybridContainerManager.LIZ;
            Intrinsics.checkNotNull(strOptString);
            if (!HybridContainerManager.LIZ(strOptString)) {
                terminate("containerID is invalid");
            }
        } else {
            DialogFragment dialogFragment = this.a;
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            } else {
                Activity activity = this.b;
                if (activity != null) {
                    activity.finish();
                } else {
                    terminate();
                }
            }
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            terminate("schema is null");
            if (strOptString2 == null) {
                return null;
            }
        }
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(context.getContext(), Uri.parse(strOptString2));
            return null;
        }
        return null;
    }
}

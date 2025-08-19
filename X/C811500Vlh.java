package X;

import Y.ACListenerS535S0100000_6;
import Y.ACListenerS546S0100000_19;
import android.app.Activity;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import org.json.JSONObject;

/* renamed from: X.0Vlh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811500Vlh implements IJavaMethod {
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        if (SharePrefCache.inst().getIsFirstReportVideo().getCache().booleanValue()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (SharePrefCache.inst().getIsFirstReportVideo().getCache().booleanValue()) {
                if (currentActivity != null && !currentActivity.isFinishing()) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(currentActivity);
                    builder.setIcon(R.drawable.__res_0x7f0840bd);
                    builder.setTitle(R.string.__res_0x7f116457);
                    builder.setMessage(R.string.__res_0x7f114f25);
                    builder.setPositiveButton(R.string.__res_0x7f115030, new ACListenerS535S0100000_6(currentActivity, 88));
                    builder.setNegativeButton(R.string.__res_0x7f11636f, new ACListenerS546S0100000_19(currentActivity, 44));
                    builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
                }
                SharePrefCache.inst().getIsFirstReportVideo().LIZLLL(Boolean.FALSE, false);
            }
        }
    }
}

package X;

import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import android.app.ProgressDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.ProgressDialogUtil;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.07LG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LG extends BaseStatefulMethod<JSONObject, Object> {
    public ProgressDialog a;
    public Disposable b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        ProgressDialog progressDialog = this.a;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext callContext) {
        JSONObject jSONObject2 = jSONObject;
        String string = JSONObjectProtectorUtils.getString(jSONObject2, "type");
        JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "args");
        string.getClass();
        if (!string.equals("show")) {
            if (string.equals("dismiss")) {
                Disposable disposable = this.b;
                if (disposable != null) {
                    disposable.dispose();
                }
                ProgressDialog progressDialog = this.a;
                if (progressDialog != null) {
                    progressDialog.dismiss();
                }
                this.b = null;
                this.a = null;
            }
        } else {
            ProgressDialog progressDialog2 = this.a;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
            }
            ProgressDialog progressDialogLIZIZ = ProgressDialogUtil.LIZIZ(callContext.getContext(), JSONObjectProtectorUtils.getString(jSONObject3, "message"));
            this.a = progressDialogLIZIZ;
            progressDialogLIZIZ.setCancelable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
            this.b = Single.timer(8L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 27), new AConsumerS174S0000000_3(4));
        }
        finishWithSuccess();
    }
}

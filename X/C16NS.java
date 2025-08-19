package X;

import Y.ACListenerS562S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16NS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16NS extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16NS(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "downloadCardAD";
    }

    public final void LIZJ(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) throws JSONException {
        jSONObject.put("code", 0);
        interfaceC537170KvI.onFailed(0, "Download card fail");
        LIZLLL("downloadCardAD", jSONObject);
    }

    public final void LIZLLL(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "downloadCardAD");
        jSONObject2.put("args", jSONObject);
        sendEvent("H5_nativeEvent", jSONObject2);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(final JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
        final Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null) {
            int iCheckSelfPermission = ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE");
            if (Build.VERSION.SDK_INT < 29 && iCheckSelfPermission != 0) {
                UGPermissionsCert.LIZ.getClass();
                UGFileUtilsKt.doWithStoragePermission(activity, UGPermissionsCert.LJFF, new OnPermissionResult() { // from class: X.16NR
                    @Override // com.bytedance.android.ug.OnPermissionResult
                    public final void onSuccess() throws JSONException {
                        this.LIZ.LIZIZ(activity, params, iReturn);
                    }

                    @Override // com.bytedance.android.ug.OnPermissionResult
                    public final void onFailed() throws JSONException {
                        params.put("code", -1);
                        iReturn.onFailed(-1, "Don't have permission");
                        this.LIZ.LIZLLL("downloadCardAD", params);
                        Activity activity2 = activity;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(activity2, R.string.__res_0x7f110662, R.string.__res_0x7f110cca, null, R.string.__res_0x7f111e64, new ACListenerS562S0100000_42(activity2, 5)));
                    }
                });
                return;
            } else {
                LIZIZ(activity, params, iReturn);
                return;
            }
        }
        LIZJ(iReturn, params);
    }

    public final void LIZIZ(Activity activity, final JSONObject jSONObject, final InterfaceC537170KvI interfaceC537170KvI) throws JSONException {
        String strOptString = jSONObject.optString("inviteCode", "");
        if (TextUtils.isEmpty(strOptString)) {
            LIZJ(interfaceC537170KvI, jSONObject);
        } else {
            new C0L6U(activity, strOptString).LIZ(new C0L6T() { // from class: X.16NT
                @Override // X.C0L6T
                public final void LIZIZ() throws JSONException {
                    this.LIZJ(interfaceC537170KvI, jSONObject);
                }

                @Override // X.C0L6T
                public final void LIZ(String filePath) throws JSONException {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    if (!TextUtils.isEmpty(filePath)) {
                        jSONObject.put("code", 1);
                        jSONObject.put("url", filePath);
                        interfaceC537170KvI.onSuccess(null);
                        this.LIZLLL("downloadCardAD", jSONObject);
                        return;
                    }
                    this.LIZJ(interfaceC537170KvI, jSONObject);
                }
            });
        }
    }
}

package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VTG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VTG extends AbstractC1506330pC0 implements ActivityResultListener {
    public final String a;
    public InterfaceC537170KvI b;
    public boolean c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VTG(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "thirdPartyAuth";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Activity activity;
        IActivityResult iActivityResult;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("platform");
        this.c = params.optBoolean("need_raw_data");
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != 0 && (activity instanceof IActivityResult) && (iActivityResult = (IActivityResult) activity) != null) {
            this.b = iReturn;
            if (this.c) {
                Intrinsics.checkNotNull(strOptString);
                if (!Intrinsics.areEqual("weixin", strOptString) ? !(!Intrinsics.areEqual("qzone_sns", strOptString) ? !Intrinsics.areEqual("sina_weibo", strOptString) || ThirdApkUtils.isAppInstall(activity, "com.sina.weibo") : ThirdApkUtils.isAppInstall(activity, "com.tencent.mobileqq")) : !ThirdApkUtils.isAppInstall(activity, "com.tencent.mm")) {
                    InterfaceC537170KvI interfaceC537170KvI = this.b;
                    if (interfaceC537170KvI != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("third app ");
                        sb.append(strOptString);
                        sb.append(" not installed");
                        String strRelease = StringBuilderCache.release(sb);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("platform", strOptString);
                        jSONObject.put("error_code", "-999");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("code", 0);
                        jSONObject2.put("response", jSONObject);
                        interfaceC537170KvI.onFailed(0, strRelease, jSONObject2);
                        return;
                    }
                    return;
                }
            }
            iActivityResult.setActivityResultListener(this);
            Intent intentLJI = ((C0VMG) AccountProxyService.bindService()).LJI(activity);
            Intrinsics.checkNotNullExpressionValue(intentLJI, "getAuthorizeActivityStartIntent(...)");
            intentLJI.putExtra("platform", strOptString);
            intentLJI.putExtra("is_login", false);
            intentLJI.putExtra("IS_AUTHORIZE_ONLY", true);
            if (this.c) {
                intentLJI.putExtra("show_toast_or_dialog", false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentLJI, 1001);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0180 A[RETURN] */
    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onActivityResult(int r22, int r23, android.content.Intent r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VTG.onActivityResult(int, int, android.content.Intent):boolean");
    }
}

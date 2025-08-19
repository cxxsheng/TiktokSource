package X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AdInfo;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AppInfo;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadDataFromJSB$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552190qNy extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "uploadThirdAppInfo";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1552190qNy(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Bundle params2;
        long j;
        long j2;
        long j3;
        InterfaceC1548620qID interfaceC1548620qID;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        iReturn.onSuccess(1);
        C1552200qNz.LIZ("jsb_call", null, false, false, false);
        Context context = getContext();
        if (context == null) {
            return;
        }
        ContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory != null && (interfaceC1548620qID = (InterfaceC1548620qID) contextProviderFactory.provideInstance(InterfaceC1548620qID.class)) != null) {
            params2 = interfaceC1548620qID.getParams();
        } else {
            params2 = null;
        }
        UploadThirdAppInfoManager uploadThirdAppInfoManager = UploadThirdAppInfoManager.LIZ;
        AppInfo appInfo = new AppInfo(params.optString("app_base_info"), params.optString("app_custom_info"));
        if (params2 != null) {
            j = params2.getLong("ad_id");
            j2 = params2.getLong("adv_id");
            j3 = params2.getLong("devide_id");
        } else {
            j = 0;
            j2 = 0;
            j3 = 0;
        }
        AdInfo adInfo = new AdInfo(j, j2, j3);
        uploadThirdAppInfoManager.getClass();
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(completableJobJob$default)), null, null, new UploadThirdAppInfoManager$uploadDataFromJSB$1(adInfo, completableJobJob$default, new C468370IIe(context), context, appInfo, null), 3, null);
    }
}

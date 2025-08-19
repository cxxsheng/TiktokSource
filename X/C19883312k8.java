package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.applog.IAppLogDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12k8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19883312k8 implements IAppLogDepend {
    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public void onResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MobClickCombiner.onResume(activity);
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public void onPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            applicationContext = iAppContextDepend.getApplicationContext();
        }
        MobClickCombiner.onPause(applicationContext);
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final String addNetCommonParams(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strAddCommonParams = NetUtil.addCommonParams(url, z);
        Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "{\n            NetUtil.ad…ams(url, isApi)\n        }");
        return strAddCommonParams;
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final void putNetCommonParams(Map<String, String> params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        NetUtil.putCommonParams(params, z);
    }

    @Override // com.bytedance.android.ad.sdk.api.applog.IAppLogDepend
    public final void onEventV3(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(event, jSONObject, "com.bytedance.android.ad.sdk.impl.applog.AppLogDepend", "com.bytedance.android.ad.sdk.impl.applog.AppLogDepend", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }
}

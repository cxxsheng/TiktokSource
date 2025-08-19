package X;

import com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478450Iim {
    public static boolean LIZ(BdpAppContext appContext) {
        BaseBundleModel baseBundle;
        IBaseBundleVersionInfo versionInfo;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        JSONObject value = UserInfoRequester.LIZIZ.getValue();
        if (value == null || !value.optBoolean("value") || (baseBundle = ((JsRuntimeService) appContext.getService(JsRuntimeService.class)).getBaseBundle()) == null || (versionInfo = baseBundle.getBaseBundleModel().getVersionInfo()) == null) {
            return false;
        }
        long updateVersionInt = versionInfo.getUpdateVersionInt();
        long jOptLong = value.optLong("jssdk_version");
        if (jOptLong <= 0 || updateVersionInt < 0 || updateVersionInt < jOptLong) {
            return false;
        }
        return true;
    }
}

package X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.hybrid_impl.jsb.IsGameCPAppInstalledResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PH1, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PH1 extends AbstractC667230Pza<C0PH2, IsGameCPAppInstalledResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String str;
        C0PH2 params = (C0PH2) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        if (strLIZ == null) {
            str = "";
        } else {
            str = strLIZ;
        }
        C645650PEa.LIZ("isGameCPAppInstalled", str);
        boolean z = false;
        if (strLIZ != null && strLIZ.length() != 0) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context2.getPackageManager(), strLIZ, 1) != null) {
                    z = true;
                }
            } catch (PackageManager.NameNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.isg", "isins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            }
        }
        IsGameCPAppInstalledResultModel isGameCPAppInstalledResultModel = new IsGameCPAppInstalledResultModel();
        isGameCPAppInstalledResultModel.LIZ(IsGameCPAppInstalledResultModel.Code.Success);
        isGameCPAppInstalledResultModel.LIZIZ(Boolean.valueOf(z));
        finishWithResult(isGameCPAppInstalledResultModel);
    }
}

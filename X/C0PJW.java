package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PJW, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PJW extends AbstractC667600Q0l<C0PJY, C0PJX> {
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0PJX, java.lang.Object] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PJY params = (C0PJY) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("gameCpOpenGame", json);
        String strLIZ = params.LIZ();
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int i = 0;
        if (strLIZ != null && strLIZ.length() > 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context2.getPackageManager(), strLIZ, 1);
                try {
                    Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context2.getPackageManager(), strLIZ);
                    if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null) {
                        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.setFlags(268435456);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                        i = 1;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.gam59", "opga", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } catch (PackageManager.NameNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.hyb.js.gam59", "isins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            }
        }
        ?? r1 = new IResultModel() { // from class: X.0PJX

            @SerializedName("code")
            public Number LIZ;

            @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
            public final String empty() {
                return IResultModel.DefaultImpls.empty(this);
            }

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        r1.LIZ(Integer.valueOf(i));
        finishWithResult(r1);
    }
}

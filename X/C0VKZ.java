package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.experiment.AccountCertIdReportSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VKZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VKZ {
    public static final int LIZJ;
    public static final String LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final String LJI;
    public final FragmentActivity LIZ;
    public int LIZIZ;

    static {
        IaC iaC = IaC.INSTANCE;
        C0VXD.LIZ(iaC).LIZ().LIZ.getClass();
        LIZJ = Integer.parseInt("5206");
        C0VXD.LIZ(iaC).LIZ().LIZ.getClass();
        LIZLLL = "awvzt09h6abwo4ac";
        LJ = 1;
        LJFF = 2;
        LJI = "_bytedance_params_type";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ() {
        /*
            r6 = this;
            com.ss.aweme.paas.CallScope r5 = new com.ss.aweme.paas.CallScope
            r5.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.CallResult r0 = r5.getCallResult()
            java.lang.String r4 = "com.ss.android.ugc.aweme.lite"
            r0.value = r4
            r0 = 1
            r5.setHasMatched(r0)
            boolean r0 = r5.getHasMatched()
            if (r0 != 0) goto L2d
            com.ss.aweme.paas.CallResult r3 = r5.getCallResult()
            int r2 = r6.LIZIZ
            r0 = 1128(0x468, float:1.58E-42)
            java.lang.String r1 = "com.ss.android.ugc.aweme"
            if (r2 == r0) goto L2a
            r0 = 2329(0x919, float:3.264E-42)
            if (r2 == r0) goto L2b
        L2a:
            r4 = r1
        L2b:
            r3.value = r4
        L2d:
            com.ss.aweme.paas.CallResult r0 = r5.getCallResult()
            T r0 = r0.value
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VKZ.LIZIZ():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    public static boolean LIZJ() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.valueOf(C0VEL.LIZ(applicationContext));
        boolean z = true;
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (!C0VEL.LIZIZ(applicationContext) && !C0VEL.LIZ(applicationContext)) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public C0VKZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.lang.Integer] */
    public final boolean LIZ(String enterFrom) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZJ()) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context applicationContext = appContextManager.getApplicationContext();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = 10;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 1;
            }
            int iIntValue = ((Number) callScope.getCallResult().value).intValue();
            String strLIZIZ = LIZIZ();
            if (!TextUtils.isEmpty(strLIZIZ)) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(strLIZIZ, "com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity"));
                ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(applicationContext.getPackageManager(), LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                Context applicationContext2 = appContextManager.getApplicationContext();
                int i = -1;
                if (!TextUtils.isEmpty(strLIZIZ) && LIZJ()) {
                    try {
                        ActivityInfo activityInfo = applicationContext2.getPackageManager().getActivityInfo(new ComponentName(strLIZIZ, "com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity"), 128);
                        Intrinsics.checkNotNullExpressionValue(activityInfo, "getActivityInfo(...)");
                        Bundle bundle = activityInfo.metaData;
                        if (bundle != null) {
                            i = bundle.getInt("BD_PLATFORM_SDK_VERSION", -1);
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.log4.ope1.o.ope48", "gpla1sdkve", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                        AccountLog.LIZLLL("openApi", e);
                    }
                }
                if (activityInfoResolveActivityInfo != null && activityInfoResolveActivityInfo.exported && i >= iIntValue) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_bytedance_params_client_key", LIZLLL);
                    bundle2.putString("_bytedance_params_type_caller_package", this.LIZ.getPackageName());
                    bundle2.putString("_bytedance_params_from_entry", "com.ss.android.ugc.aweme.lite.douyinapi.DouYinEntryActivity");
                    bundle2.putString("_aweme_params_caller_open_sdk_name", "opensdk");
                    bundle2.putString("_aweme_params_caller_open_sdk_version", "5.2.2");
                    bundle2.putString("_bytedance_params_scope", "user_info,skip_auth_confirm");
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = "douyin_open_state_id";
                    }
                    bundle2.putString("_bytedance_params_state", (String) callScope2.getCallResult().value);
                    if (enterFrom.length() > 0) {
                        bundle2.putString("enter_from", enterFrom);
                    }
                    bundle2.putString("_aweme_params_caller_open_sdk_common_name", "opensdk");
                    bundle2.putString("_aweme_params_caller_open_sdk_common_version", "5.2.2");
                    bundle2.putLong("_aweme_open_sdk_params_sdk_launch_time", System.currentTimeMillis());
                    bundle2.putInt("_bytedance_params_type", 1);
                    Intent intent2 = new Intent();
                    intent2.setComponent(new ComponentName(LIZIZ(), "com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity"));
                    intent2.putExtras(bundle2);
                    try {
                        if (AccountCertIdReportSettings.LIZ()) {
                            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("1026218754", null, null);
                        }
                        AppJumpEntry.startActivityForResult(this.LIZ, intent2, 100, TokenCert.Companion.with("bpea-account_login_aweme_authorize"));
                        return true;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.log4.ope1.o.ope48", "aut5nat", "java/lang/Exception", ProfileManager.VERSION);
                        RouteOutCertDataHelper.INSTANCE.removeNotifiedRouteOutCertId("1026218754");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("authorizeNative: fail to startActivityForResult ");
                        sb.append(e2.getMessage());
                        AccountLog.LIZJ("openApi", StringBuilderCache.release(sb));
                        return false;
                    }
                }
            }
        }
        return false;
    }
}

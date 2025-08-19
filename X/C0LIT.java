package X;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LIT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LIT {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "douyin";
        }
        return (String) callScope.getCallResult().value;
    }

    public static void LIZIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent("1013161730", intent);
    }

    public static boolean LIZLLL(Context cxt, C0LHV c0lhv, C0LHW c0lhw) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        if (c0lhv == null) {
            C535900KtF.LJ("OpenResponseUtils", "sendResponse fail: req is null");
            return false;
        }
        String callerPackage = c0lhv.getCallerPackage();
        String str = c0lhv.callerLocalEntry;
        if (!TextUtils.isEmpty(callerPackage) && c0lhw != null && !TextUtils.isEmpty(str)) {
            if (!c0lhw.checkArgs()) {
                C535900KtF.LJ("OpenResponseUtils", "sendResponse fail: resp checkArgs");
                return false;
            }
            if (c0lhw.extras == null) {
                c0lhw.extras = new Bundle();
            }
            c0lhw.extras.putString("aweme_auth_host_app", LIZ());
            c0lhw.callbackExtras = c0lhv.callbackExtras;
            C0LI7 c0li7 = c0lhv.openExtraData;
            c0lhw.openExtraData = c0li7;
            if (c0li7 != null) {
                c0li7.LIZ("douyin_call_sdk");
            }
            Bundle bundle = new Bundle();
            c0lhw.toBundle(bundle);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(callerPackage, str));
            intent.putExtras(bundle);
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            try {
                LIZIZ(intent);
                C535900KtF.LJ("OpenResponseUtils", O.C("sendResponse startActivity: ", str));
                AppJumpEntry.startActivity(cxt, intent, TokenCert.Companion.with("bpea-open_common_response"));
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.ope25", "senres1", "java/lang/Exception", ProfileManager.VERSION);
                C535900KtF.LIZLLL("OpenResponseUtils", e);
                return false;
            }
        }
        C535900KtF.LJ("OpenResponseUtils", "sendResponse fail: openPackageName or openLocal Empty");
        return false;
    }

    public static void LIZJ(Context cxt, AuthorizationRequest authorizationRequest, C0LJN c0ljn, String str, Function0 function0, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        if (c0ljn == null) {
            function12.invoke("sendResponse fail: req is null");
            return;
        }
        String callerPackage = authorizationRequest.getCallerPackage();
        String str2 = authorizationRequest.callerLocalEntry;
        if (!TextUtils.isEmpty(callerPackage) && !TextUtils.isEmpty(str2)) {
            if (!c0ljn.checkArgs()) {
                function12.invoke("sendResult fail: resp checkArgs fail");
                return;
            }
            Intrinsics.checkNotNull(callerPackage);
            if (str != null && !C0H7L.LIZJ(cxt, callerPackage, str)) {
                function12.invoke("sendResult fail: validateSign fail, packageName: " + callerPackage);
                return;
            }
            Bundle bundle = new Bundle();
            if (c0ljn.extras == null) {
                c0ljn.extras = new Bundle();
            }
            c0ljn.extras.putString("aweme_auth_host_app", LIZ());
            c0ljn.LIZJ = authorizationRequest.LIZLLL;
            C0LI7 c0li7 = authorizationRequest.LJ;
            Intrinsics.checkNotNullParameter(c0li7, "<set-?>");
            c0ljn.LIZLLL = c0li7;
            c0li7.LIZ("douyin_call_sdk");
            c0ljn.toBundle(bundle);
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(callerPackage, str2));
            intent.putExtras(bundle);
            intent.addFlags(67108864);
            intent.addFlags(268435456);
            try {
                C535900KtF.LJ("OpenResponseUtils", "sendResult : startLocalEntryActivity " + str2);
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-auth_response");
                function0.invoke();
                LIZIZ(intent);
                AppJumpEntry.startActivity(cxt, intent, tokenCertWith);
                if (function1 != null) {
                    Intrinsics.checkNotNull(str2);
                    function1.invoke(str2);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.ope25", "sendAuthResponse", "java/lang/Exception", ProfileManager.VERSION);
                function12.invoke("sendResult fail: startLocalEntryActivity " + str2 + ", Exception: " + e);
                return;
            }
        }
        function12.invoke("sendResult fail: openPackageName or openLocal Empty, " + callerPackage + " ; " + str2);
    }
}

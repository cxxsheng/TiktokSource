package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.event.ICJReporter;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttcjpaysdk.code.common.CJCodeCommon;
import com.bytedance.ttcjpaysdk.code.common.nfc.INfcRootAbility;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcLaunchData;
import com.bytedance.ttcjpaysdk.code.common.nfc.NfcRouteData;
import com.ss.android.ugc.aweme.cjpay.NfcRooterActivity;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.hostimpl.nfc.NFCEventHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19521811Jd {
    public final INfcRootAbility LIZ;
    public final Activity LIZIZ;
    public final NFCEventHelper LIZJ;
    public NfcLaunchData LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;

    public final void LIZIZ() throws IOException {
        String strJoinToString$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportRouteEnter: timestamp=");
        sb.append(System.currentTimeMillis());
        LIZ(StringBuilderCache.release(sb));
        NFCEventHelper nFCEventHelper = this.LIZJ;
        nFCEventHelper.getClass();
        JSONObject jSONObject = new JSONObject();
        Intent intent = nFCEventHelper.LIZ.getIntent();
        StringBuilder sb2 = new StringBuilder();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str : extras.keySet()) {
                Object obj = extras.get(str);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append('=');
                sb3.append(obj);
                sb3.append(' ');
                sb2.append(StringBuilderCache.release(sb3));
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Activity[] activityStack = ((CJHostService) nFCEventHelper.LIZIZ.getValue()).getActivityStack();
        JSONObject jSONObject2 = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject2, "action", intent.getAction());
        KtSafeMethodExtensionKt.safePut(jSONObject2, "data", intent.getData());
        KtSafeMethodExtensionKt.safePut(jSONObject2, MiPushMessage.KEY_EXTRA, string);
        KtSafeMethodExtensionKt.safePut(jSONObject2, "intent", intent);
        if (activityStack != null) {
            strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(activityStack, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        } else {
            strJoinToString$default = null;
        }
        KtSafeMethodExtensionKt.safePut(jSONObject2, "activityStack", strJoinToString$default);
        KtSafeMethodExtensionKt.safePut(jSONObject, "launch_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        nFCEventHelper.LIZ("n_rd_route_enter", jSONObject);
        ICJReporter iCJReporter = (ICJReporter) CJServiceManager.INSTANCE.getService(ICJReporter.class);
        if (iCJReporter != null) {
            iCJReporter.reportCJBizModuleStart("nfc", null);
        }
    }

    public static void LIZ(String str) {
        CJHelper.LIZJ().i("NfcRooterProxy", str);
    }

    public C19521811Jd(NfcRooterActivity rootAbility) {
        Intrinsics.checkNotNullParameter(rootAbility, "rootAbility");
        this.LIZ = rootAbility;
        rootAbility.getActivity();
        this.LIZIZ = rootAbility;
        this.LIZJ = new NFCEventHelper();
        this.LIZLLL = new NfcLaunchData(0);
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(387));
    }

    public final void LIZJ(boolean z) {
        Object objCreateFailure;
        long jUptimeMillis;
        Intent intent = this.LIZ.getActivity().getIntent();
        Intrinsics.checkNotNull(intent);
        boolean booleanExtra = intent.getBooleanExtra("is_cj_cold_start", false);
        int bootType = ((CJHostService) this.LJFF.getValue()).getBootType();
        C19522011Jf.LIZ.getClass();
        try {
            if (C19522011Jf.LIZIZ == -1) {
                C19522011Jf.LIZIZ = C19522011Jf.LIZ();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.h.CJAppInfoUtils", "getBootType", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19522011Jf.LIZ.getClass();
            CJHelper.LIZJ().e("CJAppInfoUtils", "getBootType fail, " + thM1869exceptionOrNullimpl);
        }
        int i = C19522011Jf.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bootType);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (booleanExtra) {
            jUptimeMillis = SystemClock.uptimeMillis() - ((CJHostService) this.LJFF.getValue()).getColdBootBeginUptimeMS();
        } else {
            jUptimeMillis = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jUptimeMillis;
        String referrer = CJCodeCommon.INSTANCE.getReferrer(this.LIZIZ);
        if (referrer == null) {
            referrer = "unknown";
        }
        C558630Loo.LIZ.getClass();
        NfcRouteData nfcRouteDataLIZIZ = C558630Loo.LIZIZ(intent);
        if (nfcRouteDataLIZIZ == null) {
            CJHelper.LIZJ().e("NfcRooterProxy", "createRouteData: routeData is null");
            nfcRouteDataLIZIZ = new NfcRouteData(0);
        }
        NfcLaunchData nfcLaunchData = new NfcLaunchData(strRelease, booleanExtra, jCurrentTimeMillis, jUptimeMillis, System.currentTimeMillis(), z, referrer, intent, nfcRouteDataLIZIZ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("createLaunchData: launchData=");
        sb2.append(nfcLaunchData);
        LIZ(StringBuilderCache.release(sb2));
        this.LIZLLL = nfcLaunchData;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateLaunchData: ");
        sb3.append(this.LIZLLL);
        LIZ(StringBuilderCache.release(sb3));
        NFCEventHelper nFCEventHelper = this.LIZJ;
        NfcLaunchData launchData = this.LIZLLL;
        nFCEventHelper.getClass();
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        nFCEventHelper.LIZ = launchData;
    }
}

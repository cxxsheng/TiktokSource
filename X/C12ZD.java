package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.utils.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12ZD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZD implements InterfaceC21387518gA {
    public static volatile C1574880qyZ LIZ;
    public static volatile boolean LIZIZ;
    public static InterfaceC19585311dA LIZJ;
    public static final C12ZD LIZLLL = new C12ZD();

    public static void LIZIZ() {
        JSONObject settings;
        InterfaceC19585311dA interfaceC19585311dALIZ;
        try {
            C12ZD c12zd = LIZLLL;
            String strOptString = null;
            if (LIZJ == null) {
                InterfaceC19567611aJ interfaceC19567611aJ = (InterfaceC19567611aJ) BDASdkServiceManager.Companion.getService(InterfaceC19567611aJ.class, null);
                if (interfaceC19567611aJ != null && (interfaceC19585311dALIZ = interfaceC19567611aJ.LIZ()) != null) {
                    interfaceC19585311dALIZ.LIZ(c12zd);
                } else {
                    interfaceC19585311dALIZ = null;
                }
                LIZJ = interfaceC19585311dALIZ;
            }
            InterfaceC19585311dA interfaceC19585311dA = LIZJ;
            if (interfaceC19585311dA != null && (settings = interfaceC19585311dA.getSettings()) != null) {
                strOptString = settings.optString("loki_sdk_settings");
            }
            Lazy lazy = GsonUtils.LIZ;
            LIZ = (C1574880qyZ) GsonUtils.LIZ(strOptString, C1574880qyZ.class);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_base.set1.LokiSettingsManager", "uset1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized C1574880qyZ LIZ() {
        Context applicationContext;
        SharedPreferences sharedPreferences;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            applicationContext = iHostContextDepend.getApplicationContext();
        } else {
            applicationContext = null;
        }
        IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend2 != null && iHostContextDepend2.isDebuggable() && applicationContext != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "LOKI_DEV_SP_NAMESPACE", 0)) != null && sharedPreferences.getBoolean("SP_SETTINGS_SWITCH_STATUS_KEY", false)) {
            return C0WNC.LIZ(applicationContext);
        }
        if (LIZ == null && !LIZIZ) {
            LIZIZ = true;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C1561230qcY.LIZ(new Callable<Unit>() { // from class: X.12ZE
                    @Override // java.util.concurrent.Callable
                    public final Unit call() {
                        C12ZD.LIZIZ();
                        return Unit.INSTANCE;
                    }
                });
            } else {
                LIZIZ();
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC21387518gA
    public final void onSettingsUpdateSuccess(JSONObject jSONObject) {
        LIZIZ();
    }

    @Override // X.InterfaceC21387518gA
    public final void onSettingsUpdateFail(int i, String str, Throwable th) {
        Context applicationContext;
        Lazy lazy = LokiLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code = ");
        sb.append(-1);
        sb.append(", msg: ");
        sb.append(str);
        LokiLogger.LIZIZ("LokiSettingsManager", StringBuilderCache.release(sb), null);
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
            C1519420pX7 c1519420pX7 = new C1519420pX7("loki_get_settings_fail", applicationContext);
            c1519420pX7.LIZ(-1, "code");
            if (str == null) {
                str = "";
            }
            c1519420pX7.LIZ(str, "msg");
            c1519420pX7.LIZJ();
        }
    }
}

package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800170VKi {
    public final WeakReference<Function1<Boolean, Unit>> LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public C800170VKi(Context context, Function1<? super Boolean, Unit> function1) {
        WeakReference<Function1<Boolean, Unit>> weakReference;
        boolean zHasInit;
        Intrinsics.checkNotNullParameter(context, "context");
        if (function1 != null) {
            weakReference = new WeakReference<>(function1);
        } else {
            weakReference = null;
        }
        this.LIZ = weakReference;
        this.LIZIZ = System.currentTimeMillis();
        this.LIZJ = NetworkUtils.isNetworkAvailable(context);
        this.LIZLLL = NetworkUtils.LIZIZ(context, TokenCert.Companion.with("bpea-login_fetch_did_getNetworkType")).name();
        C800170VKi c800170VKi = C800150VKg.LIZ;
        if (AppLog.getSwitchToBdtracker()) {
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.common.applog.NewAppLogBdtrackerImpl").getDeclaredField("sInitGuard");
                declaredField.setAccessible(true);
                zHasInit = declaredField.getBoolean(null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.ex.log38", "gisdidin", "java/lang/Throwable", ProfileManager.VERSION);
                zHasInit = false;
            }
        } else {
            zHasInit = DeviceRegisterManager.hasInit();
        }
        this.LJ = zHasInit;
    }
}

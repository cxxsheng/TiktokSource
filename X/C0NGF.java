package X;

import android.content.Context;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NGF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NGF implements InterfaceC589320MxD {
    public final Context a;
    public final int b;

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 1;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        return true;
    }

    @Override // X.InterfaceC589320MxD
    public final int E() {
        return this.b;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        Map mapLIZLLL = C594550NDm.LIZLLL();
        if (mapLIZLLL != null && Intrinsics.areEqual(mapLIZLLL.get("pre_load_web_engine"), Boolean.TRUE)) {
            System.currentTimeMillis();
            CookieManager.getInstance();
        }
        if (this.a != null && !TTWebSdk.isWebSdkInit()) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KeepAliveLancet_initTTWebView(this.a);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ini.web81", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        TTWebSdk.launchRenderProcess();
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }

    public C0NGF(Context context, int i) {
        this.a = context;
        this.b = i;
    }
}

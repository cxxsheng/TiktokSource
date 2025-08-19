package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12KN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12KN {
    public static final C0B0Z LIZ = new C0B0Z();

    public static void LIZ() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), "Looper.getMainLooper()");
        if (!Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(r1))) {
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
                throw new RuntimeException("AutoTracker is not running in UI thread");
            }
            C1570240qr5.LIZ("AutoTracker", "AutoTracker is not running in UI thread");
        }
    }

    public static void LIZJ(View view) {
        int iHashCode;
        C12KO c12ko;
        LIZ();
        C0B0Z c0b0z = LIZ;
        c0b0z.getClass();
        if (view != null) {
            iHashCode = view.hashCode();
        } else {
            iHashCode = 0;
        }
        WeakReference<C12KO> weakReference = c0b0z.LIZ.get(String.valueOf(iHashCode));
        if (weakReference != null && (c12ko = weakReference.get()) != null) {
            c12ko.k = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.view.View r10, X.C12KP r11) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12KN.LIZIZ(android.view.View, X.12KP):void");
    }
}

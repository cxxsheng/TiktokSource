package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12RJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12RJ {
    public static final List<C058E> LIZ = new ArrayList();
    public static Function0<Unit> LIZIZ;

    public static void LIZJ(String str, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<font color=\"#00CC99\">");
            sb.append(str);
            sb.append("</font>");
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("<strong><font color=\"#FF0000\">");
        sb2.append(new Date(System.currentTimeMillis()).toLocaleString());
        sb2.append(" >> </font></strong> ");
        sb2.append(str);
        ((ArrayList) LIZ).add(new C058E(StringBuilderCache.release(sb2), System.currentTimeMillis()));
        Function0<Unit> function0 = LIZIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void LIZ(final String log, String str, boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(log, "log");
        if (str != null && z) {
            LogUtil.LIZ(str, log);
        }
        if (!C12TL.LIZJ()) {
            return;
        }
        Lazy lazy = HamletPool.LIZ;
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZJ(log, z2);
        } else {
            HamletPool.LIZJ(new Runnable() { // from class: X.12Rz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C12RJ.LIZJ(log, z2);
                }
            });
        }
    }
}

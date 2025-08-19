package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.02lH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C723202lH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object obj, Throwable th, int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(obj.getClass().getSimpleName());
        sb.append("]code:");
        sb.append(i);
        sb.append("  msg:");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (C721202kx.LIZJ() != null) {
            InterfaceC721902l4 interfaceC721902l4LIZJ = C721202kx.LIZJ();
            if (interfaceC721902l4LIZJ != null) {
                interfaceC721902l4LIZJ.e("StrategyCenter", strRelease, th);
                return;
            }
            return;
        }
        if (th == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
    }
}

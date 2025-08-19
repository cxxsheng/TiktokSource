package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0nCK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429650nCK {
    public static C1429650nCK LIZIZ;
    public final C1429640nCJ LIZ = new C1429640nCJ();

    public static C1429650nCK LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C1429650nCK.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1429650nCK();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZJ(AbstractC1429590nCE abstractC1429590nCE) {
        if (abstractC1429590nCE == null) {
            return;
        }
        C1429640nCJ c1429640nCJ = this.LIZ;
        c1429640nCJ.getClass();
        C1429670nCM c1429670nCM = new C1429670nCM(abstractC1429590nCE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1429670nCM.LIZIZ);
        sb.append(" register ");
        sb.append(abstractC1429590nCE.toString());
        StringBuilderCache.release(sb);
        ((ConcurrentHashMap) c1429640nCJ.LIZ).put(c1429670nCM.LIZIZ, new C1429670nCM(abstractC1429590nCE));
    }

    public final void LIZ(String str, C1429630nCI c1429630nCI) {
        try {
            this.LIZ.LIZ(str, c1429630nCI);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.act1.act70", "actcal1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}

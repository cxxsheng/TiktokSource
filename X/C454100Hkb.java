package X;

import Y.AComparatorS64S0000000_10;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.0Hkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454100Hkb {
    public final TreeMap<C454090Hka, C454090Hka> LIZIZ = new TreeMap<>(new AComparatorS64S0000000_10(21));
    public final int LIZ = 20;

    public final synchronized String LIZJ() {
        String string;
        string = "";
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<Map.Entry<C454090Hka, C454090Hka>> it = this.LIZIZ.entrySet().iterator();
            int i = 0;
            while (it.hasNext()) {
                C454090Hka value = it.next().getValue();
                if (value != null) {
                    if (i != r4.size() - 1) {
                        sb.append(value.toString());
                        sb.append("@");
                    } else {
                        sb.append(value.toString());
                    }
                    i++;
                }
            }
            string = sb.toString();
            Logger.debug();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus9.ap.idc", "saids", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return string;
    }

    public final synchronized boolean LIZIZ(C454090Hka c454090Hka) {
        boolean zContainsKey;
        zContainsKey = this.LIZIZ.containsKey(c454090Hka);
        Logger.debug();
        return zContainsKey;
    }

    public final synchronized void LIZ(C454090Hka c454090Hka) {
        try {
            Logger.debug();
            if (Logger.debug()) {
                LIZJ();
            }
            if (this.LIZIZ.size() >= this.LIZ && !LIZIZ(c454090Hka)) {
                Logger.debug();
                TreeMap<C454090Hka, C454090Hka> treeMap = this.LIZIZ;
                treeMap.remove(treeMap.firstKey());
            }
            if (LIZIZ(c454090Hka)) {
                Logger.debug();
                this.LIZIZ.remove(c454090Hka);
            }
            this.LIZIZ.put(c454090Hka, c454090Hka);
            if (Logger.debug()) {
                LIZJ();
            }
            Logger.debug();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.ap.idc", "aid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}

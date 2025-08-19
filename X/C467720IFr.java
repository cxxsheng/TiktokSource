package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0IFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467720IFr {
    public static C467720IFr LIZIZ;
    public final Map<String, C467760IFv> LIZ;

    public static C467720IFr LIZ() {
        if (LIZIZ == null) {
            LIZIZ = new C467720IFr();
        }
        return LIZIZ;
    }

    public C467720IFr() {
        Map<String, C467760IFv> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        this.LIZ = mapSynchronizedMap;
        if (mapSynchronizedMap == null) {
            this.LIZ = Collections.synchronizedMap(new HashMap());
        }
    }

    public final InterfaceC467770IFw LIZIZ(String str) {
        C467760IFv c467760IFv;
        if (str == null) {
            C0IFT.LIZJ("openSDK_LOG.UIListenerManager", "getListnerWithAction action is null!");
            return null;
        }
        synchronized (this.LIZ) {
            c467760IFv = this.LIZ.get(str);
            this.LIZ.remove(str);
        }
        if (c467760IFv == null) {
            return null;
        }
        return c467760IFv.LIZ;
    }

    public final InterfaceC467770IFw LIZJ(int i) {
        String strLIZIZ = C467730IFs.LIZIZ(i);
        if (strLIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getListner action is null! rquestCode=");
            sb.append(i);
            C0IFT.LIZJ("openSDK_LOG.UIListenerManager", StringBuilderCache.release(sb));
            return null;
        }
        return LIZIZ(strLIZIZ);
    }

    public final void LIZLLL(int i, InterfaceC467770IFw interfaceC467770IFw) {
        String strLIZIZ = C467730IFs.LIZIZ(i);
        if (strLIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setListener action is null! rquestCode=");
            sb.append(i);
            C0IFT.LIZJ("openSDK_LOG.UIListenerManager", StringBuilderCache.release(sb));
            return;
        }
        synchronized (this.LIZ) {
            this.LIZ.put(strLIZIZ, new C467760IFv(interfaceC467770IFw));
        }
    }

    public final InterfaceC467770IFw LJ(String str, InterfaceC467770IFw interfaceC467770IFw) {
        char c;
        C467760IFv c467760IFvPut;
        if ("shareToQQ".equals(str)) {
            c = 10103;
        } else if ("shareToQzone".equals(str)) {
            c = 10104;
        } else if ("addToQQFavorites".equals(str)) {
            c = 10105;
        } else if ("sendToMyComputer".equals(str)) {
            c = 10106;
        } else if ("shareToTroopBar".equals(str)) {
            c = 10107;
        } else if ("action_login".equals(str)) {
            c = 11101;
        } else if ("action_request".equals(str)) {
            c = 10100;
        } else {
            c = 65535;
        }
        if (c == 65535) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setListnerWithAction fail, action = ");
            sb.append(str);
            C0IFT.LIZJ("openSDK_LOG.UIListenerManager", StringBuilderCache.release(sb));
            return null;
        }
        synchronized (this.LIZ) {
            c467760IFvPut = this.LIZ.put(str, new C467760IFv(interfaceC467770IFw));
        }
        if (c467760IFvPut == null) {
            return null;
        }
        return c467760IFvPut.LIZ;
    }
}

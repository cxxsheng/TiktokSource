package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0Hsj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459140Hsj {
    public static volatile C459140Hsj LIZIZ;
    public final List<InterfaceC459150Hsk> LIZ = new CopyOnWriteArrayList();

    public static C459140Hsj LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C459140Hsj.class) {
                LIZIZ = new C459140Hsj();
            }
        }
        return LIZIZ;
    }

    public final void LIZLLL(int i, int i2, long j, String str) {
        LIZ(i, str, i2, -1L, null, j);
    }

    public final void LIZJ(int i, int i2, long j, String str, Throwable th) {
        LIZ(i, str, i2, -1L, th, j);
    }

    public final void LIZ(int i, String str, int i2, long j, Throwable th, long j2) {
        Throwable th2;
        int i3;
        String str2;
        int i4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginEventManager execEventListeners, size=");
        sb.append(((CopyOnWriteArrayList) this.LIZ).size());
        MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb));
        Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC459150Hsk interfaceC459150Hsk = (InterfaceC459150Hsk) it.next();
            try {
                th2 = th;
                i3 = i2;
                str2 = str;
                i4 = i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PluginEventManager execEventListeners, status=");
                sb2.append(i4);
                sb2.append(", packageName=");
                sb2.append(str2);
                sb2.append(", versionCode=");
                sb2.append(i3);
                sb2.append(", listener=");
                sb2.append(interfaceC459150Hsk.toString());
                MiraLogger.LIZJ("mira/load", StringBuilderCache.release(sb2));
                interfaceC459150Hsk.onPluginEvent(i4, str2, i3, j, th2, j2);
            } catch (Throwable unused) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PluginEventManager execEventListeners has error, status=");
                sb3.append(i4);
                sb3.append(", packageName=");
                sb3.append(str2);
                sb3.append(", versionCode=");
                sb3.append(i3);
                sb3.append(", listener=");
                sb3.append(interfaceC459150Hsk.toString());
                MiraLogger.LIZIZ("mira/load", StringBuilderCache.release(sb3), th2);
            }
        }
    }
}

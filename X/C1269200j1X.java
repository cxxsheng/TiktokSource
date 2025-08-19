package X;

import com.bytedance.memoryx.StringBuilderCache;
import leakcanary.internal.InternalAppWatcher;

/* renamed from: X.0j1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269200j1X {
    public static volatile C1269190j1W LIZ;

    static {
        C1269190j1W c1269190j1W;
        InternalAppWatcher.LJII.getClass();
        if (InternalAppWatcher.LIZLLL != null) {
            c1269190j1W = new C1269190j1W(31);
        } else {
            c1269190j1W = new C1269190j1W(30);
        }
        LIZ = c1269190j1W;
    }

    public static void LIZ(C1269190j1W c1269190j1W) {
        LIZ = c1269190j1W;
        InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
        if (interfaceC1269410j1s != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Updated AppWatcher.config to ");
            sb.append(c1269190j1W);
            interfaceC1269410j1s.d(StringBuilderCache.release(sb));
        }
    }
}

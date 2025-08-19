package X;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0XcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856710XcQ implements InterfaceC856720XcR {
    public static final C856710XcQ LIZIZ = new C856710XcQ();
    public static final Set<InterfaceC856720XcR> LIZ = new CopyOnWriteArraySet();

    @Override // X.InterfaceC856720XcR
    public final void onScreenOff() {
        Iterator<InterfaceC856720XcR> it = LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onScreenOff();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // X.InterfaceC856720XcR
    public final void onScreenOn() {
        Iterator<InterfaceC856720XcR> it = LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onScreenOn();
            } catch (Throwable unused) {
            }
        }
    }
}

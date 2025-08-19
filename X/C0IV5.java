package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0IV5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IV5 implements InterfaceC833580WgD {
    public static long a;
    public static boolean b;
    public static boolean c;
    public static final C0IV5 e = new C0IV5();
    public static final CopyOnWriteArrayList<Function1<Boolean, Unit>> d = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC833580WgD
    public final long LIZIZ() {
        return a;
    }

    @Override // X.InterfaceC833580WgD
    public final boolean isAppBackground() {
        return b;
    }

    @Override // X.InterfaceC833580WgD
    public final void LIZ(Function1<? super Boolean, Unit> function1) {
        d.add(function1);
    }

    public static void LIZJ(boolean z) {
        if (z == b) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeBackgroundState isBackground ");
        sb.append(z);
        C1243720iMR.LJ("BackgroundStateContainer", StringBuilderCache.release(sb));
        if (z) {
            b = true;
            a = SystemClock.elapsedRealtime();
            Iterator<Function1<Boolean, Unit>> it = d.iterator();
            while (it.hasNext()) {
                it.next().invoke(Boolean.TRUE);
            }
            return;
        }
        b = false;
        a = 0L;
        Iterator<Function1<Boolean, Unit>> it2 = d.iterator();
        while (it2.hasNext()) {
            it2.next().invoke(Boolean.FALSE);
        }
    }
}

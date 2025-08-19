package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8G, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8G implements InterfaceC1192920h2V {
    public static long LIZJ;
    public static long LIZLLL;
    public static int LJFF;
    public static boolean LJI;
    public static final C0Z8G LIZ = new C0Z8G();
    public static final CopyOnWriteArraySet<C0Z8M> LIZIZ = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArrayList<C0Z8F> LJ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC1192920h2V
    public final void LIZ(long j, long j2, String str) {
    }

    @Override // X.InterfaceC1192920h2V
    public final void LIZIZ(long j, long j2, String str) {
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJI(long j, long j2) {
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJII(long j, long j2, String str) {
    }

    @Override // X.InterfaceC1192920h2V
    public final void LIZJ() {
        LJ.clear();
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJ() {
        LJ.clear();
    }

    @Override // X.InterfaceC1192920h2V
    public final void LIZLLL() {
        LJ.clear();
        LJI = true;
    }

    public static void LJIIIIZZ(C0Z8M cardLoadObserver) {
        Intrinsics.checkNotNullParameter(cardLoadObserver, "cardLoadObserver");
        LIZIZ.add(cardLoadObserver);
    }

    public final void LJIILIIL(C0Z8N holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.LJII(this);
        LJFF++;
    }

    public final void LJIILJJIL(C0Z8N holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.LIZIZ(this);
        LJFF--;
    }

    @JvmStatic
    public static final void LJIIJ(C0Z8H data) {
        C0Z8F next;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZIZ.isEmpty()) {
            return;
        }
        if (LIZJ == 0 && data.LJI == -1) {
            return;
        }
        long jUptimeMillis = data.LJI;
        if (jUptimeMillis == -1) {
            jUptimeMillis = SystemClock.uptimeMillis() - LIZJ;
        }
        data.LJIIIZ = jUptimeMillis;
        if (data.LJIIIIZZ == 0) {
            data.LJIIIIZZ = LIZJ;
        }
        LIZJ = 0L;
        data.LJIILJJIL = LJI;
        if (LJFF > 0) {
            Iterator<C0Z8F> it = LJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C0Z8F c0z8f = next;
                    if (Intrinsics.areEqual(c0z8f.LIZ, data.LIZ) && Intrinsics.areEqual(c0z8f.LIZIZ, String.valueOf(data.LJIILL))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0Z8F c0z8f2 = next;
            if (c0z8f2 != null) {
                data.LJIILIIL = c0z8f2.LIZJ;
                data.LJIJI = false;
                ((HashMap) data.LJII).putAll(c0z8f2.LJFF);
                LJ.remove(c0z8f2);
            }
        }
        Iterator<C0Z8M> it2 = LIZIZ.iterator();
        while (it2.hasNext()) {
            C0Z8M next2 = it2.next();
            if (Intrinsics.areEqual(next2.Wb(), data.LIZ) || Intrinsics.areEqual(next2.Wb(), "ALL_SCENE")) {
                next2.t5(data);
            }
        }
    }

    @Override // X.InterfaceC1192920h2V
    public final void LJFF(long j, long j2) {
        LJ.clear();
        LJI = false;
    }

    @JvmStatic
    public static final void LJIIJJI(int i, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CopyOnWriteArraySet<C0Z8M> copyOnWriteArraySet = LIZIZ;
        if (copyOnWriteArraySet.isEmpty()) {
            return;
        }
        LIZLLL = SystemClock.uptimeMillis();
        Iterator<C0Z8M> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C0Z8M next = it.next();
            if (Intrinsics.areEqual(next.Wb(), scene) || Intrinsics.areEqual(next.Wb(), "ALL_SCENE")) {
                next.XF(scene);
            }
        }
    }

    @JvmStatic
    public static final void LJIIL(int i, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String type = String.valueOf(i);
        Intrinsics.checkNotNullParameter(type, "type");
        CopyOnWriteArraySet<C0Z8M> copyOnWriteArraySet = LIZIZ;
        if (!copyOnWriteArraySet.isEmpty()) {
            if (LIZLLL > 0) {
                long jUptimeMillis = SystemClock.uptimeMillis() - LIZLLL;
                if (jUptimeMillis >= 0) {
                    C0Z8F c0z8f = new C0Z8F(scene, type, jUptimeMillis, Long.valueOf(LIZLLL), Collections.emptyMap());
                    if (LJFF > 0) {
                        LJ.add(c0z8f);
                    }
                    Iterator<C0Z8M> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        C0Z8M next = it.next();
                        if (Intrinsics.areEqual(next.Wb(), scene) || Intrinsics.areEqual(next.Wb(), "ALL_SCENE")) {
                            next.uU(c0z8f);
                        }
                    }
                }
            }
            LIZLLL = 0L;
        }
    }

    @JvmStatic
    public static final void LJIIIZ(int i, int i2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CopyOnWriteArraySet<C0Z8M> copyOnWriteArraySet = LIZIZ;
        if (copyOnWriteArraySet.isEmpty()) {
            return;
        }
        LIZJ = SystemClock.uptimeMillis();
        Iterator<C0Z8M> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C0Z8M next = it.next();
            if (Intrinsics.areEqual(next.Wb(), scene) || Intrinsics.areEqual(next.Wb(), "ALL_SCENE")) {
                next.ZQ(new C0Z8H(scene, i, i2, RenderType.NATIVE, 0));
            }
        }
    }
}

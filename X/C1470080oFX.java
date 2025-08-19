package X;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0oFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470080oFX {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final List<C1299420joH> LIZIZ;
    public final Bundle LIZJ;

    public final void LIZIZ() {
        LJIIL(null, "finish");
    }

    public final long LJFF() {
        return LJIIJJI("finish");
    }

    public final long LJII() {
        return LJIIJJI("start");
    }

    public final void LJIILL() {
        LJIIL(null, "start");
    }

    public final synchronized void LJIILJJIL() {
        ((ArrayList) this.LIZIZ).clear();
        this.LIZJ.clear();
    }

    public C1470080oFX(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new Bundle();
    }

    public final synchronized boolean LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZJ.getBoolean(key, false);
    }

    public final synchronized long LJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZJ.getLong(key, 0L);
    }

    public final synchronized String LJIIIIZZ(String defaultValue) {
        String string;
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        string = this.LIZJ.getString("click_source", defaultValue);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final synchronized C1299420joH LJIIIZ(String event) {
        C1299420joH c1299420joH;
        Intrinsics.checkNotNullParameter(event, "event");
        int iLJIIJ = LJIIJ(event);
        if (iLJIIJ != -1) {
            c1299420joH = (C1299420joH) ((ArrayList) this.LIZIZ).get(iLJIIJ);
        } else {
            c1299420joH = null;
        }
        return c1299420joH;
    }

    public final long LJIIJJI(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1299420joH c1299420joHLJIIIZ = LJIIIZ(event);
        if (c1299420joHLJIIIZ != null) {
            return c1299420joHLJIIIZ.LIZIZ;
        }
        return 0L;
    }

    public final synchronized int LJIIJ(String event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((C1299420joH) it.next()).LIZ, event)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        return i;
    }

    public final synchronized void LJIILIIL(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ.putBoolean(key, z);
    }

    public final synchronized long LIZLLL(String endEvent, String beginEvent) {
        Intrinsics.checkNotNullParameter(endEvent, "endEvent");
        Intrinsics.checkNotNullParameter(beginEvent, "beginEvent");
        return LJIIJJI(endEvent) - LJIIJJI(beginEvent);
    }

    public static void LIZ(C1470080oFX c1470080oFX, InterfaceC1470130oFc callback) {
        synchronized (c1470080oFX) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            int iLJIIJ = c1470080oFX.LJIIJ("start");
            int iLJIIJ2 = c1470080oFX.LJIIJ("finish");
            if (iLJIIJ >= 0 && iLJIIJ2 < ((ArrayList) c1470080oFX.LIZIZ).size() && iLJIIJ < iLJIIJ2) {
                List listSlice = CollectionsKt___CollectionsKt.slice((List) c1470080oFX.LIZIZ, new IntRange(iLJIIJ, iLJIIJ2));
                C1470080oFX c1470080oFX2 = new C1470080oFX(c1470080oFX.LIZ);
                ((ArrayList) c1470080oFX2.LIZIZ).addAll(listSlice);
                c1470080oFX2.LIZJ.putAll(c1470080oFX.LIZJ);
                callback.LIZ(c1470080oFX2);
                return;
            }
            callback.onFailure();
        }
    }

    public final synchronized void LJIIL(Long l, String event) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event, "start")) {
            C1299420joH c1299420joH = (C1299420joH) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ);
            String str = null;
            if (c1299420joH != null) {
                str = c1299420joH.LIZ;
            }
            if (!Intrinsics.areEqual(str, "start")) {
                return;
            }
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1299420joH) next).LIZ, event)) {
                    if (next != null) {
                        return;
                    }
                }
            }
        }
        if (l == null) {
            jLongValue = SystemClock.uptimeMillis();
        } else {
            jLongValue = l.longValue();
        }
        if (Intrinsics.areEqual(event, "start")) {
            LJIILJJIL();
        }
        ((ArrayList) this.LIZIZ).add(new C1299420joH(event, jLongValue));
    }
}

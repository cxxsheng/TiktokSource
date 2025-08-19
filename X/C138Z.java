package X;

import Y.ARunnableS1S0111000_40;
import android.os.HandlerThread;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ml.impl.har.SmartHARServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.138Z, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C138Z {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public InterfaceC200033138i LIZLLL;
    public C200032138h LJ;
    public TransmitHandler LJIIJJI;
    public HandlerThread LJIIL;
    public TransmitHandler LJIILIIL;
    public C200025138a LJIILJJIL;
    public final ArrayList<InterfaceC200037138m> LJFF = new ArrayList<>();
    public C138W LJI = null;
    public C138W LJII = null;
    public C138S LJIIIIZZ = null;
    public final ReentrantReadWriteLock LJIIIZ = new ReentrantReadWriteLock();
    public final LinkedList<C138W> LJIIJ = new LinkedList<>();
    public boolean LJIILL = false;
    public int LJIILLIIL = -999;
    public int LJIIZILJ = -999;
    public final RunnableC200031138g LJIJ = new Runnable() { // from class: X.138g
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (C200039138o.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HARService.continuousPredictIntervalRunnable harSensorManager:");
                sb.append(this.a.LJIILJJIL);
                StringBuilderCache.release(sb);
            }
            C200025138a c200025138a = this.a.LJIILJJIL;
            if (c200025138a != null) {
                c200025138a.LJII(true);
            }
            this.a.LIZJ();
        }
    };
    public final C200034138j LJIJI = new C200034138j(this);

    public final void LJ() {
        C200025138a c200025138a = this.LJIILJJIL;
        if (c200025138a != null) {
            c200025138a.n = false;
            c200025138a.LJIIIZ();
        }
        TransmitHandler transmitHandler = this.LJIILIIL;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        TransmitHandler transmitHandler2 = this.LJIIJJI;
        if (transmitHandler2 != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler2, null);
        }
    }

    public final int LJFF() {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.getLastIntStatus result:");
            sb.append(this.LJI);
            StringBuilderCache.release(sb);
        }
        C138W c138w = this.LJI;
        if (c138w != null) {
            return c138w.LIZ;
        }
        return 0;
    }

    public final Map<String, Float> LJII() {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.getLastResult result:");
            sb.append(this.LJI);
            StringBuilderCache.release(sb);
        }
        C138W c138w = this.LJI;
        if (c138w != null) {
            return c138w.LIZLLL;
        }
        return null;
    }

    public final boolean LJIIJ() {
        if (!LIZIZ()) {
            return false;
        }
        if (!this.LIZ && (this.LIZJ || LIZLLL())) {
            this.LIZ = true;
        }
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        if (this.LJIILL && this.LJIILLIIL == 0) {
            return true;
        }
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService not canPredict!!!! hasInit:");
            sb.append(this.LJIILL);
            sb.append(" lastInitErrCode:");
            sb.append(this.LJIILLIIL);
            StringBuilderCache.release(sb);
            return false;
        }
        return false;
    }

    public final void LIZJ() {
        C200032138h c200032138h;
        TransmitHandler transmitHandler = this.LJIILIIL;
        if (transmitHandler != null && (c200032138h = this.LJ) != null && c200032138h.LIZIZ > 0) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJIJ);
            this.LJIILIIL.postDelayed(this.LJIJ, this.LJ.LIZIZ);
            if (C200039138o.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HARService.checkAndPutContinuousPredictMsg continuousPredictIntervalMs:");
                sb.append(this.LJ.LIZIZ);
                StringBuilderCache.release(sb);
            }
        }
    }

    public final void LJIILJJIL() {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.stopPredicting hasInit:");
            sb.append(this.LJIILL);
            sb.append(" predicting:");
            sb.append(this.LIZ);
            sb.append(" oncePredicting:");
            sb.append(this.LIZJ);
            StringBuilderCache.release(sb);
        }
        if (this.LIZ || this.LIZJ) {
            this.LIZ = false;
            this.LIZJ = false;
            LJ();
        }
    }

    public final boolean LJIIJJI() {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.startOncePredictingWithSensorKeepRegister hasInit:");
            sb.append(this.LJIILL);
            sb.append(" predicting:");
            sb.append(this.LIZ);
            sb.append(" oncePredicting:");
            sb.append(this.LIZJ);
            sb.append(" lastIsOncePredictingWithSensorKeepRegister:");
            sb.append(this.LIZIZ);
            StringBuilderCache.release(sb);
        }
        if (this.LIZ && !this.LIZIZ) {
            return true;
        }
        boolean zLJIIJ = LJIIJ();
        if (zLJIIJ) {
            this.LIZIZ = true;
            C200025138a c200025138a = this.LJIILJJIL;
            if (c200025138a != null) {
                c200025138a.LJII(true);
            }
        }
        return zLJIIJ;
    }

    public final boolean LJIIL() {
        C200032138h c200032138h = this.LJ;
        if (c200032138h != null && c200032138h.LIZJ) {
            return LJIIJJI();
        }
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.startOncePredictingWithSensorUnRegister hasInit:");
            sb.append(this.LJIILL);
            sb.append(" predicting:");
            sb.append(this.LIZ);
            sb.append(" oncePredicting:");
            sb.append(this.LIZJ);
            StringBuilderCache.release(sb);
        }
        if (!LIZIZ()) {
            return false;
        }
        if (!this.LIZJ && (this.LIZ || LIZLLL())) {
            this.LIZJ = true;
        }
        return this.LIZJ;
    }

    public final boolean LJIILIIL() {
        C200032138h c200032138h = this.LJ;
        if (c200032138h != null && c200032138h.LIZIZ > 0) {
            if (C200039138o.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HARService.startPredicting continuousPredictIntervalMs:");
                sb.append(this.LJ.LIZIZ);
                StringBuilderCache.release(sb);
            }
            return LJIIJJI();
        }
        if (C200039138o.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HARService.startPredicting hasInit:");
            sb2.append(this.LJIILL);
            sb2.append(" predicting:");
            sb2.append(this.LIZ);
            StringBuilderCache.release(sb2);
        }
        boolean zLJIIJ = LJIIJ();
        if (zLJIIJ) {
            this.LIZIZ = false;
            C200025138a c200025138a = this.LJIILJJIL;
            if (c200025138a != null) {
                c200025138a.LJII(false);
            }
        }
        return zLJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() {
        /*
            Method dump skipped, instructions count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C138Z.LIZLLL():boolean");
    }

    public final void LIZ(SmartHARServiceImpl smartHARServiceImpl) {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService addPredictListener listener:");
            sb.append(smartHARServiceImpl);
            StringBuilderCache.release(sb);
        }
        if (smartHARServiceImpl != null) {
            synchronized (this.LJFF) {
                if (!this.LJFF.contains(smartHARServiceImpl)) {
                    this.LJFF.add(smartHARServiceImpl);
                }
            }
        }
    }

    public final int LJI(int i, boolean z) {
        Float value;
        List<C138W> listLJIIIIZZ = LJIIIIZZ(i, z);
        int iLIZIZ = 0;
        if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
            HashMap map = new HashMap();
            int size = listLJIIIIZZ.size();
            while (iLIZIZ < size) {
                Map<String, Float> map2 = listLJIIIIZZ.get(iLIZIZ).LIZLLL;
                if (map2 != null) {
                    for (Map.Entry<String, Float> entry : map2.entrySet()) {
                        if (entry != null && (value = entry.getValue()) != null) {
                            Float f = (Float) map.get(entry.getKey());
                            if (f != null) {
                                value = Float.valueOf(value.floatValue() + f.floatValue());
                            }
                            map.put(entry.getKey(), value);
                        }
                    }
                }
                iLIZIZ++;
            }
            iLIZIZ = C200027138c.LIZIZ(C200027138c.LIZ(map));
        }
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.getLastRangeMostIntStatus status:");
            sb.append(iLIZIZ);
            StringBuilderCache.release(sb);
        }
        return iLIZIZ;
    }

    public final List<C138W> LJIIIIZZ(int i, boolean z) {
        ArrayList arrayList;
        C138W c138w;
        if ((!z || this.LJI == null) && this.LJIIJ.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            if (z && (c138w = this.LJI) != null) {
                arrayList.add(c138w);
                i--;
            }
            if (!this.LJIIJ.isEmpty()) {
                this.LJIIIZ.readLock().lock();
                try {
                    int iMin = Math.min(i, this.LJIIJ.size());
                    for (int i2 = 0; i2 < iMin; i2++) {
                        arrayList.add(this.LJIIJ.get(i2));
                    }
                } finally {
                    this.LJIIIZ.readLock().unlock();
                }
            }
        }
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService.getRangeHistoryHarStatus outList:");
            sb.append(arrayList);
            StringBuilderCache.release(sb);
        }
        return arrayList;
    }

    public final void LJIIIZ(boolean z, int i, Map<String, Float> map, Map<String, Float> map2, Map<String, Float> map3) {
        boolean z2;
        if (z && map != null) {
            C138W c138w = this.LJI;
            if (C200039138o.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HARService.recordHistoryHarStatus statusInfo:");
                sb.append(c138w);
                StringBuilderCache.release(sb);
            }
            if (c138w != null) {
                this.LJIIIZ.writeLock().lock();
                try {
                    this.LJIIJ.addFirst(c138w);
                    if (this.LJIIJ.size() > 64) {
                        this.LJIIJ.removeLast();
                    }
                } finally {
                    this.LJIIIZ.writeLock().unlock();
                }
            }
            this.LJI = new C138W(map);
            if (map2 != null && !((ConcurrentHashMap) map2).isEmpty() && map3 != null && !((ConcurrentHashMap) map3).isEmpty()) {
                this.LJII = new C138W(map2);
                this.LJIIIIZZ = new C138S(map3);
            }
        }
        TransmitHandler transmitHandler = this.LJIIJJI;
        if (transmitHandler != null && !this.LJFF.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C200039138o.LIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HARService.onPredictResultChanged success:");
            sb2.append(z);
            sb2.append(" errCode:");
            sb2.append(i);
            sb2.append(" outputs:");
            sb2.append(map);
            sb2.append("needCallback:");
            sb2.append(z2);
            sb2.append(" lastSuccessPredictResult:");
            sb2.append(this.LJI);
            sb2.append(" predictListeners.size:");
            sb2.append(this.LJFF.size());
            StringBuilderCache.release(sb2);
        }
        if (C200039138o.LIZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("HARService.checkAndStopOncePredicting hasInit:");
            sb3.append(this.LJIILL);
            sb3.append(" predicting:");
            sb3.append(this.LIZ);
            sb3.append(" oncePredicting:");
            sb3.append(this.LIZJ);
            StringBuilderCache.release(sb3);
        }
        if (this.LIZJ) {
            this.LIZJ = false;
            if (!this.LIZ) {
                LJ();
            }
        }
        if (z2) {
            transmitHandler.post(new ARunnableS1S0111000_40(this, z, i, 1));
        }
    }
}

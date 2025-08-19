package X;

import android.os.Build;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* renamed from: X.0Am6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276670Am6 {
    public static volatile C276670Am6 LJIIL;
    public final int LIZ;
    public final boolean LIZIZ;
    public final List<Integer> LIZJ;
    public final boolean LIZLLL;
    public final List<C276690Am8> LJ;
    public int LJFF;
    public boolean LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public final RunnableC276680Am7 LJIIIZ;
    public JSONArray LJIIJ;
    public JSONArray LJIIJJI;

    public static C276670Am6 LIZIZ() {
        if (LJIIL == null) {
            synchronized (C276670Am6.class) {
                if (LJIIL == null) {
                    LJIIL = new C276670Am6();
                }
            }
        }
        return LJIIL;
    }

    public final void LJ() {
        this.LJFF = 0;
        ((CopyOnWriteArrayList) this.LJ).clear();
        this.LJI = false;
        this.LJIIIIZZ = false;
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJIIIZ);
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }

    public final boolean LIZJ() {
        int i = this.LIZ;
        if (i == 1 || i == 2) {
            if (!this.LIZIZ) {
                if (this.LJIIIIZZ) {
                    return false;
                }
                return true;
            }
            List<Integer> list = this.LIZJ;
            if (list != null && list.contains(Integer.valueOf(Build.VERSION.SDK_INT))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Am7] */
    public C276670Am6() {
        C275660AkT c275660AkT = C275660AkT.LIZ;
        this.LIZ = c275660AkT.getValue().LIZIZ;
        this.LIZIZ = c275660AkT.getValue().LIZJ;
        this.LIZJ = c275660AkT.getValue().LIZLLL;
        this.LIZLLL = c275660AkT.getValue().LJ;
        this.LJ = new CopyOnWriteArrayList();
        this.LJFF = 0;
        this.LJI = false;
        this.LJII = -1;
        this.LJIIIIZZ = false;
        this.LJIIIZ = new Runnable() { // from class: X.0Am7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!((CopyOnWriteArrayList) this.a.LJ).isEmpty()) {
                    Iterator it = ((CopyOnWriteArrayList) this.a.LJ).iterator();
                    while (it.hasNext()) {
                        C276690Am8 c276690Am8 = (C276690Am8) it.next();
                        if (c276690Am8 != null && c276690Am8.LIZLLL != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("waitFirstFrameRunnable targetTask position=");
                            sb.append(c276690Am8.LIZJ);
                            ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb));
                            c276690Am8.LIZLLL.run();
                        }
                        ((CopyOnWriteArrayList) this.a.LJ).remove(c276690Am8);
                    }
                    C276670Am6 c276670Am6 = this.a;
                    c276670Am6.LJI = false;
                    c276670Am6.LJIIIIZZ = false;
                    QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.a.LJIIIZ);
                }
            }
        };
        this.LJIIJ = null;
        this.LJIIJJI = null;
    }

    public final void LJII() {
        if (!this.LIZLLL) {
            return;
        }
        if (this.LJIIJ == null) {
            this.LJIIJ = new JSONArray();
        }
        if (this.LJIIJJI == null) {
            this.LJIIJJI = new JSONArray();
        }
        for (int i = 0; i < ((CopyOnWriteArrayList) this.LJ).size(); i++) {
            C276690Am8 c276690Am8 = (C276690Am8) ((CopyOnWriteArrayList) this.LJ).get(i);
            if (c276690Am8 != null) {
                this.LJIIJ.put(c276690Am8.LIZ);
                JSONArray jSONArray = this.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c276690Am8.LIZJ);
                sb.append("_");
                sb.append(c276690Am8.LIZIZ);
                jSONArray.put(StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mTotalSlideTasks=");
        sb2.append(((CopyOnWriteArrayList) this.LJ).size());
        sb2.append("，printTotalSlideTaskIds=");
        sb2.append(this.LJIIJ.toString());
        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("printTotalSlideTasks=");
        sb3.append(this.LJIIJJI.toString());
        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb3));
    }

    public final void LJIIIIZZ() {
        LJII();
        Iterator it = ((CopyOnWriteArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            C276690Am8 c276690Am8 = (C276690Am8) it.next();
            if (c276690Am8 != null && c276690Am8.LIZLLL != null) {
                if (this.LIZIZ) {
                    List<Integer> list = this.LIZJ;
                    if (list != null && list.contains(Integer.valueOf(Build.VERSION.SDK_INT))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("direct run isPost=");
                        sb.append(this.LIZIZ);
                        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb));
                        c276690Am8.LIZLLL.run();
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("insert queue run isPost=");
                        sb2.append(this.LIZIZ);
                        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb2));
                        GlobalHandler.LJ(c276690Am8.LIZLLL);
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("direct run isPost=");
                    sb3.append(this.LIZIZ);
                    ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb3));
                    c276690Am8.LIZLLL.run();
                }
                ((CopyOnWriteArrayList) this.LJ).remove(c276690Am8);
            }
        }
        this.LJI = false;
    }

    public final void LIZLLL() {
        boolean z;
        boolean z2;
        if (((CopyOnWriteArrayList) this.LJ).isEmpty()) {
            return;
        }
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && this.LJFF == 0) {
                    if (C275660AkT.LIZ.getValue().LJFF) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mayRunSlideTask hasFirstFrame=");
                        sb.append(this.LJI);
                        sb.append(" targetPosition=");
                        sb.append(this.LJII);
                        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb));
                        if (this.LJI) {
                            LJIIIIZZ();
                            return;
                        }
                        LJII();
                        Iterator it = ((CopyOnWriteArrayList) this.LJ).iterator();
                        while (it.hasNext()) {
                            C276690Am8 c276690Am8 = (C276690Am8) it.next();
                            if (c276690Am8 != null && c276690Am8.LIZLLL != null) {
                                boolean z3 = false;
                                if (c276690Am8.LIZJ == this.LJII) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                List<Integer> list = this.LIZJ;
                                if (list != null && list.contains(Integer.valueOf(Build.VERSION.SDK_INT))) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z && !z2) {
                                    z3 = true;
                                }
                                this.LJIIIIZZ = z3;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("runTargetTask isTargetTask=");
                                sb2.append(z);
                                sb2.append(" isAndroid1213=");
                                sb2.append(z2);
                                sb2.append(" isNeedWaitFirstFrame=");
                                sb2.append(this.LJIIIIZZ);
                                ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb2));
                                if (z) {
                                    if (z2) {
                                        c276690Am8.LIZLLL.run();
                                        ((CopyOnWriteArrayList) this.LJ).remove(c276690Am8);
                                    } else {
                                        GlobalHandler.LIZIZ().postDelayed(this.LJIIIZ, C275660AkT.LIZ.getValue().LJI);
                                    }
                                } else {
                                    if (this.LIZIZ) {
                                        if (z2) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("direct run isPost=");
                                            sb3.append(this.LIZIZ);
                                            ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb3));
                                            c276690Am8.LIZLLL.run();
                                        } else {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("insert queue run isPost=");
                                            sb4.append(this.LIZIZ);
                                            ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb4));
                                            GlobalHandler.LJ(c276690Am8.LIZLLL);
                                        }
                                    } else {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("direct run isPost=");
                                        sb5.append(this.LIZIZ);
                                        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb5));
                                        c276690Am8.LIZLLL.run();
                                    }
                                    ((CopyOnWriteArrayList) this.LJ).remove(c276690Am8);
                                }
                            }
                        }
                        return;
                    }
                    LJIIIIZZ();
                    return;
                }
                return;
            }
            if (this.LJFF != 0) {
                return;
            }
            LJIIIIZZ();
            return;
        }
        LJIIIIZZ();
    }

    public final void LJI(int i) {
        this.LJFF = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mState=");
        sb.append(this.LJFF);
        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb));
        LIZLLL();
    }

    public final void LJFF(int i, boolean z) {
        this.LJI = z;
        this.LJII = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlaying hasFirstFrame=");
        sb.append(this.LJI);
        sb.append(" targetPosition=");
        sb.append(this.LJII);
        ALogger.i("SlideTaskDelay", StringBuilderCache.release(sb));
        LIZLLL();
    }

    public final void LIZ(int i, int i2, Runnable runnable) {
        ((CopyOnWriteArrayList) this.LJ).add(new C276690Am8(i, i2, runnable));
        LIZLLL();
    }
}

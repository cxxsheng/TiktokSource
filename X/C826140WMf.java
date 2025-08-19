package X;

import android.view.MotionEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0WMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826140WMf {
    public final List<C826160WMh> LIZ = new ArrayList();
    public volatile boolean LIZIZ = false;
    public final int LIZJ;

    public final void LIZIZ() {
        try {
            C0WCB c0wcb = C0WBR.LIZ;
            Runnable runnable = new Runnable() { // from class: X.0WMg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        int size = ((ArrayList) this.a.LIZ).size() - 1;
                        double d = ((C826160WMh) ((ArrayList) this.a.LIZ).get(size)).LJ;
                        while (size >= 0) {
                            C826160WMh c826160WMh = (C826160WMh) ((ArrayList) this.a.LIZ).get(size);
                            long j = c826160WMh.LJ;
                            if (d < j && size != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("uploadEvent abandon ");
                                sb.append(c826160WMh.LJ);
                                sb.append(" ");
                                sb.append(c826160WMh.LJFF);
                                StringBuilderCache.release(sb);
                            } else {
                                C826180WMj.LIZ(c826160WMh.LIZ, c826160WMh.LIZIZ, c826160WMh.LIZJ, c826160WMh.LIZLLL, c826160WMh.LJFF, j);
                                d -= 33.3333d;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("uploadEvent use ");
                                sb2.append(c826160WMh.LJ);
                                sb2.append(" ");
                                sb2.append(c826160WMh.LJFF);
                                StringBuilderCache.release(sb2);
                            }
                            size--;
                        }
                        ((ArrayList) this.a.LIZ).clear();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.OnTouchReportListener$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    } catch (Throwable th) {
                        this.a.LIZIZ = false;
                        throw th;
                    }
                    this.a.LIZIZ = false;
                }
            };
            HandlerC826170WMi handlerC826170WMi = c0wcb.LIZIZ;
            if (handlerC826170WMi != null) {
                handlerC826170WMi.post(runnable);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.OnTouchReportListener", "uploadEvent", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C826140WMf(int i) {
        this.LIZJ = 6000;
        if (i > 6000) {
            this.LIZJ = i;
        }
    }

    public final void LIZ(MotionEvent motionEvent) throws Throwable {
        int action;
        if (!this.LIZIZ) {
            try {
                if (((ArrayList) this.LIZ).size() < this.LIZJ) {
                    action = motionEvent.getAction();
                    try {
                        C826160WMh c826160WMh = new C826160WMh();
                        c826160WMh.LIZ = motionEvent.getPressure();
                        c826160WMh.LIZIZ = motionEvent.getTouchMajor();
                        c826160WMh.LIZJ = motionEvent.getX();
                        c826160WMh.LIZLLL = motionEvent.getY();
                        c826160WMh.LJ = motionEvent.getEventTime();
                        c826160WMh.LJFF = motionEvent.getAction();
                        ((ArrayList) this.LIZ).add(c826160WMh);
                        ((ArrayList) this.LIZ).size();
                        if (action != 1) {
                            return;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.bdt.OnTouchReportListener", "oto", "java/lang/Exception", ProfileManager.VERSION);
                        if (action != 1) {
                            return;
                        }
                        this.LIZIZ = true;
                        LIZIZ();
                    } catch (Throwable th) {
                        th = th;
                        if (action != 1) {
                            throw th;
                        }
                        this.LIZIZ = true;
                        LIZIZ();
                        throw th;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                action = 1;
            } catch (Throwable th2) {
                th = th2;
            }
            this.LIZIZ = true;
            LIZIZ();
        }
    }
}

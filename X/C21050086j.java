package X;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21050086j {
    public static void LIZ(final int i, final RecyclerView.RecycledViewPool recycledViewPool, final C08NC c08nc) {
        AbstractRunnableC1220230hkY abstractRunnableC1220230hkY = new AbstractRunnableC1220230hkY(i, recycledViewPool, c08nc) { // from class: X.0hkW
            public CallbackRunnable _d_p;
            public final int a;
            public final RecyclerView.RecycledViewPool b;
            public final C08NC c;

            @Override // java.lang.Runnable
            public final void run() {
                C1220220hkX c1220220hkX;
                boolean z;
                RecyclerView.ViewHolder viewHolderLJI;
                RecyclerView.RecycledViewPool recycledViewPool2 = this.b;
                if ((recycledViewPool2 instanceof C1220220hkX) && (c1220220hkX = (C1220220hkX) recycledViewPool2) != null) {
                    int i2 = this.a;
                    synchronized (c1220220hkX) {
                        C1220200hkV c1220200hkVLJII = c1220220hkX.LJII(i2);
                        z = true;
                        if (c1220200hkVLJII.LIZIZ.size() >= c1220200hkVLJII.LIZ - 1) {
                            z = false;
                        }
                    }
                    if (z && (viewHolderLJI = this.c.LJI(this.a)) != null) {
                        c1220220hkX.putRecycledView(viewHolderLJI);
                    }
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Intrinsics.checkNotNullParameter(recycledViewPool, "recycledViewPool");
                Intrinsics.checkNotNullParameter(c08nc, "vhProducer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchVHPreloadTask#");
                sb.append(i);
                final String strRelease = StringBuilderCache.release(sb);
                new Runnable(strRelease) { // from class: X.0hkY
                    public CallbackRunnable _d_p;

                    {
                        Intrinsics.checkNotNullParameter(strRelease, "taskName");
                    }
                };
                this.a = i;
                this.b = recycledViewPool;
                this.c = c08nc;
            }
        };
        TransmitHandler transmitHandler = C21048086h.LIZ;
        try {
            C21048086h.LIZIZ.offer(abstractRunnableC1220230hkY);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.opt.vhp.ecs30", "ata", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LIZIZ(C08NC c08nc, RecyclerView.RecycledViewPool recycledViewPool, String str) {
        if (c08nc != null && recycledViewPool != null && !C21048086h.LIZJ) {
            if (!Intrinsics.areEqual(str, "goods") || !C21052086l.LIZ) {
                LIZ(22, recycledViewPool, c08nc);
            }
            if (!Intrinsics.areEqual(str, "goods")) {
                int i = 1;
                do {
                    LIZ(1, recycledViewPool, c08nc);
                    LIZ(2, recycledViewPool, c08nc);
                    LIZ(6, recycledViewPool, c08nc);
                    i++;
                } while (i < 5);
            }
            LIZ(11, recycledViewPool, c08nc);
            LIZ(9, recycledViewPool, c08nc);
            if (!C21048086h.LIZJ) {
                C21048086h.LIZJ = true;
                C21048086h.LIZ.post(new Runnable() { // from class: X.086i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            for (Runnable runnablePoll = C21048086h.LIZIZ.poll(); runnablePoll != null; runnablePoll = C21048086h.LIZIZ.poll()) {
                                SystemClock.uptimeMillis();
                                runnablePoll.run();
                                if (!C21048086h.LIZJ) {
                                    C21048086h.LIZIZ.clear();
                                    return;
                                }
                            }
                            C21048086h.LIZJ = false;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.opt.vhp.ecs30", "ruta", "java/lang/Exception", ProfileManager.VERSION);
                            C21048086h.LIZJ = false;
                        }
                        C21048086h.LIZIZ.clear();
                    }
                });
            }
        }
    }
}

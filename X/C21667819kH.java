package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.List;

/* renamed from: X.19kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667819kH {
    public static final List<String> LIZ = Collections.singletonList("OldAppLogDataMigrator");
    public static volatile int LIZIZ = 10;
    public static final String LIZJ;
    public static volatile int LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select _id from queue order by _id asc limit ");
        sb.append(LIZIZ);
        LIZJ = StringBuilderCache.release(sb);
        LIZLLL = 1000;
        LJ = false;
        LJFF = false;
        LJI = false;
    }

    public static void LIZ(final C21664919jo c21664919jo, final C21664719jm c21664719jm) {
        if (LJ && c21664919jo.LJJJ) {
            c21664919jo.LJJLIL.LIZLLL(0, LIZ, "Start to migrate events...", new Object[0]);
            C0H2L.LIZ().submit(new Runnable() { // from class: X.19jv
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:225:0x03de A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:226:0x03df  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x0108 A[Catch: all -> 0x02f6, TRY_ENTER, TryCatch #15 {all -> 0x02f6, blocks: (B:42:0x00ff, B:45:0x0108), top: B:265:0x00ff }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.InterruptedException {
                    /*
                        Method dump skipped, instructions count: 1043
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21665619jv.run():void");
                }
            });
        }
    }

    public static void LIZIZ(final C21664919jo c21664919jo, final C21664719jm c21664719jm) {
        if (LJI && c21664919jo.LJJJ) {
            c21664919jo.LJJLIL.LIZLLL(0, LIZ, "Start to migrate packed logs data...", new Object[0]);
            C0H2L.LIZ().submit(new Runnable() { // from class: X.19k2
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:54:0x0191  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x01a1  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.InterruptedException {
                    /*
                        Method dump skipped, instructions count: 445
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC21666319k2.run():void");
                }
            });
        }
    }
}

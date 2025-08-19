package X;

import java.util.Calendar;

/* renamed from: X.0Hll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454820Hll {
    public static final C454820Hll LIZ = new C454820Hll();
    public static boolean LIZIZ;

    public final synchronized void LIZJ() {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ() {
        /*
            long r5 = java.lang.System.currentTimeMillis()
            java.util.Calendar r4 = java.util.Calendar.getInstance()
            r0 = 11
            int r3 = r4.get(r0)
            r0 = 20
            r2 = 1
            r1 = 12
            if (r1 > r3) goto L34
            if (r3 >= r0) goto L3f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            LIZIZ(r4, r0)
        L1d:
            long r2 = r4.getTimeInMillis()
            long r2 = r2 - r5
            r0 = 5000(0x1388, double:2.4703E-320)
            long r0 = java.lang.Math.max(r2, r0)
            bolts.Task r2 = bolts.Task.delay(r0)
            X.0Hlk<TTaskResult, TContinuationResult> r1 = new bolts.Continuation() { // from class: X.0Hlk
                static {
                    /*
                        X.0Hlk r0 = new X.0Hlk
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Hlk<TTaskResult, TContinuationResult>) X.0Hlk.a X.0Hlk
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C454810Hlk.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C454810Hlk.<init>():void");
                }

                @Override // bolts.Continuation
                public final java.lang.Object then(bolts.Task r2) {
                    /*
                        r1 = this;
                        r0 = 1
                        com.ss.android.ugc.aweme.feed.fakeicon.AppWidgetGuideHelper.LIZ(r0)
                        X.C454820Hll.LIZ()
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C454810Hlk.then(bolts.Task):java.lang.Object");
                }
            }
            java.util.concurrent.ExecutorService r0 = bolts.Task.BACKGROUND_EXECUTOR
            r2.continueWith(r1, r0)
            return
        L34:
            if (r3 < 0) goto L3f
            if (r3 >= r1) goto L3f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            LIZIZ(r4, r1)
            goto L1d
        L3f:
            r0 = 5
            r4.add(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            LIZIZ(r4, r1)
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C454820Hll.LIZ():void");
    }

    public static void LIZIZ(Calendar calendar, int i) {
        calendar.set(11, i);
        calendar.set(12, 0);
        calendar.set(14, 0);
    }
}

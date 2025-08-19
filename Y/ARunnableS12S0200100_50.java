package Y;

import X.C1802810wuC;
import X.C2322871FpS;
import X.C786480UmR;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public class ARunnableS12S0200100_50 implements Runnable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS12S0200100_50 aRunnableS12S0200100_50) {
        C2322871FpS c2322871FpS;
        HunterContainerView this$0 = (HunterContainerView) aRunnableS12S0200100_50.l0;
        long j = aRunnableS12S0200100_50.j2;
        Ref.ObjectRef loadSchemaLatchRecord = (Ref.ObjectRef) aRunnableS12S0200100_50.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(loadSchemaLatchRecord, "$loadSchemaLatchRecord");
        HunterContext hunterContext = this$0.f;
        if (hunterContext != null && (c2322871FpS = hunterContext.LJFF) != null) {
            c2322871FpS.LJFF(Long.valueOf(System.currentTimeMillis() - j));
        }
        this$0.LJIILJJIL();
    }

    public static final void run$3(ARunnableS12S0200100_50 aRunnableS12S0200100_50) {
        HunterPopup this$0 = (HunterPopup) aRunnableS12S0200100_50.l0;
        long j = aRunnableS12S0200100_50.j2;
        Ref.ObjectRef loadSchemaLatchRecord = (Ref.ObjectRef) aRunnableS12S0200100_50.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(loadSchemaLatchRecord, "$loadSchemaLatchRecord");
        HunterContext hunterContext = this$0.a;
        if (hunterContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            hunterContext = null;
        }
        C2322871FpS c2322871FpS = hunterContext.LJFF;
        if (c2322871FpS != null) {
            c2322871FpS.LJFF(Long.valueOf(System.currentTimeMillis() - j));
        }
        this$0.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.String] */
    public static final void run$0(ARunnableS12S0200100_50 aRunnableS12S0200100_50) throws InterruptedException {
        C2322871FpS c2322871FpS;
        List<C786480UmR> list = (List) aRunnableS12S0200100_50.l0;
        HunterContainerView this$0 = (HunterContainerView) aRunnableS12S0200100_50.l1;
        long j = aRunnableS12S0200100_50.j2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        for (C786480UmR c786480UmR : list) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = c786480UmR.LIZJ;
                if (j2 > 0) {
                    c786480UmR.LIZIZ.await(j2, TimeUnit.MILLISECONDS);
                } else {
                    c786480UmR.LIZIZ.await();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) objectRef.element);
                sb.append('[');
                sb.append(c786480UmR.LIZ);
                sb.append("]: ");
                sb.append(jCurrentTimeMillis2);
                sb.append(';');
                objectRef.element = StringBuilderCache.release(sb);
            } catch (Error e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.hu.ba.hun2", "trlosch8", "java/lang/Error", ProfileManager.VERSION);
            }
        }
        HunterContext hunterContext = this$0.f;
        if (hunterContext != null && (c2322871FpS = hunterContext.LJFF) != null) {
            c2322871FpS.LJI("load_schema_latch_record", (String) objectRef.element);
        }
        AsyncStackHandler.postAtFrontOfQueue(C1802810wuC.LIZ(), new ARunnableS12S0200100_50(this$0, j, objectRef, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.String] */
    public static final void run$2(ARunnableS12S0200100_50 aRunnableS12S0200100_50) throws InterruptedException {
        List<C786480UmR> list = (List) aRunnableS12S0200100_50.l0;
        HunterPopup this$0 = (HunterPopup) aRunnableS12S0200100_50.l1;
        long j = aRunnableS12S0200100_50.j2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        for (C786480UmR c786480UmR : list) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = c786480UmR.LIZJ;
                if (j2 > 0) {
                    c786480UmR.LIZIZ.await(j2, TimeUnit.MILLISECONDS);
                } else {
                    c786480UmR.LIZIZ.await();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) objectRef.element);
                sb.append('[');
                sb.append(c786480UmR.LIZ);
                sb.append("]: ");
                sb.append(jCurrentTimeMillis2);
                sb.append(';');
                objectRef.element = StringBuilderCache.release(sb);
            } catch (Error e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.hu.po.hun12", "trlosch9", "java/lang/Error", ProfileManager.VERSION);
            }
        }
        HunterContext hunterContext = this$0.a;
        if (hunterContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hunterContext");
            hunterContext = null;
        }
        C2322871FpS c2322871FpS = hunterContext.LJFF;
        if (c2322871FpS != null) {
            c2322871FpS.LJI("load_schema_latch_record", (String) objectRef.element);
        }
        AsyncStackHandler.postAtFrontOfQueue(C1802810wuC.LIZ(), new ARunnableS12S0200100_50(this$0, j, objectRef, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02a6  */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.1Fdc] */
    /* JADX WARN: Type inference failed for: r2v11, types: [X.1Fdc] */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.1Fdc] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.1Fdc] */
    /* JADX WARN: Type inference failed for: r2v8, types: [X.1Fdc] */
    /* JADX WARN: Type inference failed for: r2v9, types: [X.1Fdc] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x024a -> B:64:0x026f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x024c -> B:63:0x026c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$4(Y.ARunnableS12S0200100_50 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS12S0200100_50.run$4(Y.ARunnableS12S0200100_50):void");
    }

    public ARunnableS12S0200100_50(Object obj, long j, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j2 = j;
        this.l1 = obj2;
    }
}

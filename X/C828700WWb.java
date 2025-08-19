package X;

import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WWb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828700WWb {
    public static final Field LIZ;
    public static final Field LIZIZ;
    public static final Field LIZJ;
    public static final Field LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    static {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "<clinit>"
            java.lang.String r3 = "c.b.lo.aw.groupon.gue.con12.ref9"
            r7 = 1
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r1 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.String r0 = "mViewFlinger"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L18
            r1.setAccessible(r7)     // Catch: java.lang.Throwable -> L18
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L18
            goto L23
        L18:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L23:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            r2 = 0
            if (r0 == 0) goto L2e
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            r1 = r2
        L2e:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            X.C828700WWb.LIZ = r1
            if (r1 == 0) goto L35
            goto L37
        L35:
            r1 = r2
            goto L48
        L37:
            java.lang.Class r1 = r1.getType()     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L35
            java.lang.String r0 = "mOverScroller"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L35
            r1.setAccessible(r7)     // Catch: java.lang.Throwable -> L4c
        L48:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4c
            goto L57
        L4c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L57:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L61
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            r1 = r2
        L61:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            X.C828700WWb.LIZIZ = r1
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r1 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.String r0 = "mScrollingChildHelper"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L76
            r1.setAccessible(r7)     // Catch: java.lang.Throwable -> L78
        L72:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L78
            goto L83
        L76:
            r1 = r2
            goto L72
        L78:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L83:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 == 0) goto L8d
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            r1 = r2
        L8d:
            java.lang.reflect.Field r1 = (java.lang.reflect.Field) r1
            X.C828700WWb.LIZJ = r1
            java.lang.Class<androidx.recyclerview.widget.RecyclerView$LayoutManager> r1 = androidx.recyclerview.widget.RecyclerView.LayoutManager.class
            java.lang.String r0 = "mSmoothScroller"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto La2
            r1.setAccessible(r7)     // Catch: java.lang.Throwable -> La4
        L9e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> La4
            goto Laf
        La2:
            r1 = r2
            goto L9e
        La4:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        Laf:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            if (r0 != 0) goto Lbb
            r2 = r1
        Lb6:
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2
            X.C828700WWb.LIZLLL = r2
            return
        Lbb:
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
            goto Lb6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C828700WWb.<clinit>():void");
    }

    public static final OverScroller LIZ(Object obj) {
        Object objCreateFailure;
        Object obj2;
        Object obj3 = null;
        try {
            Field field = LIZIZ;
            if (field != null) {
                obj2 = field.get(obj);
            } else {
                obj2 = null;
            }
            if (obj2 instanceof OverScroller) {
                objCreateFailure = (OverScroller) obj2;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.ref9", "govescr7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            obj3 = objCreateFailure;
        } else {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        return (OverScroller) obj3;
    }

    public static final Object LIZIZ(RecyclerView recyclerView) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            Field field = LIZ;
            if (field != null) {
                objCreateFailure = field.get(recyclerView);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.ref9", "getViewFlinger", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return objCreateFailure;
        }
        EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        return null;
    }

    public static final void LIZJ(RecyclerView recyclerView, C1EUA nestedScrollingChildHelper) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(nestedScrollingChildHelper, "nestedScrollingChildHelper");
        try {
            Field field = LIZJ;
            if (field != null) {
                field.set(recyclerView, nestedScrollingChildHelper);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.con12.ref9", "setNestedScrollingChildHelper", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
    }
}

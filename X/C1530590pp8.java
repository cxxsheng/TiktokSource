package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0pp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530590pp8 {
    public final int LIZJ = 3;
    public final int LIZLLL = 30;
    public final LinkedList<C1530610ppA> LIZ = new LinkedList<>();
    public final ArrayList<C1530610ppA> LIZIZ = new ArrayList<>(3);

    public final C1530610ppA LIZ() {
        C1530610ppA c1530610ppACreateFailure;
        C1530610ppA c1530610ppA;
        synchronized (this.LIZ) {
            try {
                c1530610ppACreateFailure = this.LIZ.removeLast();
                Result.m1866constructorimpl(c1530610ppACreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.pre1.Recorder", "fetchLatestPreparingTask$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
                c1530610ppACreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(c1530610ppACreateFailure);
            }
            if (Result.m1872isFailureimpl(c1530610ppACreateFailure)) {
                c1530610ppACreateFailure = null;
            }
            c1530610ppA = (C1530610ppA) c1530610ppACreateFailure;
        }
        return c1530610ppA;
    }

    public final void LJ(C1529630pna c1529630pna) {
        synchronized (this.LIZ) {
            C1530610ppA c1530610ppALIZIZ = LIZIZ(c1529630pna);
            LinkedList<C1530610ppA> linkedList = this.LIZ;
            if (linkedList != null) {
                TypeIntrinsics.asMutableCollection(linkedList).remove(c1530610ppALIZIZ);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
            }
        }
    }

    public final C1530610ppA LIZIZ(C1529630pna c1529630pna) {
        C1530610ppA next;
        C1530610ppA c1530610ppA;
        synchronized (this.LIZ) {
            Iterator<C1530610ppA> it = this.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZJ, c1529630pna)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1530610ppA = next;
        }
        return c1530610ppA;
    }

    public final C1530610ppA LIZJ(C1529630pna c1529630pna) {
        C1530610ppA next;
        C1530610ppA c1530610ppA;
        synchronized (this.LIZIZ) {
            Iterator<C1530610ppA> it = this.LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.LIZJ, c1529630pna)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c1530610ppA = next;
        }
        return c1530610ppA;
    }

    public final boolean LIZLLL(C1529630pna c1529630pna) {
        Object objCreateFailure;
        boolean z;
        try {
            if (LIZJ(c1529630pna) != null) {
                z = true;
            } else {
                z = false;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.pre1.Recorder", "isPreloadPerformed$forest_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}

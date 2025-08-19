package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C552601yr implements InterfaceC552701ys {
    public final CopyOnWriteArrayList<WeakReference<InterfaceC552701ys>> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC552701ys
    public final void LIZ(C0OER c0oer) {
        Object objCreateFailure;
        try {
            Iterator<WeakReference<InterfaceC552701ys>> it = this.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC552701ys interfaceC552701ys = it.next().get();
                if (interfaceC552701ys != null) {
                    interfaceC552701ys.LIZ(c0oer);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.rep1.hoo5", "r", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = O.C("reporter error : ", thM1869exceptionOrNullimpl.getMessage());
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ApW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195511ApW<Element> {
    public final CopyOnWriteArrayList<Element> LIZ = new CopyOnWriteArrayList<>();

    public final void LIZ(Element element) {
        if (!this.LIZ.contains(element)) {
            this.LIZ.add(element);
        }
    }

    public final void LIZIZ(Function1<? super Element, Unit> action) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<Element> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                action.invoke(it.next());
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.uti.mut5", "dis2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C21712719rW c21712719rW = new C21712719rW("Dsp.MutableSafeCollection");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dsp.");
                sb.append("Dsp.MutableSafeCollection");
                c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
            }
        }
    }
}

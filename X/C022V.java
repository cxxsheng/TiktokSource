package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022V<T> implements C022U<T> {
    public final T LIZ;
    public final Set<T> LIZIZ;

    public C022V(T t2) {
        this.LIZ = t2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZIZ = linkedHashSet;
        if (t2 != null) {
            linkedHashSet.add(t2);
        }
    }

    @Override // X.C022U
    public final void LIZ(Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                block.invoke(it.next());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.com.ProxyListeners", "withEach", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}

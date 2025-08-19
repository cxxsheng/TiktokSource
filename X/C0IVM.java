package X;

import com.bytedance.salamander.adapter.SLThread;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IVM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IVM {
    public static final C0IVM LIZIZ = new C0IVM();
    public final C471200ITb LIZ = new C471200ITb("anniex.salamander.monitor", true);

    public final void LIZ(Function1<? super Boolean, ? extends Object> workLoad) {
        Intrinsics.checkNotNullParameter(workLoad, "workLoad");
        SLThread.Companion companion = SLThread.LIZ;
        C471200ITb c471200ITb = this.LIZ;
        Intrinsics.checkNotNull(c471200ITb);
        companion.runOnThread(0.0d, c471200ITb, workLoad);
    }
}

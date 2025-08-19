package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5643021u {
    public static final void LIZIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ut.ech3", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public static final <T> T LIZ(T t2, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            t2 = block.invoke();
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.ut.ech3", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            return t2;
        }
    }
}

package X;

import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEZ {
    public static final void LIZ(CachalotContext cachalotContext, C0ZFA listener) {
        C900610ZEq c900610ZEq;
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object objLJFF = cachalotContext.LJFF("KEY_SCROLL");
        if ((objLJFF instanceof C900610ZEq) && (c900610ZEq = (C900610ZEq) objLJFF) != null) {
            c900610ZEq.LIZ.add(listener);
        }
    }

    public static final void LIZIZ(CachalotContext cachalotContext, C0ZFA listener) {
        C900610ZEq c900610ZEq;
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object objLJFF = cachalotContext.LJFF("KEY_SCROLL");
        if ((objLJFF instanceof C900610ZEq) && (c900610ZEq = (C900610ZEq) objLJFF) != null) {
            c900610ZEq.LIZ.remove(listener);
        }
    }
}

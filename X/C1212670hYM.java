package X;

import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212670hYM {
    public static final void LIZ() {
        EnsureManager.ensureNotReachHere();
    }

    public static final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        EnsureManager.ensureNotReachHere(msg);
    }
}

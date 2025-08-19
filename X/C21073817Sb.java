package X;

import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21073817Sb {
    public static final void LIZ(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        if (Intrinsics.areEqual(group, "scope-modules")) {
            C1759206nz c1759206nz = C1759206nz.LIZIZ;
            c1759206nz.getClass();
            ScopeManager scopeManager = ScopeManager.LIZ;
            scopeManager.registerModule(c1759206nz);
            scopeManager.registerModule(C1755706nQ.LIZ);
            C17V8 c17v8 = C17V8.LIZIZ;
            c17v8.getClass();
            scopeManager.registerModule(c17v8);
            scopeManager.registerModule(C1758106no.LIZ);
            C1454340nq9.LIZ.LIZ();
            C17UD c17ud = C17UD.LIZIZ;
            c17ud.getClass();
            scopeManager.registerModule(c17ud);
            scopeManager.registerModule(C1755606nP.LIZ);
            C1454350nqA.LIZ.LIZ();
            return;
        }
        if (!Intrinsics.areEqual(group, "settings")) {
            return;
        }
        C17NP.LIZ();
    }
}

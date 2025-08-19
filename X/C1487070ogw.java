package X;

import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.ultrasettings.generated.Aweme_2F_multilink_2D_base.__UltraSettingsCollection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487070ogw {
    public static final void LIZ(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        if (Intrinsics.areEqual(group, "scope-modules")) {
            C1487080ogx c1487080ogx = C1487080ogx.LIZIZ;
            c1487080ogx.getClass();
            ScopeManager scopeManager = ScopeManager.LIZ;
            scopeManager.registerModule(c1487080ogx);
            C1454340nq9.LIZ.LIZ();
            scopeManager.registerModule(C1756106nU.LIZ);
            C1478800oTb c1478800oTb = C1478800oTb.LIZIZ;
            c1478800oTb.getClass();
            scopeManager.registerModule(c1478800oTb);
            scopeManager.registerModule(C1756706na.LIZ);
            C1454350nqA.LIZ.LIZ();
            scopeManager.registerModule(C1755306nM.LIZ);
            scopeManager.registerModule(C1755106nK.LIZ);
            return;
        }
        if (!Intrinsics.areEqual(group, "settings")) {
            return;
        }
        C17NP.LIZ();
        __UltraSettingsCollection.LIZ.injectUltraSettings();
    }
}

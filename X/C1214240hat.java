package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214240hat {
    public static final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.ut.SafetyExtensionsKt", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = SearchTool.LIZ;
            if (!SearchTool.LJIIJJI()) {
                EnsureManager.ensureNotReachHere(e);
                return;
            }
            throw e;
        }
    }
}

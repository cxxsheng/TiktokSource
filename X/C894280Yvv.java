package X;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894280Yvv {
    public static final void LIZ(AnnieXLynxView annieXLynxView, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "<this>");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "SearchDynamic#ensureSyncStrategy");
        }
        try {
            if (annieXLynxView.getThreadStrategyForRendering() == ThreadStrategyForRendering.MULTI_THREADS || annieXLynxView.getThreadStrategyForRendering() == ThreadStrategyForRendering.MOST_ON_TASM) {
                try {
                    annieXLynxView.attachEngineToUIThread();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.co.ut.swi6", "enssystr3", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "attachEngineToUIThread failed");
                }
                if ((annieXLynxView.getThreadStrategyForRendering() == ThreadStrategyForRendering.PART_ON_LAYOUT || annieXLynxView.getThreadStrategyForRendering() == ThreadStrategyForRendering.ALL_ON_UI) && function0 != null) {
                    function0.invoke();
                }
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "SearchDynamic#ensureSyncStrategy");
            }
        }
    }
}

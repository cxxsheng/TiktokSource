package X;

import com.ss.android.ugc.aweme.env.ToolsDebugExperimentGetter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ct1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248641Ct1 {
    public static final void LIZIZ(Function0 debugBlock) {
        Intrinsics.checkNotNullParameter(debugBlock, "debugBlock");
        if (ToolsDebugExperimentGetter.LIZ.isDebug()) {
            debugBlock.invoke();
        }
    }

    public static final <T> T LIZ(Function0<? extends T> debugBlock, Function0<? extends T> releaseBlock) {
        Intrinsics.checkNotNullParameter(debugBlock, "debugBlock");
        Intrinsics.checkNotNullParameter(releaseBlock, "releaseBlock");
        if (ToolsDebugExperimentGetter.LIZ.isDebug()) {
            return debugBlock.invoke();
        }
        return releaseBlock.invoke();
    }
}

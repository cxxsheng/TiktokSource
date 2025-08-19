package X;

import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319781FkT {
    public final PluginStateRegistry.Phase LIZ;
    public final PluginStateRegistry.PhaseState LIZIZ;
    public Integer LIZJ;

    public final int LIZ(C2319781FkT other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (((this.LIZ.ordinal() * 10) + this.LIZIZ.getOrder()) - (other.LIZ.ordinal() * 10)) - other.LIZIZ.getOrder();
    }

    public C2319781FkT(PluginStateRegistry.Phase phase, PluginStateRegistry.PhaseState state) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = phase;
        this.LIZIZ = state;
    }
}

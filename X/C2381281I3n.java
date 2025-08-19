package X;

import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381281I3n {
    public final Set<WaveNode> LIZ;
    public final Set<WaveNode> LIZIZ;
    public WaveNet LIZJ;
    public final WaveNode LIZLLL;

    public C2381281I3n(WaveNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZLLL = node;
        this.LIZ = new LinkedHashSet();
        this.LIZIZ = new LinkedHashSet();
    }

    public final void LIZ(Function1<? super C0T5O, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        WaveNet waveNet = this.LIZJ;
        if (waveNet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        waveNet.LJ(action);
    }

    public final void LIZIZ(AbstractC745490T6a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        WaveNet waveNet = this.LIZJ;
        if (waveNet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        }
        waveNet.LJI(event);
    }
}

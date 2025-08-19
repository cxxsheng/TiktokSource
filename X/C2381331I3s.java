package X;

import com.bytedance.wave.core.WaveNode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381331I3s {
    public static WaveNode LIZ(Object tag, Function0 gen2, Function1 block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(gen2, "gen");
        Intrinsics.checkNotNullParameter(block, "block");
        C2381311I3q c2381311I3q = new C2381311I3q(tag, gen2);
        block.invoke(c2381311I3q);
        WaveNode waveNode = new WaveNode(c2381311I3q.LIZIZ, c2381311I3q.LIZJ);
        waveNode.LIZIZ = c2381311I3q.LIZ;
        return waveNode;
    }
}

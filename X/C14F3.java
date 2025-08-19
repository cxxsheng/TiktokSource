package X;

import com.ss.ugc.aweme.LabelCandidate;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14F3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14F3 {
    public final C14FR LIZ;
    public final LabelCandidate LIZIZ;

    public final <T> T LIZ(Function2<? super C14FR, ? super LabelCandidate, ? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return block.invoke(this.LIZ, this.LIZIZ);
    }

    public C14F3(C14FR component, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        this.LIZ = component;
        this.LIZIZ = labelCandidate;
    }
}

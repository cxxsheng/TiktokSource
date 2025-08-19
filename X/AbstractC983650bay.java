package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.elementbubble.IElementBubbleProcessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC983650bay implements IElementBubbleProcessor {
    public ElementGuideBubbleStruct LIZ;

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.common.elementbubble.IElementBubbleProcessor
    public void LIZIZ(InterfaceC973680bKt nearbyC2Context, ElementGuideBubbleStruct bubble) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        this.LIZ = bubble;
    }

    public final void LIZJ(InterfaceC973680bKt nearbyC2Context, String str) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        C983970bbU.LJFF(nearbyC2Context.getPageType(), this.LIZ, str);
    }
}

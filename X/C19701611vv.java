package X;

import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19701611vv {
    public static final void LIZ(LinkedList<CardAnimationEvent> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "<this>");
        while (linkedList.size() > 0) {
            CardAnimationEvent cardAnimationEventPollFirst = linkedList.pollFirst();
            if (cardAnimationEventPollFirst != null) {
                cardAnimationEventPollFirst.LJIJ = true;
                cardAnimationEventPollFirst.LIZJ(CardAnimationEvent.State.EVENT_END);
            }
        }
    }
}

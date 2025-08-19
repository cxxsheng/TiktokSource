package X;

import android.content.Context;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.base.model.feedback.Question;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915430Zow {
    public static final boolean LIZJ(FeedItem feedItem, FeedItem item) {
        Intrinsics.checkNotNullParameter(feedItem, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        FeedbackCard feedbackCard = feedItem.feedbackCard;
        if (feedbackCard == null && item.feedbackCard == null) {
            return Intrinsics.areEqual(feedItem, item);
        }
        return Intrinsics.areEqual(feedbackCard, item.feedbackCard);
    }

    public static final Pair<Float, Float> LIZ(float f, float f2, float f3) {
        float fLJIL = C1621630sBy.LJIL() - f2;
        float f4 = fLJIL * f;
        float fLJJI = C1621630sBy.LJJI();
        if (f4 > fLJJI && f != 0.0f) {
            f4 = fLJJI - f3;
            fLJIL = f4 / f;
        }
        return new Pair<>(Float.valueOf(f4), Float.valueOf(fLJIL));
    }

    public static final AbstractC915350Zoo LIZIZ(Question question, Context context, InterfaceC915560Zp9 listener, boolean z) {
        Intrinsics.checkNotNullParameter(question, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Long l = question.type;
        if (l != null) {
            long jLongValue = l.longValue();
            if (z && jLongValue == 1) {
                return new C915450Zoy(context, question, listener);
            }
            if (jLongValue == 1) {
                return new C915460Zoz(context, question, listener);
            }
            if (jLongValue == 2) {
                return new C915440Zox(context, question, listener);
            }
            if (jLongValue == 3) {
                return new C915470Zp0(context, question, listener);
            }
            return null;
        }
        return null;
    }
}

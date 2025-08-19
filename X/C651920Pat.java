package X;

import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.KtvRoomFeedbackGuideDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651920Pat {
    public static KtvRoomFeedbackGuideDialog LIZ(C0PS7 predicateContent, KtvMusicFeedbackDialog.FeedbackType feedbackType) {
        Intrinsics.checkNotNullParameter(predicateContent, "predicateContent");
        Intrinsics.checkNotNullParameter(feedbackType, "feedbackType");
        KtvRoomFeedbackGuideDialog ktvRoomFeedbackGuideDialog = new KtvRoomFeedbackGuideDialog();
        ktvRoomFeedbackGuideDialog.predicateContent = predicateContent;
        ktvRoomFeedbackGuideDialog.feedbackType = feedbackType;
        ktvRoomFeedbackGuideDialog.outDismissListener = null;
        return ktvRoomFeedbackGuideDialog;
    }
}

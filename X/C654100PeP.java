package X;

import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654100PeP {
    public static KtvMusicFeedbackDialog LIZ(KtvMusicFeedbackDialog.FeedbackType type, C0PS7 predicateContent, String requestPage, int i, Boolean bool) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(predicateContent, "predicateContent");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        KtvMusicFeedbackDialog ktvMusicFeedbackDialog = new KtvMusicFeedbackDialog();
        ktvMusicFeedbackDialog.feedbacktType = type;
        ktvMusicFeedbackDialog.predicateContent = predicateContent;
        ktvMusicFeedbackDialog.requestPage = requestPage;
        ktvMusicFeedbackDialog.panelHeight = i;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ktvMusicFeedbackDialog.enableFontScale = zBooleanValue;
        return ktvMusicFeedbackDialog;
    }
}

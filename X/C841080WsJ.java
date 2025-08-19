package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.following.experiment.QuestionLength;

@SettingsKey("video_qa_question_maxlength")
/* renamed from: X.0WsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841080WsJ {
    public static final QuestionLength LIZ;

    static {
        QuestionLength questionLength = new QuestionLength(50, 4);
        QuestionLength questionLength2 = (QuestionLength) SettingsManager.getInstance().getValueSafely("video_qa_question_maxlength", QuestionLength.class, questionLength);
        if (questionLength2 != null) {
            questionLength = questionLength2;
        }
        LIZ = questionLength;
    }
}

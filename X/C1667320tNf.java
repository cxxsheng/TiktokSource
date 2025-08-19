package X;

import com.ss.android.ugc.aweme.experiment.QuestionnaireNewStyleSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.QuestionCardFrequencyControl;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.QuestionnaireStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667320tNf {
    public static boolean LIZ(VideoItemParams videoItemParams) {
        Aweme aweme;
        QuestionnaireStruct questionnaireStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!((Boolean) QuestionnaireNewStyleSetting.LIZ.getValue()).booleanValue() || (aweme = videoItemParams.getAweme()) == null || !C1666140tLl.LIZIZ(aweme) || (questionnaireStruct = aweme.questionnaire) == null || !StringUtilsKt.isNonNullOrEmpty(questionnaireStruct.feData) || !StringUtilsKt.isNonNullOrEmpty(questionnaireStruct.schema) || !Intrinsics.areEqual(questionnaireStruct.version, "3.6")) {
            return false;
        }
        QuestionCardFrequencyControl.LIZ.getClass();
        QuestionCardFrequencyControl.LJIIIZ();
        if (QuestionCardFrequencyControl.LIZLLL.contains(aweme.getAid())) {
            return true;
        }
        if (QuestionCardFrequencyControl.LJ.contains(aweme.getAid())) {
            return false;
        }
        return QuestionCardFrequencyControl.LIZIZ();
    }
}

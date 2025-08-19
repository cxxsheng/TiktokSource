package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.EvaluationExtraConfig;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.PublishBtnStyle;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059390dZ8 {
    public static PublishBtnStyle LIZ(C1055690dTA inputContext) {
        C1055130dSG c1055130dSGYd;
        CommentInputParam commentInputParam;
        BravoInputConfig bravoInputConfig;
        EvaluationExtraConfig evaluationExtraConfig;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        if (inputContext.f) {
            return PublishBtnStyle.LANDSCAPE_STYLE;
        }
        if (C1059410dZA.LIZ(inputContext.A)) {
            if (inputContext.o) {
                InterfaceC1049520dJD interfaceC1049520dJD = inputContext.B;
                if (interfaceC1049520dJD != null && (c1055130dSGYd = interfaceC1049520dJD.yd()) != null && (commentInputParam = c1055130dSGYd.h) != null && (bravoInputConfig = commentInputParam.LJIIJ) != null && (evaluationExtraConfig = bravoInputConfig.getEvaluationExtraConfig()) != null && (numValueOf = Integer.valueOf(evaluationExtraConfig.getButtonStyle())) != null) {
                    if (numValueOf.intValue() == 2) {
                        return PublishBtnStyle.EVALUATION_TOP_RIGHT_STYLE;
                    }
                    if (numValueOf.intValue() == 1) {
                        return PublishBtnStyle.EVALUATION_WIDER_STYLE;
                    }
                }
                return PublishBtnStyle.BELOW_EDITOR_STYLE;
            }
            return PublishBtnStyle.BELOW_EDITOR_STYLE;
        }
        return PublishBtnStyle.RIGHT_STYLE;
    }
}

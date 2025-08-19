package X;

import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.model.ImOneCardViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImTextInvalidSettings;

/* renamed from: X.0uTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709480uTf {
    public static final boolean LIZ(BaseContent baseContent) {
        SystemContent extContent;
        SystemContent.ExamTemplete[] examTemplete;
        SystemContent.ExamTemplete examTemplete2;
        int examId = 0;
        if (baseContent != null && (extContent = baseContent.getExtContent()) != null && (examTemplete = extContent.getExamTemplete()) != null && (examTemplete2 = examTemplete[0]) != null) {
            examId = examTemplete2.getExamId();
        }
        return ImTextInvalidSettings.LIZ(examId);
    }

    public static final boolean LIZIZ(ImOneCardViewContent imOneCardViewContent) {
        Integer numValueOf;
        if (imOneCardViewContent != null) {
            numValueOf = Integer.valueOf(imOneCardViewContent.getType());
        } else {
            numValueOf = null;
        }
        Boolean boolLJ = MessageConfManager.LJ(88, numValueOf);
        if (boolLJ != null) {
            return boolLJ.booleanValue();
        }
        return false;
    }
}

package X;

import com.bytedance.android.shopping.anchorv4.dto.QuestionnaireEntrance;

/* renamed from: X.0Cns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328730Cns {
    public static C326980Cl3 LIZ(QuestionnaireEntrance questionnaireEntrance) {
        if (questionnaireEntrance != null && questionnaireEntrance.getLynxUrl() != null && C337620D5h.LIZJ(questionnaireEntrance.getLynxUrl())) {
            return new C326980Cl3(questionnaireEntrance.getLynxUrl(), questionnaireEntrance.getHeight(), questionnaireEntrance.getWidth(), 8);
        }
        return null;
    }
}

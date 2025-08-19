package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.ImTextInvalidSettings;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707000uPf {
    public static final Set<Long> LIZ = new LinkedHashSet();

    public static boolean LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        boolean z = !msg.isSelf();
        int msgType = msg.getMsgType();
        if (msgType != 8) {
            if (msgType != 12) {
                if (msgType != 77) {
                    if (msgType != 168) {
                        if (!z) {
                            return true;
                        }
                        return false;
                    }
                } else {
                    if (!LIZ.contains(Long.valueOf(msg.getMsgId())) && !z && C1732790v5G.LJIIIIZZ(msg)) {
                        return true;
                    }
                    return false;
                }
            } else {
                if (C1707020uPh.LIZ()) {
                    if (!LIZ.contains(Long.valueOf(msg.getMsgId())) && !z && C1732790v5G.LJIIIIZZ(msg)) {
                        return true;
                    }
                    return false;
                }
                if (!z) {
                    return true;
                }
                return false;
            }
        }
        if (!LIZ.contains(Long.valueOf(msg.getMsgId())) && !z && C1732790v5G.LJIIIIZZ(msg)) {
            return true;
        }
        return false;
    }

    public static void LIZJ(Message message) {
        Integer numValueOf;
        if (message != null && (numValueOf = Integer.valueOf(message.getMsgType())) != null) {
            if (numValueOf.intValue() == 8) {
                LIZ.add(Long.valueOf(message.getMsgId()));
            } else {
                if ((numValueOf.intValue() != 77 && numValueOf.intValue() != 12) || !C1707020uPh.LIZ()) {
                    return;
                }
                LIZ.add(Long.valueOf(message.getMsgId()));
            }
        }
    }

    public static boolean LIZIZ(Message message, BaseContent baseContent, boolean z) {
        SystemContent extContent;
        SystemContent.ExamTemplete[] examTemplete;
        SystemContent.ExamTemplete examTemplete2;
        int examId;
        if (message != null) {
            if ((message.getMsgType() == 8 || message.getMsgType() == 77 || message.getMsgType() == 12) && !C1732790v5G.LJIIIIZZ(message)) {
                return false;
            }
            if (!z) {
                if ((baseContent != null || (baseContent = C576640Mcl.LIZ(message)) != null) && (extContent = baseContent.getExtContent()) != null && (examTemplete = extContent.getExamTemplete()) != null && (examTemplete2 = examTemplete[0]) != null) {
                    examId = examTemplete2.getExamId();
                } else {
                    examId = 0;
                }
                if (ImTextInvalidSettings.LIZ(examId)) {
                    return false;
                }
            }
            if (!C574620MYv.LIZJ(message, true) || Intrinsics.areEqual(message.getLocalExt().get("hades_force_hide"), ProfileManager.VERSION)) {
                return false;
            }
        }
        return true;
    }
}

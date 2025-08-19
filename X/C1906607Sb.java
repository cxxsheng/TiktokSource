package X;

import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;

/* renamed from: X.07Sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1906607Sb {
    public static boolean LIZLLL(C07SS c07ss) {
        if (!c07ss.isSelfSendFake() && !c07ss.LIZIZ()) {
            return false;
        }
        return true;
    }

    public static String LIZ(C07SS c07ss) {
        List<String> listLIZJ = c07ss.LIZJ();
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            return listLIZJ.toString();
        }
        return null;
    }

    public static boolean LIZJ(C07SS c07ss) {
        if (c07ss.getAgreeMsgId() != 0 && c07ss.getAgreeMsgId() != c07ss.getMessageId()) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(C07SS c07ss) {
        if (c07ss.LIZIZ()) {
            return "official";
        }
        if (c07ss.getMedal() != null) {
            return "medal";
        }
        ILandscapeAreaCommon landscapeAreaCommon = c07ss.getLandscapeAreaCommon();
        if (landscapeAreaCommon != null && landscapeAreaCommon.isStarMessage()) {
            return "star";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }
}

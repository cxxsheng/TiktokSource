package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MateApplyInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0McA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576270McA {
    public static String LIZ(String str, Boolean bool, ExternalRefInfo externalRefInfo) {
        String string;
        IMUser iMUserLJJ;
        MateApplyInfo mateApplyInfo;
        Long applyUid;
        String applyName = null;
        if (externalRefInfo != null && (mateApplyInfo = externalRefInfo.getMateApplyInfo()) != null && (applyUid = mateApplyInfo.getApplyUid()) != null) {
            string = applyUid.toString();
        } else {
            string = null;
            if (externalRefInfo != null) {
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = string;
            c0ff8.LIZ.LJ = "MateApply";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            if (iMUserLJJ == null && bool != null && !bool.booleanValue()) {
                return C1729700v0H.LJIILL(iMUserLJJ, true, "message_card.name", str);
            }
            return applyName;
        }
        MateApplyInfo mateApplyInfo2 = externalRefInfo.getMateApplyInfo();
        if (mateApplyInfo2 != null) {
            applyName = mateApplyInfo2.getApplyName();
        }
        C0FF8 c0ff82 = new C0FF8();
        c0ff82.LIZ.LIZ = string;
        c0ff82.LIZ.LJ = "MateApply";
        c0ff82.LIZIZ(UserRequestParam.Scene.CACHE);
        iMUserLJJ = IMUserRepository.LJJ(c0ff82.LIZ);
        return iMUserLJJ == null ? applyName : applyName;
    }
}

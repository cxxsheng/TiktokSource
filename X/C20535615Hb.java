package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.15Hb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20535615Hb {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static boolean LIZIZ(boolean z, SessionInfo sessionInfo, boolean z2) {
        IMUser singleChatFromUser;
        if (z) {
            return true;
        }
        if (sessionInfo == null || (singleChatFromUser = sessionInfo.getSingleChatFromUser()) == null || singleChatFromUser.getFollowStatus() != 2 || C15HX.LJ) {
            return false;
        }
        new C15HX();
        PushGuideManager.LIZ.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("message_detail_banner");
        if (pushGuideLJIIJ != null && pushGuideLJIIJ.LIZIZ("message_detail_banner")) {
            return true;
        }
        return false;
    }
}

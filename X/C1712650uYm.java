package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712650uYm {
    public static boolean LIZ(InputPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZ.isGroupChat() || params.LIZ.isThreadChat()) {
            return false;
        }
        if (params.LIZ.isAuthorSupporterChat() && (C1709030uSw.LIZ & 2) == 2) {
            return false;
        }
        long jLJ = C1754620veT.LJ(params.LIZ.getConversationId());
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(jLJ);
        c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(params.LIZ.getConversationId());
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "isDisableSendAudio";
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
        if (ConversationExtKt.LLJJJIL(iMUserLJJIFFI)) {
            return false;
        }
        if (iMUserLJJIFFI != null && (iMUserLJJIFFI.getFollowStatus() == 2 || C568800MCl.LJI(iMUserLJJIFFI))) {
            return false;
        }
        return true;
    }
}

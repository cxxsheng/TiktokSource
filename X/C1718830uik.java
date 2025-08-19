package X;

import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlExp;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0uik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718830uik {
    public static boolean LIZ() {
        if (!IMSendMsgWithNlExp.LIZ()) {
            return false;
        }
        if (IMSendMsgWithNlExp.LIZIZ()) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "switch is open return ", null);
            return false;
        }
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getSendMsgNlTipsHasShow()) {
            IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "has show", null);
            return false;
        }
        return true;
    }
}

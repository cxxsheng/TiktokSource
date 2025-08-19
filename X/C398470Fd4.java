package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398470Fd4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Context context, String str) {
        if (context == null) {
            return;
        }
        if (str == null || str.length() == 0) {
            str = context.getResources().getString(R.string.__res_0x7f113f1d);
        }
        C1745020vOz.LJIIIIZZ(context, str, 0, 12);
    }

    @JvmStatic
    public static final void LIZIZ(Context context, String str, Runnable runnable) {
        Conversation conversationLJII;
        if (str != null && str.length() != 0 && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null && conversationLJII.isMember() && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(str)) {
            runnable.run();
        } else {
            C1745020vOz.LIZIZ(context, R.string.__res_0x7f1145f0, 0, 12);
        }
    }

    @JvmStatic
    public static final CheckMsgInfo LIZJ(Context context, IMError iMError, boolean z) {
        String checkMsg;
        String statusMsg;
        if (context == null) {
            context = C1740710vI2.LIZJ();
        }
        Integer statusCode = null;
        if (iMError != null && (checkMsg = iMError.getCheckMsg()) != null && checkMsg.length() != 0) {
            CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, iMError.getCheckMsg());
            if (checkMsgInfo != null && (statusMsg = checkMsgInfo.getStatusMsg()) != null && statusMsg.length() != 0) {
                if (z) {
                    C1745020vOz.LIZJ(context, checkMsgInfo.getStatusMsg(), 12);
                }
                return checkMsgInfo;
            }
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            if (checkMsgInfo != null) {
                statusCode = checkMsgInfo.getStatusCode();
            }
            if (!iChatRoomServiceLIZIZ.LLILLIZIL(statusCode) && z) {
                Intrinsics.checkNotNullParameter(context, "context");
                C1745020vOz.LIZIZ(context, R.string.__res_0x7f114529, 0, 12);
                return checkMsgInfo;
            }
            IMLog.i("im", "not toast for RealName");
            return checkMsgInfo;
        }
        if (z) {
            Intrinsics.checkNotNullParameter(context, "context");
            C1745020vOz.LIZIZ(context, R.string.__res_0x7f114529, 0, 12);
        }
        return null;
    }
}

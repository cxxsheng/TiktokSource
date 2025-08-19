package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833180xhB {
    public static void LIZ(Conversation conversation, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversation));
        C1866710yZG.LJFF(type, c1849320y7D.builder());
    }

    public static void LIZIZ(Context context, IMError iMError) {
        String checkMsg;
        boolean z;
        String checkMsg2;
        if (context == null) {
            context = C1740710vI2.LIZJ();
        }
        Integer statusCode = null;
        if (iMError != null) {
            checkMsg = iMError.getCheckMsg();
        } else {
            checkMsg = null;
        }
        if (checkMsg != null && checkMsg.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114236, 0, 12);
            return;
        }
        if (iMError == null) {
            checkMsg2 = null;
        } else {
            try {
                checkMsg2 = iMError.getCheckMsg();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.de.edi32", "ssutoa", "java/lang/Exception", ProfileManager.VERSION);
                C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114236, 0, 12);
                return;
            }
        }
        CheckMsgInfo checkMsgInfo = (CheckMsgInfo) GsonUtil.LJ(CheckMsgInfo.class, checkMsg2);
        if (checkMsgInfo != null) {
            String statusMsg = checkMsgInfo.getStatusMsg();
            if (statusMsg != null && statusMsg.length() != 0) {
                C1745020vOz.LIZJ(context, checkMsgInfo.getStatusMsg(), 12);
                return;
            }
            statusCode = checkMsgInfo.getStatusCode();
        }
        if (CommonExtKt.LIZLLL(statusCode)) {
            IMLog.i("im", "not toast for RealName");
        } else {
            C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114236, 0, 12);
        }
    }
}

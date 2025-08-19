package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.SendMessageStatus;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.CheckMessage;
import com.ss.android.ugc.aweme.im.utils.report.SendMsgReportUtil;
import com.ss.android.ugc.aweme.im.utils.report.SendMsgResponse;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724690usC {
    @JvmStatic
    public static final C1724680usB LIZ(Map<String, String> localExt, CheckMessage checkMessage) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        int i3 = 0;
        if (checkMessage != null) {
            int i4 = checkMessage.status_code;
            i2 = checkMessage.raw_check_code;
            if (i4 != 0) {
                i3 = 1;
            }
            i = i3;
            i3 = i4;
        } else {
            i = 2;
            i2 = 0;
        }
        SendMsgResponse sendMsgResponse = SendMsgReportUtil.LIZ;
        int iLIZ = SendMsgReportUtil.LIZ(IMEnum.StatusCode.OK, localExt.get("s:err_code"));
        int iLIZ2 = SendMsgReportUtil.LIZ(-1, localExt.get("s:status_code"));
        SendMsgReportUtil.LIZ(SendMessageStatus.SEND_SUCCEED.getValue(), localExt.get("s:send_response_extra_code"));
        if (i3 == 0) {
            i3 = iLIZ;
        }
        return new C1724680usB(i3, i2, iLIZ, i, iLIZ2);
    }

    @JvmStatic
    public static final int LIZIZ(Message message, C1724680usB statusCodeCombine, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(statusCodeCombine, "statusCodeCombine");
        if (i != -3001 && (i2 = statusCodeCombine.LIZJ) != -1000) {
            if (i2 != IMEnum.StatusCode.OK) {
                return 3;
            }
            if (message.getMsgStatus() == 3) {
                return 2;
            }
            return statusCodeCombine.LIZIZ;
        }
        return 4;
    }
}

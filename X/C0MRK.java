package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ShareSingleNoSupportMsgConfigExperiment;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;

/* renamed from: X.0MRK, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MRK {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(IMContact iMContact) {
        if ((iMContact instanceof IMConversation) && LIZIZ(iMContact)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Message message, BaseContent baseContent) {
        int type;
        if (!CommonExtKt.LJJJLL(message) && !message.isRecalled() && !message.isDeleted() && !C1731290v2q.LJIIL(message)) {
            C2032607qz c2032607qz = ShareSingleNoSupportMsgConfigExperiment.LIZ;
            int msgType = message.getMsgType();
            if (baseContent != null) {
                type = baseContent.getType();
            } else {
                type = 0;
            }
            List<Integer> list = ((C2032607qz) ShareSingleNoSupportMsgConfigExperiment.LIZIZ.getValue()).LIZ().get(String.valueOf(msgType));
            if (list != null && (list.isEmpty() || list.contains(Integer.valueOf(type)))) {
                IMLog.i("isNoSupport exper not match ");
                return true;
            }
            if (!C539450Kyy.LIZLLL(message) && !(baseContent instanceof AudioContent)) {
                return false;
            }
            IMLog.i("isNoSupport is once");
            return true;
        }
        IMLog.i("isNoSupport not match ");
        return true;
    }
}

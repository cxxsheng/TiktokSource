package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImExternalThreadMessageBlockListSetting;
import com.ss.android.ugc.aweme.im.abtest.MessageTypeData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;

/* renamed from: X.0Lr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560060Lr7 implements InterfaceC1715900ue1 {
    @Override // X.InterfaceC1715900ue1
    public final boolean LIZ(Message message) {
        if (message == null) {
            return false;
        }
        if (message.isRecalled()) {
            IMLog2.LJIIJ(IMModuleTag.THREAD_INFO, "getRootConvExternalThreadMessageFilter isRecall", null);
            return false;
        }
        if (message.isDeleted()) {
            IMLog2.LJIIJ(IMModuleTag.THREAD_INFO, "getRootConvExternalThreadMessageFilter isDeleted", null);
            return false;
        }
        if (!message.isSuccessOrNormal()) {
            IMLog2.LJIIJ(IMModuleTag.THREAD_INFO, "getRootConvExternalThreadMessageFilter !isSuccessOrNormal", null);
            return false;
        }
        MessageTypeData[] messageTypeDataArr = ImExternalThreadMessageBlockListSetting.LIZ;
        MessageTypeData[] messageTypeDataArr2 = (MessageTypeData[]) ImExternalThreadMessageBlockListSetting.LIZIZ.getValue();
        int length = messageTypeDataArr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            MessageTypeData messageTypeData = messageTypeDataArr2[i];
            Integer messageType = messageTypeData.getMessageType();
            int msgType = message.getMsgType();
            if (messageType != null && messageType.intValue() == msgType) {
                List<Integer> aweType = messageTypeData.getAweType();
                if (aweType == null || aweType.isEmpty() || messageTypeData.getAweType().contains(Integer.valueOf(C1731290v2q.LIZJ(message)))) {
                    IMModuleTag iMModuleTag = IMModuleTag.THREAD_INFO;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getRootConvExternalThreadMessageFilter isDisableMessage msgType:");
                    sb.append(message.getMsgType());
                    sb.append(" aweType:");
                    sb.append(C1731290v2q.LIZJ(message));
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return false;
                }
            } else {
                i++;
            }
        }
        return true;
    }
}

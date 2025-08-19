package X;

import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.StepTaskUtil;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714780ucD extends C1714720uc7 {
    public final List<Message> LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final ReceiveMsgExtra LIZLLL;
    public final List<Message> LJ;

    public final boolean LIZ() {
        if (!Intrinsics.areEqual("MessageHandle.onLoadNewerFailed", this.LIZJ) && !Intrinsics.areEqual("MessageHandle.onLoadOlderFailed", this.LIZJ)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(int i) {
        long j;
        Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ);
        if (message != null) {
            android.os.Message message2 = StepTaskUtil.LIZ;
            List<Message> list = this.LIZ;
            int i2 = this.LIZIZ;
            ReceiveMsgExtra receiveMsgExtra = this.LIZLLL;
            android.os.Message message3 = StepTaskUtil.LIZ;
            message3.what = i;
            message3.arg1 = i2;
            message3.obj = list;
            if (receiveMsgExtra != null && message.getMsgType() == 7) {
                j = receiveMsgExtra.LIZIZ;
            } else {
                j = -1;
            }
            C1730040v0p.LIZ.getClass();
            C1715170ucq.LIZIZ.getClass();
            SDKManager.o.getIIMUtilService().getGetMsgThreadDispatchMonitor().g2(message3, j);
        }
    }

    public C1714780ucD(List<Message> updateMessagesList, int i, String from, ReceiveMsgExtra receiveMsgExtra, List<Message> originMessageList) {
        Intrinsics.checkNotNullParameter(updateMessagesList, "updateMessagesList");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(originMessageList, "originMessageList");
        this.LIZ = updateMessagesList;
        this.LIZIZ = i;
        this.LIZJ = from;
        this.LIZLLL = receiveMsgExtra;
        this.LJ = originMessageList;
    }
}

package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.setmanager.SetManagerContent;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupUserStatusType;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716580uf7 extends ViewModel implements InterfaceC1725570utc {
    @Override // X.InterfaceC1725570utc
    public final int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1725570utc
    public final boolean yC(C09DI params) {
        InfoOtherResponse infoOtherResponse;
        List<C1716590uf8> listLJLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        if ((params instanceof C1716270uec) && (infoOtherResponse = ((C1716270uec) params).LIZIZ) != null && (listLJLLL = infoOtherResponse.LJLLL()) != null) {
            Iterator<T> it = listLJLLL.iterator();
            while (it.hasNext()) {
                Integer numLIZ = ((C1716590uf8) it.next()).LIZ();
                int type = GroupUserStatusType.ShowAddManagerCardStatus.getType();
                if (numLIZ != null && numLIZ.intValue() == type) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1725570utc
    public final void Jx0(C09DI params, C09DG callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        c1743650vMmLIZIZ.LIZ.LIZIZ = params.LIZ.getConversationId();
        c1743650vMmLIZIZ.LJIIJ(new SetManagerContent());
        MessageTask messageTask = c1743650vMmLIZIZ.LIZ;
        messageTask.LJIIL = true;
        MessageSender.LIZIZ(messageTask);
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
        Intrinsics.checkNotNullExpressionValue(messageBuild, "build(...)");
        callback.onMessageCardCreated(messageBuild, this, true);
    }
}

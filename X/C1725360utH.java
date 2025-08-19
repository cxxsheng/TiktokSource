package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1725360utH implements InterfaceC1736300vAv<Message> {
    public final ListApi LIZ;
    public final ListLogicApi LIZIZ;

    @Override // X.InterfaceC1736300vAv
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC1736300vAv
    public boolean LIZIZ(List<? extends Message> messageList) {
        Intrinsics.checkNotNullParameter(messageList, "messageList");
        Iterator<T> it = messageList.iterator();
        while (it.hasNext()) {
            if (!LIZJ((Message) it.next())) {
                IMLog.i("SpecialResManager", "MixInScreenChecker !isMessageInScreen");
                return false;
            }
        }
        return true;
    }

    public final boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        int iFindFirstVisibleItemPositionInScreen = this.LIZ.findFirstVisibleItemPositionInScreen();
        int iFindLastVisibleItemPositionInScreen = this.LIZ.findLastVisibleItemPositionInScreen();
        int sizeInAdapter = this.LIZIZ.getSizeInAdapter();
        int messagePositionInAdapter = this.LIZIZ.getMessagePositionInAdapter(message);
        if (messagePositionInAdapter >= (sizeInAdapter - iFindLastVisibleItemPositionInScreen) - 1 && messagePositionInAdapter <= (sizeInAdapter - iFindFirstVisibleItemPositionInScreen) - 1) {
            return true;
        }
        return false;
    }

    public C1725360utH(ListApi listApi, ListLogicApi logicApi) {
        Intrinsics.checkNotNullParameter(listApi, "listApi");
        Intrinsics.checkNotNullParameter(logicApi, "logicApi");
        this.LIZ = listApi;
        this.LIZIZ = logicApi;
    }
}

package X;

import Y.ACallableS399S0100000_12;
import bolts.Task;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532210KnI implements IMessageObserver {
    public static final C532210KnI a = new C532210KnI();

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on get msg ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (ImPushGuideUnificationSetting.LIZ().LJ() == 1) {
            Task.callInBackground(new ACallableS399S0100000_12(list, (List<? extends MediaModel>) 28));
        }
    }
}

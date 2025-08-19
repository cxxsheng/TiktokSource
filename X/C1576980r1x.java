package X;

import com.bytedance.android.live.base.model.data.activityemoji.ActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.EffectiveActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.base.model.message.IActivityEmojiGroupsMessage;
import com.bytedance.android.live.base.model.message.IActivityEmojiGroupsMessageKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0r1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576980r1x implements InterfaceC1576970r1w, OnMessageListener {
    public final IMessageManager a;
    public IActivityEmojiGroupsMessage b;
    public IActivityEmoji c;

    @Override // X.InterfaceC1576970r1w
    public final IActivityEmoji LIZIZ() {
        IActivityEmoji iActivityEmoji = this.c;
        this.c = null;
        return iActivityEmoji;
    }

    @Override // X.InterfaceC1576970r1w
    public final EffectiveActivityEmojiGroup LIZ() {
        IMessageManager iMessageManager;
        IActivityEmojiGroupsMessage iActivityEmojiGroupsMessage = this.b;
        if (iActivityEmojiGroupsMessage == null && ((iMessageManager = this.a) == null || (iActivityEmojiGroupsMessage = (IActivityEmojiGroupsMessage) C1DFJ.LIZ(iMessageManager, "WebcastActivityEmojiGroupsMessage")) == null)) {
            return null;
        }
        return IActivityEmojiGroupsMessageKt.selectUseActivityEmojiGroup(iActivityEmojiGroupsMessage);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && (iMessage instanceof IActivityEmojiGroupsMessage)) {
            this.b = (IActivityEmojiGroupsMessage) iMessage;
        }
    }

    public C1576980r1x(IMessageManager iMessageManager) {
        IActivityEmojiGroupsMessage iActivityEmojiGroupsMessage;
        this.a = iMessageManager;
        if (iMessageManager != null) {
            iActivityEmojiGroupsMessage = (IActivityEmojiGroupsMessage) C1DFJ.LIZ(iMessageManager, "WebcastActivityEmojiGroupsMessage");
        } else {
            iActivityEmojiGroupsMessage = null;
        }
        this.b = iActivityEmojiGroupsMessage;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastActivityEmojiGroupsMessage", this);
        }
    }

    @Override // X.InterfaceC1576970r1w
    public final void inputActivityEmoji(long j, String str, Map<String, String> map) {
        ActivityEmojiGroup emojiGroup;
        List<IActivityEmoji> activityEmojiList;
        EffectiveActivityEmojiGroup effectiveActivityEmojiGroupLIZ = LIZ();
        Object obj = null;
        if (effectiveActivityEmojiGroupLIZ != null && (emojiGroup = effectiveActivityEmojiGroupLIZ.getEmojiGroup()) != null && (activityEmojiList = emojiGroup.getActivityEmojiList()) != null) {
            Iterator<T> it = activityEmojiList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((IActivityEmoji) next).getId() == j) {
                    obj = next;
                    break;
                }
            }
            IActivityEmoji iActivityEmoji = (IActivityEmoji) obj;
            if (iActivityEmoji != null) {
                this.c = iActivityEmoji;
                RxBus rxBusLIZJ = RxBus.LIZJ();
                C1575390qzO c1575390qzO = new C1575390qzO();
                c1575390qzO.LJIIJJI = OpenInputSource.InputActivityEmojiEvent;
                if (str != null) {
                    c1575390qzO.LJFF = str;
                }
                rxBusLIZJ.LIZ(c1575390qzO);
                return;
            }
        }
        ToastUtil.centerToast("活动已结束，该表情不可用");
    }
}

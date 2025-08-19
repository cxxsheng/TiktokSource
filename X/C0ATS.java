package X;

import com.bytedance.android.live.base.model.message.ILinkMicReviewMessage;
import com.bytedance.android.live.base.model.message.ILinkmicReviewNormalPaidDescContent;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0ATS, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ATS extends WidgetPresenter<C0ATT> implements OnMessageListener {
    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0ATT c0att) {
        super.attachView((C0ATS) c0att);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_REVIEW.getKey(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        ILinkmicReviewNormalPaidDescContent normalPaidDescContent;
        if (iMessage instanceof ILinkMicReviewMessage) {
            ILinkMicReviewMessage iLinkMicReviewMessage = (ILinkMicReviewMessage) iMessage;
            if (iLinkMicReviewMessage.getMsgType() == ILinkMicReviewMessage.Companion.getTypeReview_NormalPaidLinkmicDesc() && (normalPaidDescContent = iLinkMicReviewMessage.getNormalPaidDescContent()) != null) {
                ToastUtil.centerToast(normalPaidDescContent.getToast());
            }
        }
    }
}

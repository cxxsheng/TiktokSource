package X;

import Y.AConsumerS94S0100000_6;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.model.message.ILinkmicEnlargeGuestMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0CBH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBH extends WidgetPresenter<C0CCS> implements OnMessageListener {
    public int c;
    public final IRoom d;
    public final C0C62 f;
    public final C0C8G g;
    public boolean e = true;
    public final CompositeDisposable h = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        this.h.dispose();
        super.detachView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0CCS c0ccs) {
        super.attachView((C0CBH) c0ccs);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINKER.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getWsMethod(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C0C62 c0c62LJFF;
        if (getViewInterface() == 0) {
            return;
        }
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
            if (iLinkMicGuideMessageBridge.getGuidelineType() == 0) {
                if (!this.e) {
                    ALogger.e("voice_chat", "intercept guide since message too often");
                    return;
                }
                C0C62 c0c62 = this.f;
                if (c0c62 != null && c0c62.Ka().getValue().booleanValue()) {
                    ALogger.e("voice_chat", "intercept guide since in ktv mode");
                    return;
                } else {
                    if (((C0CCS) getViewInterface()).wd(iLinkMicGuideMessageBridge.getAudienceLimit(), iLinkMicGuideMessageBridge.getAnchorGuideInfo())) {
                        this.e = false;
                        ((InterfaceC918970Zue) Observable.timer(C0Q6X.LIZ().LIZIZ, TimeUnit.SECONDS).as(autoDispose())).LIZ(new AConsumerS94S0100000_6(this, 286));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            int type = (int) iLinkerMessageBridge.getType();
            if (type != 70) {
                switch (type) {
                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                        ((C0CCS) getViewInterface()).wf(iLinkerMessageBridge);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                        ((C0CCS) getViewInterface()).N3(iLinkerMessageBridge);
                        break;
                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                        ((C0CCS) getViewInterface()).up(iLinkerMessageBridge);
                        break;
                }
                return;
            }
            ((C0CCS) getViewInterface()).yh(iLinkerMessageBridge);
            return;
        }
        if (!(iMessage instanceof ILinkmicEnlargeGuestMessage)) {
            return;
        }
        ILinkmicEnlargeGuestMessage iLinkmicEnlargeGuestMessage = (ILinkmicEnlargeGuestMessage) iMessage;
        if (iLinkmicEnlargeGuestMessage.getTurn_on_content() != null) {
            this.c = iLinkmicEnlargeGuestMessage.getTurn_on_content().getSource();
            C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
            if (c0c62LJFF2 != null) {
                c0c62LJFF2.LJIJ().getValue().Zk1(13);
            }
        }
        if (iLinkmicEnlargeGuestMessage.getTurn_off_content() == null || (c0c62LJFF = C309360Bxj.LJFF()) == null) {
            return;
        }
        c0c62LJFF.LJIJ().getValue().cl1(13);
    }

    public C0CBH(IRoom iRoom, C0C62 c0c62, C0C8G c0c8g) {
        this.d = iRoom;
        this.f = c0c62;
        this.g = c0c8g;
        c0c62.LJJ().getValue().LJJIIJ().subscribe(new AConsumerS94S0100000_6(this, 287));
    }
}

package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.VoiceLiveThemeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0CBF, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBF extends WidgetPresenter<C0CD3> implements OnMessageListener {
    public final IRoom c;
    public final DataCenter e;
    public final C0C62 f;
    public final C0C8G g;
    public boolean d = true;
    public final CompositeDisposable h = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        this.h.dispose();
        super.detachView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0CD3 c0cd3) {
        super.attachView((C0CBF) c0cd3);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.LINK_MIC_ENLARGE_GUEST_MESSAGE.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.VOICE_LIVE_THEME_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (getViewInterface() == 0) {
            return;
        }
        if (iMessage instanceof LinkMicGuideMessage) {
            LinkMicGuideMessage linkMicGuideMessage = (LinkMicGuideMessage) iMessage;
            if (linkMicGuideMessage.guidelineType == 0) {
                if (!this.d) {
                    ALogger.e("voice_chat", "intercept guide since message too often");
                    return;
                }
                C0C62 c0c62 = this.f;
                if (c0c62 != null && c0c62.Ka().getValue().booleanValue()) {
                    ALogger.e("voice_chat", "intercept guide since in ktv mode");
                    return;
                } else {
                    if (((C0CD3) getViewInterface()).LLILLL(linkMicGuideMessage.audienceLimit, linkMicGuideMessage.anchorGuideInfo)) {
                        this.d = false;
                        ((InterfaceC918970Zue) Observable.timer(C0Q6X.LIZ().LIZIZ, TimeUnit.SECONDS).as(autoDispose())).LIZ(new AConsumerS94S0100000_6(this, 383));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (iMessage instanceof VoiceLiveThemeMessage) {
            VoiceLiveThemeMessage voiceLiveThemeMessage = (VoiceLiveThemeMessage) iMessage;
            VoiceLiveTheme voiceLiveTheme = voiceLiveThemeMessage.voiceLiveTheme;
            if (voiceLiveTheme != null && voiceLiveTheme.isRealTimeChorusTheme() && C0Q6X.LJIIL()) {
                voiceLiveThemeMessage.bgType = 100;
                voiceLiveThemeMessage.voiceLiveTheme.bgType = 100;
            }
            if (voiceLiveThemeMessage.voiceLiveTheme != null && voiceLiveThemeMessage.bgType == 100) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IM, type:");
                sb.append(voiceLiveThemeMessage.bgType);
                sb.append(",theme:");
                sb.append(voiceLiveThemeMessage.voiceLiveTheme);
                ALogger.i("RealTimeChorusAnchorPresenter", StringBuilderCache.release(sb));
                C0Q7B themeManager = ((IInteractService) ServiceManager.getService(IInteractService.class)).getThemeManager(true);
                if (themeManager != null) {
                    themeManager.LIZJ(voiceLiveThemeMessage.voiceLiveTheme, voiceLiveThemeMessage.bgType);
                }
            }
        }
    }

    public C0CBF(IRoom iRoom, DataCenter dataCenter, C0C62 c0c62, C0C8G c0c8g) {
        this.c = iRoom;
        this.e = dataCenter;
        this.f = c0c62;
        this.g = c0c8g;
        c0c62.LJJ().getValue().LJJIIJ().subscribe(new AConsumerS94S0100000_6(this, 384));
    }
}

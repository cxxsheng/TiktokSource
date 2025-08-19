package X;

import com.bytedance.android.live.base.model.message.IControlMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.message.model.IVoiceLiveThemeMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0QAU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAU extends WidgetPresenter<C0QAW> implements OnMessageListener {
    public IRoom c;
    public boolean d;
    public boolean e;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C0QAW c0qaw) {
        boolean z;
        super.attachView((C0QAU) c0qaw);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.VOICE_LIVE_THEME_MESSAGE.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.CONTROL.getIntType(), this);
        }
        this.c = (IRoom) this.mDataCenter.get("data_room");
        this.d = ((Boolean) this.mDataCenter.get("data_is_anchor")).booleanValue();
        if (this.c.getBackground() == null) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (this.e && (iMessage instanceof IVoiceLiveThemeMessage)) {
            IVoiceLiveThemeMessage iVoiceLiveThemeMessage = (IVoiceLiveThemeMessage) iMessage;
            if (iVoiceLiveThemeMessage.getVoiceLiveTheme() != null && iVoiceLiveThemeMessage.getVoiceLiveTheme().isRealTimeChorusTheme() && C0Q6X.LJIIL()) {
                iVoiceLiveThemeMessage.setBgType(100);
                iVoiceLiveThemeMessage.getVoiceLiveTheme().setBgType(100);
            }
            if (getViewInterface() == 0) {
                return;
            }
            IVoiceLiveTheme voiceLiveTheme = iVoiceLiveThemeMessage.getVoiceLiveTheme();
            if (iVoiceLiveThemeMessage.getBgType() == 1) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("themeMessage reviewPassed=");
            sb.append(iVoiceLiveThemeMessage.isReviewPassed());
            sb.append(" theme=");
            sb.append(voiceLiveTheme);
            ALogger.i("[VideoTalk]RadioViewPresenter", StringBuilderCache.release(sb));
            if (this.d) {
                if (iVoiceLiveThemeMessage.getToastText() != null && !iVoiceLiveThemeMessage.getToastText().isEmpty()) {
                    ToastUtil.centerToast(iVoiceLiveThemeMessage.getToastText());
                }
                ((C0QAW) getViewInterface()).Gq(voiceLiveTheme);
                return;
            }
            if (voiceLiveTheme != null) {
                if (IVoiceLiveThemeKt.isValid(voiceLiveTheme)) {
                    ((C0QAW) getViewInterface()).mc0(voiceLiveTheme);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(voiceLiveTheme);
                sb2.append(" is invalid");
                ALogger.i("VoiceLiveTheme", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (iMessage instanceof IControlMessage) {
            long action = ((IControlMessage) iMessage).getAction();
            if ((action == 3 || action == 4) && getViewInterface() != 0) {
                ((C0QAW) getViewInterface()).onLiveEnd();
            }
        }
    }
}

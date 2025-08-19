package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* renamed from: X.06N0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06N0 extends WidgetPresenter<C06N1> implements OnMessageListener, InterfaceC1546505um, WeakHandler.IHandler {
    public final WeakHandler c;
    public C2488309iI d;

    public C06N0() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "RecommendDialogPresenter_<init>_mHandler");
        this.c = weakHandler;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(C06N1 c06n1) {
        super.attachView((C06N0) c06n1);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.RECOMMEND_USER_MESSAGE.getIntType(), this);
        }
        PlatformMessageHelper platformMessageHelper = PlatformMessageHelper.INSTANCE;
        if (platformMessageHelper != null) {
            platformMessageHelper.addMessageCallback(this);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && 1000 == message.what) {
            PlatformMessageHelper.INSTANCE.add(this.d);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (getViewInterface() != 0 && iMessage != null && (iMessage instanceof C2488309iI)) {
            C2488309iI c2488309iI = (C2488309iI) iMessage;
            this.d = c2488309iI;
            int i = (int) c2488309iI.i;
            if (i < 0) {
                i = 20;
            }
            this.c.sendEmptyMessageDelayed(1000, TimeUnit.SECONDS.toMillis(new Random().nextInt(i)));
        }
    }

    @Override // X.InterfaceC1546505um
    public final void onPlatformMessage(AbstractC1602990rhu abstractC1602990rhu) {
        if (getViewInterface() != 0 && abstractC1602990rhu != null) {
            if (abstractC1602990rhu instanceof C09Z1) {
                ((C06N1) getViewInterface()).yb0((C09Z1) abstractC1602990rhu);
            }
            if (abstractC1602990rhu instanceof C2488309iI) {
                ((C06N1) getViewInterface()).pI((C2488309iI) abstractC1602990rhu);
            }
        }
    }
}

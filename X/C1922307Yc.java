package X;

import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AObjectS296S0100000_3;
import com.bytedance.android.live.base.model.message.IActivityInteractiveMessage;
import com.bytedance.android.livesdk.LIVE_PLAYER_SEI_JSON_OPTIMIZE;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.07Yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1922307Yc extends WidgetPresenter<InterfaceC1922107Ya> implements OnMessageListener {
    public String c = "";
    public final CompositeDisposable d = new CompositeDisposable();
    public final Boolean e = LIVE_PLAYER_SEI_JSON_OPTIMIZE.INSTANCE.getValue();
    public final AObjectS143S0100000_3 f = new AObjectS143S0100000_3(this, 120);
    public IRoomEventHub g;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public void detachView() {
        super.detachView();
        this.d.clear();
        IRoomEventHub iRoomEventHub = this.g;
        if (iRoomEventHub != null) {
            iRoomEventHub.getSeiUpdate().removeObserver(this.f);
        }
        this.g = null;
    }

    public final void LJJJJLI(boolean z) {
        this.c = "";
        if (getViewInterface() != 0 && z) {
            ((InterfaceC1922107Ya) getViewInterface()).k11(TimeUtil.LIZJ() / 1000);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        if (getViewInterface() != 0 && (iMessage instanceof IActivityInteractiveMessage)) {
            C1636640saB.LIZ("receive activity interactive message");
            ((InterfaceC1922107Ya) getViewInterface()).H30((IActivityInteractiveMessage) iMessage);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public void attachView(InterfaceC1922107Ya interfaceC1922107Ya) {
        super.attachView((C1922307Yc) interfaceC1922107Ya);
        AnonymousClass0701.LJIIIIZZ().LJFF(new AObjectS296S0100000_3(this, 9));
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(C1712206gP.LIZ(VSMessageType.INSTANCE.getACTIVITY_INTERACTIVE_MESSAGE()), this);
        }
        IRoomEventHub iRoomEventHub = this.g;
        if (iRoomEventHub != null) {
            iRoomEventHub.getSeiUpdate().observeForever(this.f);
        }
        this.d.add(Observable.interval(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 515), new AConsumerS91S0100000_3(this, 517)));
    }
}

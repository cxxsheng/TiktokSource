package X;

import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS3S1200100_6;
import kotlin.jvm.internal.ALambdaS4S1101100_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBJ implements OnMessageListener {
    public final IMessageManager a;
    public final C0CCU b;
    public final IRoom c;
    public boolean d;
    public boolean e;
    public final CompositeDisposable f = new CompositeDisposable();

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C0CCU c0ccu;
        C0CCU c0ccu2;
        C0CCU c0ccu3;
        C0CCU c0ccu4;
        if (iMessage instanceof ILinkMicMessageBridge) {
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            int type = (int) ((C0C9G) iMessage).getType();
            if (type != 10) {
                if (type != 11) {
                    if (type == 16) {
                        Intrinsics.checkNotNull(currentUserIdStr);
                        if (((ILinkMicMessageBridge) iMessage).isToUser(currentUserIdStr) && (c0ccu4 = this.b) != null) {
                            c0ccu4.LJIL(3);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) iMessage;
                Intrinsics.checkNotNull(currentUserIdStr);
                if (!iLinkMicMessageBridge.isToUser(currentUserIdStr) || iLinkMicMessageBridge.isFromUser(currentUserIdStr) || (c0ccu3 = this.b) == null) {
                    return;
                }
                c0ccu3.LJIL(0);
                return;
            }
            ILinkMicMessageBridge iLinkMicMessageBridge2 = (ILinkMicMessageBridge) iMessage;
            Intrinsics.checkNotNull(currentUserIdStr);
            if (!iLinkMicMessageBridge2.isToUser(currentUserIdStr) || iLinkMicMessageBridge2.isFromUser(currentUserIdStr)) {
                return;
            }
            String toUserId = iLinkMicMessageBridge2.getToUserId();
            toUserId.toString();
            LinkSecurityManager.LIZIZ(toUserId, iLinkMicMessageBridge2.getAckMessage(), LinkSecurityManager.AckFromSource.TALK_ROOM_SILENCE_MESSAGE);
            C0CKL.LJIILIIL(C0CKL.LJFF);
            C0CCU c0ccu5 = this.b;
            if (c0ccu5 == null) {
                return;
            }
            c0ccu5.LJIL(2);
            return;
        }
        if (iMessage instanceof IControlMessageBridge) {
            if (((IControlMessageBridge) iMessage).getAction() != 3 || (c0ccu2 = this.b) == null) {
                return;
            }
            c0ccu2.I0();
            return;
        }
        if (!(iMessage instanceof ILinkerMessageBridge)) {
            return;
        }
        ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
        if (iLinkerMessageBridge.getMUpdateUser() == null || !iLinkerMessageBridge.getMUpdateUser().isSilenceStatusUpdate() || 12 != iLinkerMessageBridge.getMType() || 4 != iLinkerMessageBridge.getMUpdateUser().getSilenceStatus() || !Intrinsics.areEqual(iLinkerMessageBridge.getMUpdateUser().getToUserIdString(), C309430Bxq.LJJJJZI()) || (c0ccu = this.b) == null) {
            return;
        }
        c0ccu.LJIL(4);
    }

    public static void LIZIZ(C0CBJ c0cbj, String toUserId) {
        long id;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (!c0cbj.e) {
            c0cbj.e = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            InteractLinkFullLinkMonitor.LJJLIIIJJIZ(toUserId);
            CompositeDisposable compositeDisposable = c0cbj.f;
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoom = c0cbj.c;
            if (iRoom != null) {
                id = iRoom.getId();
            } else {
                id = 0;
            }
            compositeDisposable.add(linkApi.unSilence(id, toUserId, toUserId).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(53), 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(toUserId, c0cbj, jCurrentTimeMillis, (C0CB2) null, 0), 59), new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(toUserId, c0cbj, jCurrentTimeMillis, (C0CB2) null, 1), 59)));
        }
    }

    public final void LIZ(int i, String toUserId) {
        long id;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (this.d) {
            return;
        }
        this.d = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJJIZL(toUserId);
        CompositeDisposable compositeDisposable = this.f;
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom iRoom = this.c;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        compositeDisposable.add(linkApi.silence(id, toUserId, toUserId, 1).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(52), 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(toUserId, 1, this, jCurrentTimeMillis, 0), 59), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1101100_6(toUserId, 1, this, jCurrentTimeMillis, 1), 59)));
    }

    public C0CBJ(IRoom iRoom, C0CCU c0ccu, IMessageManager iMessageManager) {
        this.a = iMessageManager;
        this.b = c0ccu;
        this.c = iRoom;
    }
}

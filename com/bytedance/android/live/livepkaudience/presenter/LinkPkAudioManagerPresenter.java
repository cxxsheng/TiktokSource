package com.bytedance.android.live.livepkaudience.presenter;

import X.C06GX;
import X.C0CMZ;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C316590CMk;
import X.C316600CMl;
import X.InterfaceC1448940nhR;
import X.InterfaceC316610CMm;
import X.InterfaceC316670CMs;
import X.InterfaceC316810CNg;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.livepkaudience.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS14S1101000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkPkAudioManagerPresenter extends C06GX<InterfaceC316810CNg> implements OnMessageListener {
    public final DataCenter b;
    public IMessageManager c;
    public final CompositeDisposable d = new CompositeDisposable();
    public boolean e;
    public boolean f;
    public final String g;

    @Override // X.C06GX
    public final void detachView() {
        this.d.clear();
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        super.detachView();
    }

    @Override // X.C06GX
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC316810CNg interfaceC316810CNg) {
        super.attachView(interfaceC316810CNg);
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            this.c = (IMessageManager) dataCenter.get("data_message_manager");
        }
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), this);
        }
    }

    public final void LJJJJLL(String toUserId) {
        long id;
        Room room;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (this.f) {
            return;
        }
        this.f = true;
        CompositeDisposable compositeDisposable = this.d;
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) new Room())) != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        toUserId.toString();
        compositeDisposable.add(linkApi.unSilence(id, toUserId, toUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, toUserId, 16), 237), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, toUserId, 17), 237)));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        InterfaceC316810CNg viewInterface;
        InterfaceC316810CNg viewInterface2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (getViewInterface() != null && (message instanceof LinkMicMessage)) {
            LinkMicMessage linkMicMessage = (LinkMicMessage) message;
            int type = (int) linkMicMessage.getType();
            if (type != 10) {
                if (type != 11) {
                    if (type == 16 && Intrinsics.areEqual(linkMicMessage.getToUserIdStr(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) && (viewInterface2 = getViewInterface()) != null) {
                        viewInterface2.LJIL(3);
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(linkMicMessage.getToUserIdStr(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) || Intrinsics.areEqual(linkMicMessage.getFromUserIdStr(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) || (viewInterface = getViewInterface()) == null) {
                    return;
                }
                viewInterface.LJIL(0);
                return;
            }
            if (!Intrinsics.areEqual(linkMicMessage.getToUserIdStr(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) || Intrinsics.areEqual(linkMicMessage.getFromUserIdStr(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr())) {
                return;
            }
            C0CMZ c0cmz = C0CMZ.LIZJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC1448940nhR.LIZ.getClass();
            C1448910nhO callback = C1448920nhP.LIZIZ;
            C1451820nm5 config = C1451820nm5.LIZLLL;
            c0cmz.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(config, "config");
            c0cmz.LIZLLL("mute_by_other", linkedHashMap, callback, config);
            InterfaceC316810CNg viewInterface3 = getViewInterface();
            if (viewInterface3 != null) {
                viewInterface3.LJIL(2);
            }
            String toUserIdStr = linkMicMessage.getToUserIdStr();
            Intrinsics.checkNotNullExpressionValue(toUserIdStr, "getToUserIdStr(...)");
            LinkSecurityManager.LIZIZ(toUserIdStr, linkMicMessage.ackMessage, LinkSecurityManager.AckFromSource.PK_WITH_AUDIENCE_SILENCE_MESSAGE);
        }
    }

    public LinkPkAudioManagerPresenter(boolean z, DataCenter dataCenter) {
        this.b = dataCenter;
        if (z) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null) {
                interfaceC316670CMsLIZ.getLinkUserCenter();
            }
        } else {
            InterfaceC316610CMm.t2.getClass();
            InterfaceC316610CMm interfaceC316610CMmLIZ = C316600CMl.LIZ();
            if (interfaceC316610CMmLIZ != null) {
                interfaceC316610CMmLIZ.getLinkUserCenter();
            }
        }
        this.g = "LinkPkAudioManagerPresenter";
    }

    public final void LJJJJLI(int i, String toUserId) {
        long id;
        Room room;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (this.e) {
            return;
        }
        this.e = true;
        CompositeDisposable compositeDisposable = this.d;
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) new Room())) != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        compositeDisposable.add(linkApi.silence(id, toUserId, toUserId, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S1101000_6(toUserId, i, this, 2), 237), new AConsumerS94S0100000_6((Function1) new ALambdaS132S1100000_6(this, toUserId, 15), 237)));
    }
}

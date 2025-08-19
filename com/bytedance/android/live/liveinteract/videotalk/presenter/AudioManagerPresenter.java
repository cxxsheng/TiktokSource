package com.bytedance.android.live.liveinteract.videotalk.presenter;

import X.C06GX;
import X.C0C58;
import X.C0C9G;
import X.C0CB2;
import X.C0CKL;
import X.C309430Bxq;
import X.C312800C7v;
import X.C313420CAf;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC313470CAk;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS1S1201100_6;
import kotlin.jvm.internal.ALambdaS3S1200100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class AudioManagerPresenter extends C06GX<InterfaceC313470CAk> implements OnMessageListener {
    public final IRoom b;
    public final boolean c;
    public final DataCenter d;
    public IMessageManager e;
    public final CompositeDisposable f;
    public boolean g;
    public boolean h;
    public final LinkUserInfoCenterV2 i;
    public boolean j;
    public final String k;

    @Override // X.C06GX
    public final void detachView() {
        this.f.clear();
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        super.detachView();
    }

    public final int LJJJJLL() {
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.i;
        if (linkUserInfoCenterV2 != null) {
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS = linkUserInfoCenterV2.S(currentUserIdStr, C0C58.LJIIL().LJFF);
            if (iLinkPlayerInfoBridgeS != null) {
                return iLinkPlayerInfoBridgeS.getSilenceStatus();
            }
            return -1;
        }
        return -1;
    }

    public final void LJJJJZ() throws JSONException {
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJJIZL(strLJJJJZI);
        this.f.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).silence(this.b.getId(), KtExtFunsKt.parseLong(strLJJJJZI), strLJJJJZI, 0, true).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(124), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(strLJJJJZI, jCurrentTimeMillis, this, 20), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, strLJJJJZI, jCurrentTimeMillis, 21), BuildConfig.VERSION_CODE)));
    }

    @Override // X.C06GX
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC313470CAk interfaceC313470CAk) {
        super.attachView(interfaceC313470CAk);
        DataCenter dataCenter = this.d;
        if (dataCenter != null) {
            this.e = (IMessageManager) dataCenter.get("data_message_manager");
        }
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.e;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.CONTROL.getKey(), this);
        }
        IMessageManager iMessageManager3 = this.e;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINKER.getKey(), this);
        }
    }

    public final boolean LJJJJLI(boolean z) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = this.i;
        if (linkUserInfoCenterV2 != null) {
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            iLinkPlayerInfoBridgeS = linkUserInfoCenterV2.S(currentUserIdStr, C0C58.LJIIL().LJFF);
        } else {
            iLinkPlayerInfoBridgeS = null;
        }
        if (!this.c && z) {
            if (iLinkPlayerInfoBridgeS != null && iLinkPlayerInfoBridgeS.getSilenceStatus() != 2) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        InterfaceC313470CAk viewInterface;
        InterfaceC313470CAk viewInterface2;
        InterfaceC313470CAk viewInterface3;
        InterfaceC313470CAk viewInterface4;
        Intrinsics.checkNotNullParameter(message, "message");
        if (getViewInterface() == null) {
            return;
        }
        if (message instanceof ILinkMicMessageBridge) {
            int type = (int) ((C0C9G) message).getType();
            if (type != 1) {
                if (type != 16) {
                    if (type != 10) {
                        if (type == 11) {
                            ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) message;
                            String toUserId = iLinkMicMessageBridge.getToUserId();
                            toUserId.toString();
                            if (Intrinsics.areEqual(toUserId, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) && !Intrinsics.areEqual(iLinkMicMessageBridge.getFromUserIdStr(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) && (viewInterface4 = getViewInterface()) != null) {
                                viewInterface4.LJIL(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ILinkMicMessageBridge iLinkMicMessageBridge2 = (ILinkMicMessageBridge) message;
                    String toUserId2 = iLinkMicMessageBridge2.getToUserId();
                    toUserId2.toString();
                    if (!Intrinsics.areEqual(toUserId2, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) || Intrinsics.areEqual(iLinkMicMessageBridge2.getFromUserIdStr(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                        return;
                    }
                    LinkSecurityManager.LIZIZ(iLinkMicMessageBridge2.getToUserId(), iLinkMicMessageBridge2.getAckMessage(), LinkSecurityManager.AckFromSource.TALK_ROOM_SILENCE_MESSAGE);
                    C0CKL.LJIILIIL(C0CKL.LJFF);
                    InterfaceC313470CAk viewInterface5 = getViewInterface();
                    if (viewInterface5 == null) {
                        return;
                    }
                    viewInterface5.LJIL(2);
                    return;
                }
                String toUserId3 = ((ILinkMicMessageBridge) message).getToUserId();
                toUserId3.toString();
                if (!Intrinsics.areEqual(toUserId3, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) || (viewInterface3 = getViewInterface()) == null) {
                    return;
                }
                viewInterface3.LJIL(3);
                return;
            }
            InterfaceC313470CAk viewInterface6 = getViewInterface();
            if (viewInterface6 == null) {
                return;
            }
            viewInterface6.Kt();
            return;
        }
        if (message instanceof IControlMessageBridge) {
            if (((IControlMessageBridge) message).getAction() != 3 || (viewInterface2 = getViewInterface()) == null) {
                return;
            }
            viewInterface2.I0();
            return;
        }
        if (!(message instanceof ILinkerMessageBridge)) {
            return;
        }
        ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) message;
        if (iLinkerMessageBridge.getMUpdateUser() == null || !iLinkerMessageBridge.getMUpdateUser().isSilenceStatusUpdate() || 12 != iLinkerMessageBridge.getMType() || 4 != iLinkerMessageBridge.getMUpdateUser().getSilenceStatus() || !Intrinsics.areEqual(iLinkerMessageBridge.getMUpdateUser().getToUserIdString(), C309430Bxq.LJJJJZI()) || (viewInterface = getViewInterface()) == null) {
            return;
        }
        viewInterface.LJIL(4);
    }

    public AudioManagerPresenter(DataCenter dataCenter, IRoom mRoom, boolean z) {
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        this.b = mRoom;
        this.c = z;
        this.d = dataCenter;
        this.f = new CompositeDisposable();
        if (z) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            linkUserInfoCenterV2 = (LinkUserInfoCenterV2) (interfaceC309910BycLIZ != null ? interfaceC309910BycLIZ.getLinkUserInfoCenter() : null);
        } else {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            linkUserInfoCenterV2 = (LinkUserInfoCenterV2) (interfaceC309940ByfLIZ != null ? interfaceC309940ByfLIZ.getLinkUserInfoCenter() : null);
        }
        this.i = linkUserInfoCenterV2;
        this.k = "AudioManagerPresenter";
    }

    public final void LJJJLIIL(String toUserId, boolean z, C0CB2 c0cb2) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (this.h) {
            return;
        }
        this.h = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJLIIIJJIZ(toUserId);
        this.f.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilence(this.b.getId(), KtExtFunsKt.parseLong(toUserId), toUserId, z).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(126), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(this, toUserId, jCurrentTimeMillis, c0cb2, 7), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(this, toUserId, jCurrentTimeMillis, c0cb2, 8), BuildConfig.VERSION_CODE)));
    }

    public final void LJJJJZI(String toUserId, int i, C0CB2 c0cb2) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (this.g) {
            return;
        }
        this.g = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJJJJIZL(toUserId);
        this.f.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).silence(this.b.getId(), toUserId, toUserId, i).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(125), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS1S1201100_6(toUserId, i, this, jCurrentTimeMillis, c0cb2, 0), BuildConfig.VERSION_CODE), new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(this, toUserId, jCurrentTimeMillis, c0cb2, 6), BuildConfig.VERSION_CODE)));
    }
}

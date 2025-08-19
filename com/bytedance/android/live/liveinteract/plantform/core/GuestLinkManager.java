package com.bytedance.android.live.liveinteract.plantform.core;

import X.AbstractC19783912Ly;
import X.C04NE;
import X.C04YE;
import X.C05H2;
import X.C0C07;
import X.C0C58;
import X.C0C7H;
import X.C0C9D;
import X.C0C9E;
import X.C0C9G;
import X.C0CAZ;
import X.C0CB7;
import X.C0CEP;
import X.C0CKT;
import X.C0Q6W;
import X.C0Q6Z;
import X.C12M5;
import X.C1417120ms7;
import X.C1637570sbg;
import X.C21248617yr;
import X.C271020Acz;
import X.C294890BaO;
import X.C299980Bib;
import X.C299990Bic;
import X.C300370BjE;
import X.C306630BtK;
import X.C312780C7t;
import X.C315470CIc;
import X.C945080aal;
import X.InterfaceC267380ATd;
import X.InterfaceC270600AcJ;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.IPlatformSoloKtvService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.config.LiveFastMatchConfig;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS1S1102100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS3S1200100_6;
import kotlin.jvm.internal.ALambdaS56S1000000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class GuestLinkManager implements OnMessageListener, C0CEP {
    public final DataCenter a;
    public final C0C9E b;
    public final IMessageManager c;
    public final CompositeDisposable d;
    public final ArrayList<C0C9D> e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    public final IRoom LIZLLL() {
        IRoom iRoom = (IRoom) this.a.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
        if (iRoom == null) {
            return (IRoom) C21248617yr.LIZLLL(IRoom.class);
        }
        return iRoom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ() {
        IInteractService iInteractService;
        C04NE interactFloatWindowService;
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        if (!this.d.isDisposed()) {
            this.d.dispose();
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && 2 == num.intValue() && !((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI() && ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (interactFloatWindowService = iInteractService.getInteractFloatWindowService()) == null || !((C0CAZ) interactFloatWindowService).LIZ())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            InteractLinkFullLinkMonitor.LJIJJ("live_end");
            Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(LIZLLL().getId(), "live_end");
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 3), 120), new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 4), 120));
        }
        this.e.clear();
    }

    public final void LJ() {
        InterfaceC267380ATd adventureService;
        if (LiveFlavorUtils.isDylite && !C0Q6Z.LIZIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119fc6);
            return;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZIZ(true)) {
            return;
        }
        C299980Bib.d.getClass();
        if (C299990Bic.LIZLLL(true) || this.f) {
            return;
        }
        this.f = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIILJJIL();
        this.d.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).joinChannelV1(LIZLLL().getId()).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(81), 6)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 40), 120), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 41), 120)));
    }

    public final void LJI(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Single<AbstractC19783912Ly> singleNotifyJoinRtc = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).notifyJoinRtc(LIZLLL().getId(), token);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.d.add(singleNotifyJoinRtc.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS56S1000000_5(token, 1), 120), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(82), 120)));
    }

    public final void LJFF(String reqFrom) throws JSONException {
        int linkType;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null && (iLinkPlayerInfoBridgeZ = linkUserInfoCenter.z(currentUserIdStr, "")) != null) {
            linkType = iLinkPlayerInfoBridgeZ.getLinkType();
        } else {
            linkType = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("link_type", C312780C7t.LJI(linkType));
        jSONObject.put("disconnect_reason", reqFrom);
        C0CKT.LJIJJ(LinkMonitorData.GuestDisconnectActionMonitorData, jSONObject, 0, null, false, 28);
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIJJ(reqFrom);
        Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(LIZLLL().getId(), reqFrom);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.d.add(singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(reqFrom, jCurrentTimeMillis, this, 12), 120), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(reqFrom, jCurrentTimeMillis, this, 13), 120)));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        if (iMessage == null) {
            return;
        }
        if (iMessage instanceof ILinkMicMessageBridge) {
            int type = (int) ((C0C9G) iMessage).getType();
            if (type != 2) {
                if (type != 3) {
                    if (type != 4) {
                        if (type == 12) {
                            ILinkMicMessageBridge iLinkMicMessageBridge = (ILinkMicMessageBridge) iMessage;
                            this.b.LJFF(iLinkMicMessageBridge.getAnchorLinkMicIdStr());
                            this.b.LIZIZ(iLinkMicMessageBridge.getBackupInfo());
                            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                            ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) iLinkMicMessageBridge.castToOrNull(ILinkMicMessage.class);
                            talkRoomBusinessFullLinkMonitor.getClass();
                            TalkRoomBusinessFullLinkMonitor.LJJZZI(iLinkMicMessage);
                            C0CB7.LJIIZILJ(iLinkMicMessageBridge.getMessageId(), iLinkMicMessageBridge.getFromUserIdStr());
                            Iterator<C0C9D> it = this.e.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                C0C9D next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.q3(iLinkMicMessageBridge);
                            }
                            return;
                        }
                        return;
                    }
                    if (this.i) {
                        this.h = true;
                        return;
                    }
                    return;
                }
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor2 = TalkRoomBusinessFullLinkMonitor.LIZ;
                ILinkMicMessageBridge iLinkMicMessageBridge2 = (ILinkMicMessageBridge) iMessage;
                long messageId = iLinkMicMessageBridge2.getMessageId();
                talkRoomBusinessFullLinkMonitor2.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJZZIII(messageId);
                C0CB7.LJIJ(iLinkMicMessageBridge2.getControlType(), iLinkMicMessageBridge2.getMessageId());
                Iterator<C0C9D> it2 = this.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    C0C9D next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    next2.LLJJJ(iLinkMicMessageBridge2);
                }
                if (2 != iLinkMicMessageBridge2.getKickOutSource()) {
                    this.h = true;
                    return;
                }
                return;
            }
            ILinkMicMessageBridge linkMicMessage = (ILinkMicMessageBridge) iMessage;
            Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
            IPlatformSoloKtvService iPlatformSoloKtvService = (IPlatformSoloKtvService) ServiceManager.getService(IPlatformSoloKtvService.class);
            if (iPlatformSoloKtvService != null) {
                iPlatformSoloKtvService.onGuestLinkPermit();
            }
            C05H2.LIZ = true;
            this.b.LJFF(linkMicMessage.getAnchorLinkMicIdStr());
            this.b.LIZIZ(linkMicMessage.getBackupInfo());
            this.b.LIZJ(linkMicMessage.getRtcExtInfo());
            C0CB7.LJIJJ(linkMicMessage.getMessageId(), linkMicMessage.getRtcExtInfo());
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor3 = TalkRoomBusinessFullLinkMonitor.LIZ;
            ILinkMicMessage iLinkMicMessage2 = (ILinkMicMessage) linkMicMessage.castTo(ILinkMicMessage.class);
            talkRoomBusinessFullLinkMonitor3.getClass();
            TalkRoomBusinessFullLinkMonitor.LJL(iLinkMicMessage2);
            Iterator<C0C9D> it3 = this.e.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                C0C9D next3 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                next3.q2(linkMicMessage);
            }
            return;
        }
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            int mType = iLinkerMessageBridge.getMType();
            if (mType != 12) {
                if (mType != 13) {
                    if (mType != 24) {
                        if (mType != 34) {
                            if (mType == 101) {
                                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor4 = TalkRoomBusinessFullLinkMonitor.LIZ;
                                long messageId2 = iLinkerMessageBridge.getMessageId();
                                talkRoomBusinessFullLinkMonitor4.getClass();
                                TalkRoomBusinessFullLinkMonitor.LJLIIL(messageId2);
                                Iterator<C0C9D> it4 = this.e.iterator();
                                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                                while (it4.hasNext()) {
                                    C0C9D next4 = it4.next();
                                    Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                                    next4.C(iLinkerMessageBridge);
                                }
                                return;
                            }
                            return;
                        }
                        Iterator<C0C9D> it5 = this.e.iterator();
                        Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                        while (it5.hasNext()) {
                            C0C9D next5 = it5.next();
                            Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
                            next5.x9(iLinkerMessageBridge);
                        }
                        return;
                    }
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJLJ(iLinkerMessageBridge);
                    Iterator<C0C9D> it6 = this.e.iterator();
                    Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                    while (it6.hasNext()) {
                        C0C9D next6 = it6.next();
                        Intrinsics.checkNotNullExpressionValue(next6, "next(...)");
                        next6.LLIIJLIL(iLinkerMessageBridge);
                    }
                    return;
                }
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor5 = TalkRoomBusinessFullLinkMonitor.LIZ;
                long messageId3 = iLinkerMessageBridge.getMessageId();
                talkRoomBusinessFullLinkMonitor5.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJZZIII(messageId3);
                Iterator<C0C9D> it7 = this.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it7, "iterator(...)");
                while (it7.hasNext()) {
                    C0C9D next7 = it7.next();
                    Intrinsics.checkNotNullExpressionValue(next7, "next(...)");
                    next7.LJLIIIL(iLinkerMessageBridge);
                }
                return;
            }
            Iterator<C0C9D> it8 = this.e.iterator();
            Intrinsics.checkNotNullExpressionValue(it8, "iterator(...)");
            while (it8.hasNext()) {
                C0C9D next8 = it8.next();
                Intrinsics.checkNotNullExpressionValue(next8, "next(...)");
                next8.U6(iLinkerMessageBridge);
            }
            return;
        }
        if (iMessage instanceof ILinkMicGuideMessageBridge) {
            Iterator<C0C9D> it9 = this.e.iterator();
            Intrinsics.checkNotNullExpressionValue(it9, "iterator(...)");
            while (it9.hasNext()) {
                C0C9D next9 = it9.next();
                Intrinsics.checkNotNullExpressionValue(next9, "next(...)");
                next9.B7((ILinkMicGuideMessageBridge) iMessage);
            }
            return;
        }
        if (iMessage instanceof ILinkSettingNotifyMessage) {
            ILinkSettingNotifyMessage iLinkSettingNotifyMessage = (ILinkSettingNotifyMessage) iMessage;
            if (iLinkSettingNotifyMessage.getPaidOrTimeLimitChangeContent() != null) {
                Iterator<C0C9D> it10 = this.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it10, "iterator(...)");
                while (it10.hasNext()) {
                    C0C9D next10 = it10.next();
                    Intrinsics.checkNotNullExpressionValue(next10, "next(...)");
                    next10.LLJJJJLIIL(iLinkSettingNotifyMessage);
                }
                return;
            }
            return;
        }
        if ((iMessage instanceof IControlMessageBridge) && ((IControlMessageBridge) iMessage).getAction() == 3 && this.i) {
            this.h = true;
        }
    }

    public GuestLinkManager(DataCenter dataCenter, C0C9E dataHolder) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.a = dataCenter;
        this.b = dataHolder;
        this.c = (IMessageManager) dataCenter.get("data_message_manager");
        this.d = new CompositeDisposable();
        this.e = new ArrayList<>();
    }

    public final void LIZIZ(final C04YE c04ye, final boolean z, final String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (this.g) {
            return;
        }
        this.g = true;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIJJ(reqFrom);
        Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(LIZLLL().getId(), reqFrom);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.d.add(singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ILeaveChannelResponse>, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager$cancelApply$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<ILeaveChannelResponse> c12m5) throws JSONException {
                this.this$0.g = false;
                InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - jCurrentTimeMillis, reqFrom, c12m5.logId);
                C0CB7.LJFF(System.currentTimeMillis() - jCurrentTimeMillis, reqFrom);
                Iterator<C0C9D> it = this.this$0.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0C9D next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LLLIIIIL(reqFrom, z);
                }
                C04YE<Boolean> c04ye2 = c04ye;
                if (c04ye2 != null) {
                    c04ye2.accept(Boolean.TRUE);
                }
                return Unit.INSTANCE;
            }
        }, 120), new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(this, (GuestLinkManager) reqFrom, (String) jCurrentTimeMillis, (long) c04ye, (C04YE<Boolean>) 4), 120)));
    }

    public final void LJII(final long j, final String secToUserId, final String toUserIdString, final int i, final int i2, final int i3, final Boolean bool) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Object obj = this.a.get("user_distribution_source", "");
        String str = (String) obj;
        if (str == null || str.length() == 0) {
            obj = null;
        }
        String str2 = (String) obj;
        if (str2 == null) {
            str2 = "";
        }
        C0C58.LJIIL().LJJIIJ = false;
        C0C7H.LJIIJ().LJI = i2;
        Observable<C12M5<IAudienceLinkReplyResult>> observableReply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).reply(j, secToUserId, toUserIdString, toUserIdString, i, 16, i2, str2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.d.add(observableReply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS1S1102100_6(i, this, secToUserId, jCurrentTimeMillis, i2, 0), 120), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager$reply$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                final Throwable th2 = th;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    final int i4 = i3;
                    final int i5 = i2;
                    final GuestLinkManager guestLinkManager = this;
                    final long j2 = j;
                    final String str3 = secToUserId;
                    final String str4 = toUserIdString;
                    final int i6 = i;
                    new C1417120ms7(i5, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager$reply$4.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            Throwable th3 = th2;
                            if ((th3 instanceof ApiServerException) && (((ApiException) th3).getErrorCode() == 30010 || ((ApiException) th2).getErrorCode() == 4004272)) {
                                ToastUtil.centerToast(R.string.__res_0x7f119fe1);
                            } else {
                                guestLinkManager.LJII(j2, str3, str4, i6, i5, i4, Boolean.FALSE);
                            }
                            return Unit.INSTANCE;
                        }
                    }, AFLambdaS302S0000000_6.get$arr$(144)).LIZJ(th2);
                }
                String str5 = secToUserId;
                C0CB7.LJIL(System.currentTimeMillis() - jCurrentTimeMillis, i, str5, th2);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                String str6 = secToUserId;
                int i7 = i;
                int i8 = i2;
                long j3 = jCurrentTimeMillis;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJIL(i7, i8, j3, str6, th2);
                Iterator<C0C9D> it = this.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0C9D next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LJLIL(th2);
                }
                this.getClass();
                return Unit.INSTANCE;
            }
        }, 120)));
        Iterator<C0C9D> it = this.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0C9D next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.xf(j, secToUserId, i, i2, i3);
        }
    }

    public static void LIZ(final GuestLinkManager guestLinkManager, final int i, final int i2, final int i3, LinkApplyType linkApplyType, boolean z, String str, Integer num, Integer num2, Integer num3, boolean z2, boolean z3, int i4, InterfaceC270600AcJ interfaceC270600AcJ, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo, int i5) throws JSONException {
        Object obj;
        String string;
        Integer discount_amount;
        String string2;
        Integer discount_mode;
        final int i6 = i4;
        final boolean z4 = z3;
        final Integer num4 = num3;
        final Integer num5 = num2;
        final InterfaceC270600AcJ interfaceC270600AcJ2 = interfaceC270600AcJ;
        final String fromSource = str;
        final boolean z5 = z2;
        final boolean z6 = z;
        final Integer num6 = num;
        final LinkApplyType applyType = linkApplyType;
        if ((i5 & 8) != 0) {
            applyType = LinkApplyType.NORMAL;
        }
        if ((i5 & 16) != 0) {
            z6 = false;
        }
        String str2 = "";
        if ((i5 & 32) != 0) {
            fromSource = "";
        }
        if ((i5 & 64) != 0) {
            num6 = null;
        }
        if ((i5 & 128) != 0) {
            num5 = null;
        }
        if ((i5 & 256) != 0) {
            num4 = null;
        }
        if ((i5 & 512) != 0) {
            z5 = false;
        }
        if ((i5 & 1024) != 0) {
            z4 = false;
        }
        if ((i5 & 2048) != 0) {
            i6 = 0;
        }
        if ((i5 & 4096) != 0) {
            interfaceC270600AcJ2 = null;
        }
        if ((i5 & 8192) != 0) {
            paidLinkMicApplyPaidLinkmicDiscountInfo = null;
        }
        guestLinkManager.getClass();
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        C294890BaO.LJIILIIL(z5);
        C0C7H.LJIIJ().LJI = i;
        C0C58.LJIIL().LJJIIJ = false;
        C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
        C271020Acz.LIZ().f = false;
        HashMap map = new HashMap();
        map.put("link_type", String.valueOf(i));
        map.put("position", String.valueOf(i2));
        map.put("layout", String.valueOf(i3));
        map.put("apply_type", String.valueOf(applyType.getValue()));
        map.put("apply_after_follow", String.valueOf(z6));
        boolean z7 = ChatMatchWidget.r;
        String str3 = ProfileManager.VERSION;
        if (!z7) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        if (((LiveFastMatchConfig) C0Q6W.LLD.getValue(null, C0Q6W.LIZ[98])).isEnableSilenceMemory()) {
            map.put("silence_status", obj);
        }
        if (applyType == LinkApplyType.LINK_FROM_LINK_RESULT) {
            if (!C0C07.LIZ.LIZ().booleanValue()) {
                str3 = "0";
            }
            map.put("silence_status", str3);
        }
        Object obj2 = guestLinkManager.a.get("user_distribution_source", "");
        String str4 = (String) obj2;
        if (str4 != null && str4.length() != 0 && obj2 != null) {
            map.put("user_distribution_source", obj2);
        }
        if (z4 && i6 > 0) {
            map.put("use_member_benefits", String.valueOf(z4));
            map.put("member_discount_amount", String.valueOf(i6));
        }
        if (num6 != null && num5 != null) {
            map.put("paid_count", num6.toString());
            map.put("limited_time", num5.toString());
            String str5 = C0C58.LJIIL().LJJIIZI;
            if (str5 != null && str5.length() != 0) {
                map.put("apply_reason", C0C58.LJIIL().LJJIIZI);
            }
            map.put("is_anonymous", String.valueOf(z5));
        }
        if (num4 != null) {
            map.put("teamfight_team_id", num4.toString());
        }
        if (paidLinkMicApplyPaidLinkmicDiscountInfo == null || (discount_mode = paidLinkMicApplyPaidLinkmicDiscountInfo.getDiscount_mode()) == null || (string = discount_mode.toString()) == null) {
            string = "";
        }
        map.put("discount_mode", string);
        if (paidLinkMicApplyPaidLinkmicDiscountInfo != null && (discount_amount = paidLinkMicApplyPaidLinkmicDiscountInfo.getDiscount_amount()) != null && (string2 = discount_amount.toString()) != null) {
            str2 = string2;
        }
        map.put("discount_amount", str2);
        map.put("source_page", fromSource);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply params=");
        sb.append(map);
        ALogger.w("ttlive_link", StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LIZIZ(i2, i, fromSource);
        Single<C12M5<IApplyResult>> singleApply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).apply(guestLinkManager.LIZLLL().getId(), guestLinkManager.LIZLLL().getAnchorId(), guestLinkManager.LIZLLL().getAnchorId(), map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        final Integer num7 = num4;
        final String str6 = fromSource;
        final LinkApplyType linkApplyType2 = applyType;
        final InterfaceC270600AcJ interfaceC270600AcJ3 = interfaceC270600AcJ2;
        guestLinkManager.d.add(singleApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<IApplyResult>, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager$apply$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<IApplyResult> c12m5) throws JSONException {
                int iIntValue;
                C12M5<IApplyResult> response = c12m5;
                Intrinsics.checkNotNullParameter(response, "response");
                IApplyResult iApplyResult = response.LIZJ;
                if (TextUtils.isEmpty(iApplyResult.getLinkMicIdStr())) {
                    this.this$0.b.setInteractId(String.valueOf(iApplyResult.getLinkMicId()));
                } else {
                    this.this$0.b.setInteractId(iApplyResult.getLinkMicIdStr());
                }
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                int waitingListOffset = (int) iApplyResult.getWaitingListOffset();
                c0c58LJIIL.LJIIIIZZ = waitingListOffset;
                c0c58LJIIL.LJII = waitingListOffset;
                this.this$0.b.LIZLLL(iApplyResult.getVendor());
                C0C7H.LJIIJ().LJIILL(1);
                C0C7H.LJIIJ().LJI = i;
                C306630BtK c306630BtK = TeamFightContext.j;
                Integer num8 = num7;
                if (num8 != null) {
                    iIntValue = num8.intValue();
                } else {
                    iIntValue = 0;
                }
                int i7 = i2;
                c306630BtK.getClass();
                C306630BtK.LJIIIZ(iIntValue, i7);
                int i8 = i2;
                int linkType = iApplyResult.getLinkType();
                String str7 = str6;
                boolean autoJoin = iApplyResult.getAutoJoin();
                boolean autoJoinFull = iApplyResult.getAutoJoinFull();
                InteractLinkFullLinkMonitor.LIZLLL(i8, linkType, str7, response.logId, autoJoin ? 1 : 0, autoJoinFull ? 1 : 0, System.currentTimeMillis() - jCurrentTimeMillis);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C0CB7.LJIILLIIL(iApplyResult.getSilenceStatus(), i, jCurrentTimeMillis2, i2, str6, 0, linkApplyType2.getValue());
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                int i9 = i2;
                LinkApplyType linkApplyType3 = linkApplyType2;
                int i10 = i;
                long j = jCurrentTimeMillis;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJI(i9, linkApplyType3, i10, response, j);
                Iterator<C0C9D> it = this.this$0.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0C9D next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Intrinsics.checkNotNull(iApplyResult, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.IApplyResult");
                    next.B0(iApplyResult, i2, linkApplyType2.getValue());
                }
                ToastUtil.centerToast(iApplyResult.getPrompts());
                this.this$0.getClass();
                InterfaceC270600AcJ interfaceC270600AcJ4 = interfaceC270600AcJ3;
                if (interfaceC270600AcJ4 != null) {
                    interfaceC270600AcJ4.LIZ(iApplyResult);
                }
                return Unit.INSTANCE;
            }
        }, 120), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager$apply$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                final int i7 = i3;
                final int i8 = i;
                final GuestLinkManager guestLinkManager2 = guestLinkManager;
                final int i9 = i2;
                final LinkApplyType linkApplyType3 = applyType;
                final boolean z8 = z6;
                final String str7 = fromSource;
                final Integer num8 = num6;
                final Integer num9 = num5;
                final Integer num10 = num4;
                final boolean z9 = z5;
                final boolean z10 = z4;
                final int i10 = i6;
                final InterfaceC270600AcJ interfaceC270600AcJ4 = interfaceC270600AcJ2;
                new C1417120ms7(i8, new Function0<Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager$apply$4.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        GuestLinkManager.LIZ(guestLinkManager2, i8, i9, i7, linkApplyType3, z8, str7, num8, num9, num10, z9, z10, i10, interfaceC270600AcJ4, null, 8192);
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS302S0000000_6.get$arr$(143)).LIZJ(th2);
                InteractLinkFullLinkMonitor.LIZJ(i2, i, System.currentTimeMillis() - jCurrentTimeMillis, fromSource, th2);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C0CB7.LJJLI(th2, linkedHashMap);
                linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis2));
                C0CB7.LJLJJL("guest_apply_failed", linkedHashMap);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                int i11 = i2;
                LinkApplyType linkApplyType4 = applyType;
                int i12 = i;
                long j = jCurrentTimeMillis;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJ(i11, linkApplyType4, i12, th2, j);
                Iterator<C0C9D> it = guestLinkManager.e.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0C9D next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LLJL(th2);
                }
                guestLinkManager.getClass();
                InterfaceC270600AcJ interfaceC270600AcJ5 = interfaceC270600AcJ2;
                if (interfaceC270600AcJ5 != null) {
                    interfaceC270600AcJ5.LIZIZ();
                }
                return Unit.INSTANCE;
            }
        }, 120)));
    }
}

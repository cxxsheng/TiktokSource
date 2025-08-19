package com.bytedance.android.live.livepkaudience.base;

import X.C0C58;
import X.C0C7H;
import X.C0CMN;
import X.C0COH;
import X.C12M5;
import X.C1417120ms7;
import X.C1637570sbg;
import X.C270180Abd;
import X.C316620CMn;
import X.C316640CMp;
import X.C316850CNk;
import X.C945080aal;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livesdk.chatroom.model.ApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.AudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiLiveCoreInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.MultiRtcInfo;
import com.bytedance.android.livesdk.config.LIVE_DYLITE_LINKMIC_OPEN;
import com.bytedance.android.livesdk.config.link.PkLinkABUtils;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.message.model.ControlMessage;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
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
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class PkGuestLinkManager implements OnMessageListener {
    public final DataCenter a;
    public final IMessageManager b;
    public final CompositeDisposable c;
    public final ArrayList<C0CMN> d;
    public String e;
    public MultiChannelInfo f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5983m;
    public MultiLiveCoreInfo n;
    public MultiRtcInfo o;

    public final Room LJ() {
        Object obj = this.a.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Room) obj;
    }

    public final void LIZJ() {
        if (this.h) {
            return;
        }
        this.h = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(LJ().getId(), "cancel_application");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, "cancel_application", jCurrentTimeMillis, 31), 224), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, jCurrentTimeMillis, "cancel_application", 32), 224)));
    }

    public final void LIZLLL() {
        if (this.i) {
            return;
        }
        this.i = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IPrepareApplyResult>> singlePrepareApply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).prepareApply(LJ().getId(), 4, 2, 0);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singlePrepareApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 81), 224), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 82), 224)));
    }

    public final void LJFF() {
        if (HostEnv.LIZ() && !LIVE_DYLITE_LINKMIC_OPEN.INSTANCE.getValue().booleanValue()) {
            ToastUtil.centerToast(R.string.__res_0x7f119fc6);
        } else {
            if (this.g) {
                return;
            }
            this.g = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).joinChannelV1(LJ().getId()).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(158), 24)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 83), 224), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 84), 224)));
        }
    }

    public PkGuestLinkManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = (IMessageManager) dataCenter.get("data_message_manager");
        this.c = new CompositeDisposable();
        this.d = new ArrayList<>();
    }

    public final void LJI(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<ILeaveChannelResponse>> singleLeave = ((LinkApi) LiveClient.get().getService(LinkApi.class)).leave(LJ().getId(), reqFrom);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(reqFrom, jCurrentTimeMillis, this, 33), 224), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(jCurrentTimeMillis, reqFrom, this, 34), 224)));
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String str;
        MultiChannelInfo multiChannelInfo;
        Map<Long, String> channelMap;
        String str2;
        String str3;
        if (iMessage == null) {
            return;
        }
        if (iMessage instanceof LinkMicMessage) {
            LinkMicMessage linkMicMessage = (LinkMicMessage) iMessage;
            int type = (int) linkMicMessage.getType();
            int linkMode = 0;
            if (type != 2) {
                if (type != 3) {
                    if (type != 4) {
                        if (type == 12) {
                            if (PkLinkABUtils.INSTANCE.guestLinkLimitedByDevice()) {
                                long id = LJ().getId();
                                String secFromUserId = linkMicMessage.secFromUserId;
                                Intrinsics.checkNotNullExpressionValue(secFromUserId, "secFromUserId");
                                LJII(ReplyType.UnsupportedDevice.ordinal(), 2, 1, id, secFromUserId);
                                return;
                            }
                            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                            if (iInteractService != null) {
                                linkMode = iInteractService.getLinkMode();
                            }
                            if (C270180Abd.LIZ(linkMode, 2)) {
                                long id2 = LJ().getId();
                                String secFromUserId2 = linkMicMessage.secFromUserId;
                                Intrinsics.checkNotNullExpressionValue(secFromUserId2, "secFromUserId");
                                LJII(ReplyType.UnsupportedDevice.ordinal(), 2, 1, id2, secFromUserId2);
                                return;
                            }
                            if (TextUtils.isEmpty(linkMicMessage.anchorLinkMicIdStr)) {
                                C0COH.s2.getClass();
                                C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
                                if (c316640CMpLIZ != null) {
                                    String linkId = String.valueOf(linkMicMessage.anchorLinkMicId);
                                    Intrinsics.checkNotNullParameter(linkId, "linkId");
                                    c316640CMpLIZ.d = linkId;
                                }
                            } else {
                                C0COH.s2.getClass();
                                C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
                                if (c316640CMpLIZ2 != null) {
                                    String anchorLinkMicIdStr = linkMicMessage.anchorLinkMicIdStr;
                                    Intrinsics.checkNotNullExpressionValue(anchorLinkMicIdStr, "anchorLinkMicIdStr");
                                    c316640CMpLIZ2.d = anchorLinkMicIdStr;
                                }
                            }
                            C0C58 c0c58LJIIL = C0C58.LJIIL();
                            C0COH.s2.getClass();
                            C316640CMp c316640CMpLIZ3 = C316850CNk.LIZ();
                            if (c316640CMpLIZ3 != null) {
                                str3 = c316640CMpLIZ3.d;
                            } else {
                                str3 = null;
                            }
                            c0c58LJIIL.LJ = str3;
                            C316620CMn.LJJIIJZLJL(linkMicMessage, linkMicMessage.mChannelId, (int) linkMicMessage.getType(), System.currentTimeMillis(), new JSONObject());
                            Iterator<C0CMN> it = this.d.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                C0CMN next = it.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                next.b6(linkMicMessage);
                            }
                            return;
                        }
                        return;
                    }
                    if (this.f5983m) {
                        this.l = true;
                        return;
                    }
                    return;
                }
                C316620CMn.LJJIIJZLJL(linkMicMessage, linkMicMessage.mChannelId, (int) linkMicMessage.getType(), System.currentTimeMillis(), new JSONObject());
                Iterator<C0CMN> it2 = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    C0CMN next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    next2.I3(linkMicMessage);
                }
                this.l = true;
                return;
            }
            if (TextUtils.isEmpty(linkMicMessage.anchorLinkMicIdStr)) {
                C0COH.s2.getClass();
                C316640CMp c316640CMpLIZ4 = C316850CNk.LIZ();
                if (c316640CMpLIZ4 != null) {
                    String linkId2 = String.valueOf(linkMicMessage.anchorLinkMicId);
                    Intrinsics.checkNotNullParameter(linkId2, "linkId");
                    c316640CMpLIZ4.d = linkId2;
                }
            } else {
                C0COH.s2.getClass();
                C316640CMp c316640CMpLIZ5 = C316850CNk.LIZ();
                if (c316640CMpLIZ5 != null) {
                    String anchorLinkMicIdStr2 = linkMicMessage.anchorLinkMicIdStr;
                    Intrinsics.checkNotNullExpressionValue(anchorLinkMicIdStr2, "anchorLinkMicIdStr");
                    c316640CMpLIZ5.d = anchorLinkMicIdStr2;
                }
            }
            C0C58 c0c58LJIIL2 = C0C58.LJIIL();
            C0COH.s2.getClass();
            C316640CMp c316640CMpLIZ6 = C316850CNk.LIZ();
            if (c316640CMpLIZ6 == null || (str = c316640CMpLIZ6.d) == null) {
                str = "";
            }
            c0c58LJIIL2.LJ = str;
            this.e = linkMicMessage.rtcExtInfo;
            this.n = linkMicMessage.multiLiveCoreInfo;
            this.o = linkMicMessage.multiRtcInfo;
            MultiChannelInfo multiChannelInfo2 = linkMicMessage.multiChannelInfo;
            this.f = multiChannelInfo2;
            if (multiChannelInfo2 != null && multiChannelInfo2.getUseMultiChannel() && (multiChannelInfo = linkMicMessage.multiChannelInfo) != null && (channelMap = multiChannelInfo.getChannelMap()) != null && (str2 = channelMap.get(Long.valueOf(LJ().getId()))) != null) {
                this.e = str2;
            }
            C316620CMn.LJJIIJZLJL(linkMicMessage, linkMicMessage.mChannelId, (int) linkMicMessage.getType(), System.currentTimeMillis(), new JSONObject());
            Iterator<C0CMN> it3 = this.d.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                C0CMN next3 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                next3.w6(linkMicMessage);
            }
            return;
        }
        if (iMessage instanceof LinkerMessage) {
            LinkerMessage linkerMessage = (LinkerMessage) iMessage;
            int i = linkerMessage.mType;
            if (i != 2) {
                if (i != 12) {
                    if (i == 101) {
                        C316620CMn.LJJIIJZLJL(linkerMessage, linkerMessage.mLinkerId, linkerMessage.mType, System.currentTimeMillis(), new JSONObject());
                        Iterator<C0CMN> it4 = this.d.iterator();
                        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                        while (it4.hasNext()) {
                            C0CMN next4 = it4.next();
                            Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                            next4.u9(linkerMessage);
                        }
                        return;
                    }
                    return;
                }
                Iterator<C0CMN> it5 = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                while (it5.hasNext()) {
                    C0CMN next5 = it5.next();
                    Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
                    next5.Ie(linkerMessage);
                }
                return;
            }
            C316620CMn.LJJIIJZLJL(linkerMessage, linkerMessage.mLinkerId, linkerMessage.mType, System.currentTimeMillis(), new JSONObject());
            Iterator<C0CMN> it6 = this.d.iterator();
            Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
            while (it6.hasNext()) {
                C0CMN next6 = it6.next();
                Intrinsics.checkNotNullExpressionValue(next6, "next(...)");
                next6.v3(linkerMessage);
            }
            return;
        }
        if ((iMessage instanceof ControlMessage) && ((ControlMessage) iMessage).getAction() == 3 && this.f5983m) {
            this.l = true;
        }
    }

    public final void LJII(final int i, final int i2, final int i3, final long j, final String secToUserId) {
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        this.k = true;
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
        Observable<C12M5<IAudienceLinkReplyResult>> observableReply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).reply(j, secToUserId, i, 16, i2, str2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(observableReply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<IAudienceLinkReplyResult>, Unit>() { // from class: com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager$reply$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<IAudienceLinkReplyResult> c12m5) throws JSONException {
                IAudienceLinkReplyResult iAudienceLinkReplyResult;
                String str3;
                MultiLiveCoreInfo multiLiveCoreInfo;
                MultiRtcInfo multiRtcInfo;
                IMultiChannelInfoBridge multiChannelInfo;
                Map<Long, String> channelMap;
                String str4;
                C12M5<IAudienceLinkReplyResult> c12m52 = c12m5;
                if (c12m52 != null && (iAudienceLinkReplyResult = c12m52.LIZJ) != null) {
                    int i4 = i;
                    PkGuestLinkManager pkGuestLinkManager = this;
                    long j2 = j;
                    String secToUserId2 = secToUserId;
                    long j3 = jCurrentTimeMillis;
                    if (i4 == ReplyType.Agree.ordinal()) {
                        if (TextUtils.isEmpty(iAudienceLinkReplyResult.getLinkMicIdStr())) {
                            C0C58.LJIIL().LJFF = String.valueOf(iAudienceLinkReplyResult.getLinkMicId());
                            C0COH.s2.getClass();
                            C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
                            if (c316640CMpLIZ != null) {
                                c316640CMpLIZ.dl1(String.valueOf(iAudienceLinkReplyResult.getLinkMicId()));
                            }
                        } else {
                            C0C58.LJIIL().LJFF = iAudienceLinkReplyResult.getLinkMicIdStr();
                            C0COH.s2.getClass();
                            C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
                            if (c316640CMpLIZ2 != null) {
                                c316640CMpLIZ2.dl1(iAudienceLinkReplyResult.getLinkMicIdStr());
                            }
                        }
                        pkGuestLinkManager.e = iAudienceLinkReplyResult.getRtcExtInfo();
                        IMultiLiveCoreInfoBridge multiLiveCoreInfo2 = iAudienceLinkReplyResult.getMultiLiveCoreInfo();
                        MultiChannelInfo multiChannelInfo2 = null;
                        if (multiLiveCoreInfo2 instanceof MultiLiveCoreInfo) {
                            multiLiveCoreInfo = (MultiLiveCoreInfo) multiLiveCoreInfo2;
                        } else {
                            multiLiveCoreInfo = null;
                        }
                        pkGuestLinkManager.n = multiLiveCoreInfo;
                        IMultiRtcInfoBridge multiRtcInfo2 = iAudienceLinkReplyResult.getMultiRtcInfo();
                        if (multiRtcInfo2 instanceof MultiRtcInfo) {
                            multiRtcInfo = (MultiRtcInfo) multiRtcInfo2;
                        } else {
                            multiRtcInfo = null;
                        }
                        pkGuestLinkManager.o = multiRtcInfo;
                        IMultiChannelInfoBridge multiChannelInfo3 = iAudienceLinkReplyResult.getMultiChannelInfo();
                        if (multiChannelInfo3 instanceof MultiChannelInfo) {
                            multiChannelInfo2 = (MultiChannelInfo) multiChannelInfo3;
                        }
                        pkGuestLinkManager.f = multiChannelInfo2;
                        IMultiChannelInfoBridge multiChannelInfo4 = iAudienceLinkReplyResult.getMultiChannelInfo();
                        if (multiChannelInfo4 != null && multiChannelInfo4.getUseMultiChannel() && (multiChannelInfo = iAudienceLinkReplyResult.getMultiChannelInfo()) != null && (channelMap = multiChannelInfo.getChannelMap()) != null && (str4 = channelMap.get(Long.valueOf(j2))) != null) {
                            pkGuestLinkManager.e = str4;
                        }
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j3;
                    C0COH.s2.getClass();
                    C316640CMp c316640CMpLIZ3 = C316850CNk.LIZ();
                    String str5 = "";
                    if (c316640CMpLIZ3 == null || (str3 = c316640CMpLIZ3.c) == null) {
                        str3 = "";
                    }
                    String str6 = pkGuestLinkManager.e;
                    Intrinsics.checkNotNullParameter(secToUserId2, "secToUserId");
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILIIL(jSONObject, "to_user_id", 0L);
                    BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", secToUserId2);
                    BaseMonitor.LJIIL(jSONObject, "reply_type", i4);
                    BaseMonitor.LJIILJJIL(jSONObject, "link_mic_id", str3);
                    if (str6 != null) {
                        str5 = str6;
                    }
                    BaseMonitor.LJIILJJIL(jSONObject, "rtc_extra_info", str5);
                    C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_reply", "", jSONObject, 0);
                    Iterator<C0CMN> it = pkGuestLinkManager.d.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        C0CMN next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        next.Kf((AudienceLinkReplyResult) iAudienceLinkReplyResult, i4);
                    }
                    pkGuestLinkManager.k = false;
                }
                return Unit.INSTANCE;
            }
        }, 224), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager$reply$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                final Throwable th2 = th;
                final int i4 = i3;
                final int i5 = i2;
                final PkGuestLinkManager pkGuestLinkManager = this;
                final long j2 = j;
                final String str3 = secToUserId;
                final int i6 = i;
                new C1417120ms7(i5, new Function0<Unit>() { // from class: com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager$reply$4.1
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
                            pkGuestLinkManager.LJII(i6, i5, i4, j2, str3);
                        }
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS302S0000000_6.get$arr$(175)).LIZJ(th2);
                String secToUserId2 = secToUserId;
                int i7 = i;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(secToUserId2, "secToUserId");
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILIIL(jSONObject, "to_user_id", 0L);
                BaseMonitor.LJIILJJIL(jSONObject, "sec_to_user_id", secToUserId2);
                BaseMonitor.LJIIL(jSONObject, "reply_type", i7);
                if (th2 != null) {
                    if (th2 instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) th2;
                        int errorCode = apiServerException.getErrorCode();
                        String errorMsg = apiServerException.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "";
                        }
                        C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_reply", errorMsg, jSONObject, errorCode);
                    } else {
                        C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_reply", th2.toString(), jSONObject, 1);
                    }
                }
                Iterator<C0CMN> it = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0CMN next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LJLIL(th2);
                }
                this.k = false;
                return Unit.INSTANCE;
            }
        }, 224)));
    }

    public final void LIZ(final int i, final int i2, final int i3, final LinkApplyType applyType, final boolean z, final String fromSource, final Integer num, final Integer num2, final Integer num3) {
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        this.j = true;
        C0C7H.LJIIJ().LJI = i;
        C0C58.LJIIL().LJJIIJ = false;
        HashMap map = new HashMap();
        map.put("link_type", String.valueOf(i));
        map.put("position", String.valueOf(i2));
        map.put("layout", String.valueOf(i3));
        map.put("apply_type", String.valueOf(applyType.getValue()));
        map.put("apply_after_follow", String.valueOf(z));
        Object obj = this.a.get("user_distribution_source", "");
        String str = (String) obj;
        if (str != null && str.length() != 0 && obj != null) {
            map.put("user_distribution_source", obj);
        }
        String str2 = C0C58.LJIIL().LJJIIZI;
        if (str2 != null && str2.length() != 0) {
            map.put("apply_reason", C0C58.LJIIL().LJJIIZI);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply params=");
        sb.append(map);
        ALogger.w("ttlive_link", StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IApplyResult>> singleApply = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).apply(LJ().getId(), LJ().getOwnerUserIdString(), LJ().getOwnerUserIdString(), map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c.add(singleApply.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<IApplyResult>, Unit>() { // from class: com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager$apply$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<IApplyResult> c12m5) throws JSONException {
                String str3;
                C12M5<IApplyResult> response = c12m5;
                Intrinsics.checkNotNullParameter(response, "response");
                IApplyResult iApplyResult = response.LIZJ;
                if (TextUtils.isEmpty(iApplyResult.getLinkMicIdStr())) {
                    C0C58.LJIIL().LJFF = String.valueOf(iApplyResult.getLinkMicId());
                    C0COH.s2.getClass();
                    C316640CMp c316640CMpLIZ = C316850CNk.LIZ();
                    if (c316640CMpLIZ != null) {
                        c316640CMpLIZ.dl1(String.valueOf(iApplyResult.getLinkMicId()));
                    }
                } else {
                    C0C58.LJIIL().LJFF = iApplyResult.getLinkMicIdStr();
                    C0COH.s2.getClass();
                    C316640CMp c316640CMpLIZ2 = C316850CNk.LIZ();
                    if (c316640CMpLIZ2 != null) {
                        c316640CMpLIZ2.dl1(iApplyResult.getLinkMicIdStr());
                    }
                }
                C0C7H.LJIIJ().LJIILL(1);
                C0C7H c0c7hLJIIJ = C0C7H.LJIIJ();
                int i4 = i;
                c0c7hLJIIJ.LJI = i4;
                int i5 = i2;
                String applyMode = String.valueOf(i4);
                boolean autoJoin = iApplyResult.getAutoJoin();
                boolean autoJoinFull = iApplyResult.getAutoJoinFull();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                C0COH.s2.getClass();
                C316640CMp c316640CMpLIZ3 = C316850CNk.LIZ();
                if (c316640CMpLIZ3 == null || (str3 = c316640CMpLIZ3.c) == null) {
                    str3 = "";
                }
                Intrinsics.checkNotNullParameter(applyMode, "applyMode");
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIIL(jSONObject, "apply_position", i5);
                BaseMonitor.LJIILJJIL(jSONObject, "apply_mode", applyMode);
                BaseMonitor.LJIILJJIL(jSONObject, "link_mic_id", str3);
                BaseMonitor.LJIIL(jSONObject, "is_auto_join", autoJoin ? 1 : 0);
                BaseMonitor.LJIIL(jSONObject, "added_to_alternate_list", autoJoinFull ? 1 : 0);
                C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_apply", "", jSONObject, 0);
                Iterator<C0CMN> it = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0CMN next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Intrinsics.checkNotNull(iApplyResult, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.model.ApplyResult");
                    next.Ec((ApplyResult) iApplyResult, i2, applyType.getValue());
                }
                ToastUtil.centerToast(iApplyResult.getPrompts());
                this.j = false;
                return Unit.INSTANCE;
            }
        }, 224), new AConsumerS94S0100000_6((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager$apply$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) throws JSONException {
                Throwable th2 = th;
                final int i4 = i3;
                final int i5 = i;
                final PkGuestLinkManager pkGuestLinkManager = this;
                final int i6 = i2;
                final LinkApplyType linkApplyType = applyType;
                final boolean z2 = z;
                final String str3 = fromSource;
                final Integer num4 = num;
                final Integer num5 = num2;
                final Integer num6 = num3;
                new C1417120ms7(i5, new Function0<Unit>() { // from class: com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager$apply$4.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        pkGuestLinkManager.LIZ(i5, i6, i4, linkApplyType, z2, str3, num4, num5, num6);
                        return Unit.INSTANCE;
                    }
                }, AFLambdaS302S0000000_6.get$arr$(173)).LIZJ(th2);
                int i7 = i2;
                String applyMode = String.valueOf(i);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(applyMode, "applyMode");
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIIL(jSONObject, "apply_position", i7);
                BaseMonitor.LJIILJJIL(jSONObject, "apply_mode", applyMode);
                if (th2 != null) {
                    if (th2 instanceof ApiServerException) {
                        ApiServerException apiServerException = (ApiServerException) th2;
                        int errorCode = apiServerException.getErrorCode();
                        String errorMsg = apiServerException.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "";
                        }
                        C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_apply", errorMsg, jSONObject, errorCode);
                    } else {
                        C316620CMn.LJJIIZI(jCurrentTimeMillis2, "audience_apply", th2.toString(), jSONObject, 1);
                    }
                }
                Iterator<C0CMN> it = this.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0CMN next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LLJL(th2);
                }
                this.j = false;
                return Unit.INSTANCE;
            }
        }, 224)));
    }
}

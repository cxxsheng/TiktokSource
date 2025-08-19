package com.bytedance.android.live.liveinteract.channel.business;

import X.C0CJY;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1E2J;
import X.C1E2K;
import X.C1GK3;
import X.C1GK9;
import X.C1GKC;
import X.C1I5Q;
import X.C1I5R;
import X.C1I5Y;
import X.C1I65;
import X.C1I66;
import X.C212638183d;
import X.C2381741I5h;
import X.C2381771I5k;
import X.C2381861I5t;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1580420r7V;
import X.InterfaceC1580430r7W;
import X.InterfaceC212637183c;
import X.InterfaceC2381801I5n;
import X.InterfaceC2381841I5r;
import X.InterfaceC2381851I5s;
import X.InterfaceC315710CJa;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS139S0100000_52;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IChannelLinkerInviteContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerKickOutContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerPermitContent;
import com.bytedance.android.live.base.model.message.IChannelLinkerReplyContent;
import com.bytedance.android.live.base.model.message.ILinkChannelMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.api.IChannelLinkApi;
import com.bytedance.android.live.liveinteract.channel.business.ChannelLinkConnectManager;
import com.bytedance.android.live.liveinteract.channel.widget.ChannelLinkInvitedDialog;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.base.im.RoomChannelIMManager;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.IRoomChannelRtcExtInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S1110300_52;
import kotlin.jvm.internal.ALambdaS16S0100200_52;
import kotlin.jvm.internal.ALambdaS1S0100300_52;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class ChannelLinkConnectManager implements OnMessageListener {
    public final C1E2J a;
    public final Context b;
    public final InterfaceC2381801I5n c;
    public final C1I5Y d;
    public final CompositeDisposable e;
    public ChannelLinkInvitedDialog f;
    public InterfaceC1580420r7V g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5835m;
    public boolean n;
    public boolean o;
    public boolean p;

    public final boolean LIZJ() {
        if (NetworkUtils.LJ(this.b)) {
            return true;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11ae27);
        return false;
    }

    public final String LJIIIIZZ() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public final void LIZLLL() {
        RoomChannelIMManager roomChannelIMManagerVl;
        String rtcStrategy;
        String publicStreamId;
        InterfaceC1580430r7W value = this.a.al1().getValue();
        if (value != null) {
            roomChannelIMManagerVl = value.vl();
        } else {
            roomChannelIMManagerVl = null;
        }
        this.g = roomChannelIMManagerVl;
        if (roomChannelIMManagerVl != null) {
            roomChannelIMManagerVl.LIZIZ(this.a.getChannelId().getValue().longValue(), MessageType.CHANNEL_LINKER.getIntType(), this);
        }
        IRoomChannelRtcExtInfo value2 = this.a.bl1().getValue();
        if (value2 != null) {
            rtcStrategy = value2.getRtcStrategy();
        } else {
            rtcStrategy = null;
        }
        if (Intrinsics.areEqual(rtcStrategy, LiveAudienceAvatarConfig.DEFAULT)) {
            C1E2J.l.getClass();
            InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
            if (interfaceC2381841I5rLIZ != null) {
                interfaceC2381841I5rLIZ.LJIILLIIL("ConnectManager", "默认静默加入RTC房间");
            }
            this.c.LJIIIIZZ(false);
            this.c.LJIIJJI();
            LJIIIZ(2, false);
            return;
        }
        if (!Intrinsics.areEqual(rtcStrategy, "public")) {
            return;
        }
        IRoomChannelRtcExtInfo value3 = this.a.bl1().getValue();
        if (value3 != null && (publicStreamId = value3.getPublicStreamId()) != null && !TextUtils.isEmpty(publicStreamId) && ((Boolean) C0Q6W.LJIJ.getValue(null, C0Q6W.LIZ[16])).booleanValue()) {
            C1E2J.l.getClass();
            InterfaceC2381841I5r interfaceC2381841I5rLIZ2 = C1E2K.LIZ();
            if (interfaceC2381841I5rLIZ2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("默认拉取公共流，publicStreamId: ");
                sb.append(publicStreamId);
                interfaceC2381841I5rLIZ2.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb));
            }
            this.c.LIZIZ(publicStreamId);
            return;
        }
        C1E2J.l.getClass();
        InterfaceC2381841I5r interfaceC2381841I5rLIZ3 = C1E2K.LIZ();
        if (interfaceC2381841I5rLIZ3 != null) {
            interfaceC2381841I5rLIZ3.LJIILLIIL("ConnectManager", "公共流无效，走RTC房间兜底");
        }
        this.c.LJIIIIZZ(false);
        this.c.LJIIJJI();
        LJIIIZ(2, false);
    }

    public final void LJIIJ(boolean z) {
        String publicStreamId;
        this.c.LJIIIIZZ(true);
        if (!this.c.LJIIL()) {
            InterfaceC2381801I5n interfaceC2381801I5n = this.c;
            IRoomChannelRtcExtInfo value = this.a.bl1().getValue();
            if (value == null || (publicStreamId = value.getPublicStreamId()) == null) {
                publicStreamId = "";
            }
            interfaceC2381801I5n.LJI(publicStreamId);
            this.c.LJIIJJI();
        }
        LJIIIZ(1, !z);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        IChannelLinkerKickOutContent kickOutContent;
        String prompt;
        InterfaceC2381851I5s value;
        PropertyOwner ownerExt;
        IBaseUser iBaseUser;
        if (iMessage instanceof ILinkChannelMessage) {
            ILinkChannelMessage iLinkChannelMessage = (ILinkChannelMessage) iMessage;
            int messageType = (int) iLinkChannelMessage.getMessageType();
            if (messageType == ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_INVITE.getValue()) {
                IChannelLinkerInviteContent inviteContent = iLinkChannelMessage.getInviteContent();
                if (inviteContent != null) {
                    InterfaceC2381841I5r value2 = this.a.el1().getValue();
                    if (value2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleInviteMsg, msgId: ");
                        sb.append(iLinkChannelMessage.getMessageId());
                        value2.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb));
                    }
                    long messageId = iLinkChannelMessage.getMessageId();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("msg_id", messageId);
                    jSONObject.put("inviter_user_id", inviteContent.getInviterUserId());
                    jSONObject.put("invitee_user_id", inviteContent.getInviteeUserId());
                    jSONObject.put("prompt", inviteContent.getPrompt());
                    C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelMsgLinkInvite, jSONObject);
                    if (Intrinsics.areEqual(LJIIIIZZ(), inviteContent.getInviteeUserIdStr()) && (value = this.a.Zk1().getValue()) != null && (ownerExt = value.getOwnerExt()) != null && (iBaseUser = (IBaseUser) ownerExt.c) != null) {
                        ChannelLinkInvitedDialog channelLinkInvitedDialog = this.f;
                        if (channelLinkInvitedDialog != null && channelLinkInvitedDialog.isShowing()) {
                            return;
                        }
                        C212638183d c212638183d = ChannelLinkInvitedDialog.Companion;
                        Context context = this.b;
                        InterfaceC212637183c interfaceC212637183c = new InterfaceC212637183c() { // from class: X.1I5o
                            @Override // X.InterfaceC212637183c
                            public final void LIZ(String toUserId) throws JSONException {
                                Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                                ChannelLinkConnectManager channelLinkConnectManager = this.LIZ;
                                channelLinkConnectManager.LIZ(channelLinkConnectManager.a.dl1().getValue().longValue(), this.LIZ.a.getChannelId().getValue().longValue(), toUserId, true);
                            }

                            @Override // X.InterfaceC212637183c
                            public final void LIZIZ(String toUserId) throws JSONException {
                                Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                                ChannelLinkConnectManager channelLinkConnectManager = this.LIZ;
                                channelLinkConnectManager.LIZ(channelLinkConnectManager.a.dl1().getValue().longValue(), this.LIZ.a.getChannelId().getValue().longValue(), toUserId, false);
                            }
                        };
                        c212638183d.getClass();
                        Intrinsics.checkNotNullParameter(context, "context");
                        ChannelLinkInvitedDialog channelLinkInvitedDialog2 = new ChannelLinkInvitedDialog(context);
                        channelLinkInvitedDialog2.inviterUser = iBaseUser;
                        channelLinkInvitedDialog2.callback = interfaceC212637183c;
                        this.f = channelLinkInvitedDialog2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(channelLinkInvitedDialog2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (messageType == ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_REPLY.getValue()) {
                IChannelLinkerReplyContent replyContent = iLinkChannelMessage.getReplyContent();
                if (replyContent == null) {
                    return;
                }
                InterfaceC2381841I5r value3 = this.a.el1().getValue();
                if (value3 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleReplyMsg, msgId: ");
                    sb2.append(iLinkChannelMessage.getMessageId());
                    sb2.append(", replyPrompt: ");
                    sb2.append(replyContent.getPrompt());
                    value3.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb2));
                }
                long messageId2 = iLinkChannelMessage.getMessageId();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("msg_id", messageId2);
                jSONObject2.put("inviter_user_id", replyContent.getInviterUserId());
                jSONObject2.put("invitee_user_id", replyContent.getInviteeUserId());
                jSONObject2.put("reply_result", replyContent.getReplyResult());
                jSONObject2.put("prompt", replyContent.getPrompt());
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelMsgLinkReply, jSONObject2);
                if (!Intrinsics.areEqual(LJIIIIZZ(), replyContent.getInviterUserIdString()) || (prompt = replyContent.getPrompt()) == null) {
                    return;
                }
                ToastUtil.centerToast(prompt);
                return;
            }
            if (messageType == ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_PERMIT.getValue()) {
                IChannelLinkerPermitContent permitContent = iLinkChannelMessage.getPermitContent();
                if (permitContent == null) {
                    return;
                }
                InterfaceC2381841I5r value4 = this.a.el1().getValue();
                if (value4 != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("handlePermitMsg, msgId: ");
                    sb3.append(iLinkChannelMessage.getMessageId());
                    sb3.append(", permitResult: ");
                    sb3.append(permitContent.getPermitResult());
                    sb3.append(", permitPrompt: ");
                    sb3.append(permitContent.getPrompt());
                    value4.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb3));
                }
                long messageId3 = iLinkChannelMessage.getMessageId();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("msg_id", messageId3);
                jSONObject3.put("applicant_user_id", permitContent.getApplicantUserId());
                jSONObject3.put("approver_user_id", permitContent.getApproverUserId());
                jSONObject3.put("permit_result", permitContent.getPermitResult());
                jSONObject3.put("prompt", permitContent.getPrompt());
                C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelMsgLinkPermit, jSONObject3);
                if (!Intrinsics.areEqual(LJIIIIZZ(), permitContent.getApplicantUserIdString())) {
                    return;
                }
                String prompt2 = permitContent.getPrompt();
                if (prompt2 != null) {
                    ToastUtil.centerToast(prompt2);
                }
                if (permitContent.getPermitResult() != 0) {
                    return;
                }
                LJI(this.a.dl1().getValue().longValue(), this.a.getChannelId().getValue().longValue());
                return;
            }
            if (messageType != ILinkChannelMessage.LinkChannelMessageType.TPYE_LINKER_CHANNEL_KICK_OUT.getValue() || (kickOutContent = iLinkChannelMessage.getKickOutContent()) == null) {
                return;
            }
            InterfaceC2381841I5r value5 = this.a.el1().getValue();
            if (value5 != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("handleKickOutMsg, msgId: ");
                sb4.append(iLinkChannelMessage.getMessageId());
                sb4.append(", prompt: ");
                sb4.append(kickOutContent.getPrompt());
                value5.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb4));
            }
            long messageId4 = iLinkChannelMessage.getMessageId();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("msg_id", messageId4);
            jSONObject4.put("from_user_id", kickOutContent.getFromUserId());
            jSONObject4.put("prompt", kickOutContent.getPrompt());
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelMsgKickOut, jSONObject4);
            String prompt3 = kickOutContent.getPrompt();
            if (prompt3 != null) {
                ToastUtil.centerToast(prompt3);
            }
            this.d.LIZJ(true);
            this.c.LJIIIIZZ(false);
            LJIIIZ(2, false);
        }
    }

    public final void LIZIZ(OperateType operateType, InterfaceC315710CJa interfaceC315710CJa) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1GK9(this.b, operateType, 2));
        arrayList.add(new C1GKC(operateType));
        arrayList.add(new C1I66(this.b, operateType, 2));
        arrayList.add(new C1GK3(this.b, operateType, 2));
        arrayList.add(new C1I65(this.b, operateType, 2));
        C0CJY.LIZ(arrayList).LIZIZ(interfaceC315710CJa);
    }

    public final void LJIIIZ(int i, boolean z) {
        if (i != 1) {
            if (i == 2) {
                this.c.LJIIJ(z);
                this.c.LJIIIZ(z);
                return;
            }
            return;
        }
        if (C0Q6W.LJJI()) {
            this.c.LJIIJ(z);
            this.c.LJIIIZ(z);
        } else {
            this.c.LJIIJ(true);
            this.c.LJIIIZ(z);
        }
    }

    public final void LJ(long j, long j2) {
        if (!LIZJ() || this.h) {
            return;
        }
        ALambdaS16S0100200_52 aLambdaS16S0100200_52 = new ALambdaS16S0100200_52(j, j2, this, 1);
        if (LiveInfraPluginProperties.CHAT_CHANNEL_LINK_HAS_SHOW_LINK_TIPS.LIZ().booleanValue()) {
            aLambdaS16S0100200_52.invoke();
            return;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(this.b, 0);
        builder.LIZ.LIZ = 4;
        builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11930e);
        builder.LJ(2.0f);
        builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11930c), new DialogInterface.OnClickListener() { // from class: X.1GwN
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11930d), new ACListenerS535S0100000_6(aLambdaS16S0100200_52, 17));
        builder.LIZ.LJIIJ = false;
        builder.LJII();
    }

    public final void LJI(long j, long j2) {
        if (!LIZJ() || this.n) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartJoinLinkChannel, jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.n = true;
        Single<C941030aUE<C2381861I5t>> singleLinkMicJoinChannel = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicJoinChannel(j, j2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e.add(singleLinkMicJoinChannel.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(j, j2, jCurrentTimeMillis, this, 4), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(j, j2, jCurrentTimeMillis, this, 5), 0)));
    }

    public final void LJII(long j, long j2) {
        if (!LIZJ() || this.o) {
            return;
        }
        C2381771I5k.LJI(j, j2, LiveAudienceAvatarConfig.DEFAULT);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.o = true;
        Single<C941030aUE<Void>> singleLinkMicExitChannel = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicExitChannel(j, j2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e.add(singleLinkMicExitChannel.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(j, j2, jCurrentTimeMillis, this, 6), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS1S0100300_52(j, j2, jCurrentTimeMillis, this, 7), 0)));
    }

    public final void LIZ(final long j, final long j2, final String toUserId, final boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (!z) {
            LJFF(j, j2, toUserId, false);
        } else {
            LIZIZ(OperateType.REPLY, new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.1I5p
                @Override // X.InterfaceC315710CJa
                public final void LIZ(BaseCheckException exception) throws JSONException {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    C2381771I5k.LJIIJ(OperateType.REPLY, exception);
                    this.LIZ.LJFF(j, j2, toUserId, false);
                }

                @Override // X.InterfaceC315710CJa
                public final void onResult(LinkCheckResult linkCheckResult) throws JSONException {
                    C2381771I5k.LJIIJJI(OperateType.REPLY);
                    this.LIZ.LJFF(j, j2, toUserId, z);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1I5X] */
    public ChannelLinkConnectManager(C1E2J dataContext, Context context, C1I5Q linkEngine, C2381741I5h connectCallback) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(linkEngine, "linkEngine");
        Intrinsics.checkNotNullParameter(connectCallback, "connectCallback");
        this.a = dataContext;
        this.b = context;
        this.c = linkEngine;
        this.d = connectCallback;
        this.e = new CompositeDisposable();
        linkEngine.LJ(new C1I5R() { // from class: X.1I5X
            @Override // X.C1I5R
            public final void LJ() {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    interfaceC2381841I5rLIZ.LJIILLIIL("ConnectManager", "onLeaveRtcRoomSuccess");
                }
                this.LIZ.d.LIZIZ();
            }

            @Override // X.C1I5R
            public final void LIZ(IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole) {
                Intrinsics.checkNotNullParameter(rtcUserRole, "rtcUserRole");
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRtcUserRoleChanged, rtcUserRole = ");
                    sb.append(rtcUserRole);
                    interfaceC2381841I5rLIZ.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb));
                }
                this.LIZ.d.LIZ(rtcUserRole);
            }

            @Override // X.C1I5R
            public final void LIZJ(int i) {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRtcError, errorCode = ");
                    sb.append(i);
                    interfaceC2381841I5rLIZ.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb));
                }
                this.LIZ.d.LJII();
            }

            @Override // X.C1I5R
            public final void LJFF(int i) {
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onJoinRtcRoomFailed, errorCode = ");
                    sb.append(i);
                    interfaceC2381841I5rLIZ.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb));
                }
                this.LIZ.d.LIZLLL(false);
            }

            @Override // X.C1I5R
            public final void LIZLLL(String rtcRoomId, String rtcUserId) {
                Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
                Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
                C1E2J.l.getClass();
                InterfaceC2381841I5r interfaceC2381841I5rLIZ = C1E2K.LIZ();
                if (interfaceC2381841I5rLIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onJoinRtcRoomSuccess, rtcRoomId = ");
                    sb.append(rtcRoomId);
                    sb.append(", rtcUserId = ");
                    sb.append(rtcUserId);
                    interfaceC2381841I5rLIZ.LJIILLIIL("ConnectManager", StringBuilderCache.release(sb));
                }
                this.LIZ.d.LIZLLL(true);
            }
        });
    }

    public final void LJFF(long j, long j2, String toUserId, boolean z) throws JSONException {
        if (!LIZJ() || this.f5835m) {
            return;
        }
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        jSONObject.put("is_permit", z);
        C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartLinkInviteReply, jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f5835m = true;
        Single<C941030aUE<Void>> singleLinkMicInviteReply = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).linkMicInviteReply(j, j2, z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e.add(singleLinkMicInviteReply.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS0S1110300_52(j, j2, toUserId, z, jCurrentTimeMillis, this, 2), 0), new AConsumerS139S0100000_52((Function1) new ALambdaS0S1110300_52(j, j2, toUserId, z, jCurrentTimeMillis, this, 3), 0)));
    }
}

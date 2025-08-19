package com.bytedance.android.live.liveinteract.revenue.guestlink;

import X.AbstractC307930BvQ;
import X.C0BS0;
import X.C0C8G;
import X.C0Q6W;
import X.C1417120ms7;
import X.C1621630sBy;
import X.C183P;
import X.C183Q;
import X.C299340BhZ;
import X.C299350Bha;
import X.C299410Bhg;
import X.C299970Bia;
import X.C299980Bib;
import X.C299990Bic;
import X.C307420Bub;
import X.C307490Bui;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312800C7v;
import X.C312970C8m;
import X.C313820CBt;
import X.InterfaceC1702506eq;
import X.InterfaceC299080Bh9;
import X.InterfaceC300000Bid;
import X.InterfaceC309940Byf;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.base.model.message.guestlink.ILinkmicGuestLinkMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.revenue.guestlink.GuestLinkWidget;
import com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForAudience;
import com.bytedance.android.live.liveinteract.revenue.guestlink.dialog.GuestLinkMainPageDialogForLinker;
import com.bytedance.android.live.liveinteract.revenue.guestlink.model.GuestLinkJsbType;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.livelink.api.guestlink.model.ChannelFinishReason;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class GuestLinkWidget extends AbstractC307930BvQ implements InterfaceC300000Bid {
    public GuestLinkMainPageDialogForLinker b;
    public GuestLinkMainPageDialogForAudience c;
    public boolean d;
    public int f;
    public String g;
    public LiveDialog i;
    public final CompositeDisposable a = new CompositeDisposable();
    public int e = 2;
    public final C299340BhZ h = new C299350Bha() { // from class: X.0BhZ
        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LJIIIZ() {
            ALogger.i("GuestLinkWidget", "onBothJoinRtcRoomSuccess");
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void onInitSuccess() {
            ALogger.i("GuestLinkWidget", "onInitSuccess");
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LJFF() {
            ALogger.e("GuestLinkWidget", "onInitFailed");
            this.LIZ.Kg("onInitFailed", true);
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LJIJ() {
            ALogger.e("GuestLinkWidget", "onSelfConnectionStateLostOrFailed");
            this.LIZ.Kg("onSelfConnectionStateLostOrFailed", true);
        }

        @Override // X.C299350Bha, X.InterfaceC299550Bhu
        public final void onCountDownEnd() {
            super.onCountDownEnd();
            ALogger.i("GuestLinkWidget", "onCountDownEnd");
            this.LIZ.Kg("onCountDownEnd", true);
            this.LIZ.Jg("onCountDownEnd");
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LJIJJ(String rtcRoomId) {
            Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
            ALogger.i("GuestLinkWidget", "onSelfLeaveRtcRoomSuccess");
            C299130BhE.LIZIZ(rtcRoomId);
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LIZ(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRemoteRtcUserJoined, rtcUserId: ");
            sb.append(str);
            ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
        }

        @Override // X.C299350Bha
        public final void LJIL(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelfLeaveRtcRoomFailed: ");
            sb.append(i);
            ALogger.e("GuestLinkWidget", StringBuilderCache.release(sb));
            C299130BhE.LIZIZ("");
        }

        @Override // X.C299350Bha
        public final void LJJ(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelfRtcError, errorCode: ");
            sb.append(i);
            ALogger.e("GuestLinkWidget", StringBuilderCache.release(sb));
        }

        /* JADX WARN: Type inference failed for: r1v6, types: [X.0BhB] */
        @Override // X.C299350Bha, X.InterfaceC299490Bho
        public final void LJI(ILinkmicGuestLinkMessage msg) throws JSONException {
            String str;
            String str2;
            int videoCaptureDevice;
            C0CBI c0cbiLJLJLJ;
            InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
            LiveCore liveCore;
            LiveCore.Builder builder;
            Intrinsics.checkNotNullParameter(msg, "msg");
            final GuestLinkWidget guestLinkWidget = this.LIZ;
            guestLinkWidget.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLinkmicGuestLinkMessage, msgType: ");
            sb.append(msg.b);
            ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
            int i = msg.b;
            if (i == ILinkmicGuestLinkMessage.LinkChannelMessageType.LinkmicGuestLink_JoinLinkedChannel.getValue()) {
                GuestLinkMainPageDialogForAudience guestLinkMainPageDialogForAudience = guestLinkWidget.c;
                if (guestLinkMainPageDialogForAudience != null) {
                    guestLinkMainPageDialogForAudience.dismissAndLeaveChannel();
                }
                final ILinkmicGuestLinkMessage.ILinkmicGuestLinkJoinLinkedChannelContent iLinkmicGuestLinkJoinLinkedChannelContent = msg.h;
                if (iLinkmicGuestLinkJoinLinkedChannelContent != null) {
                    String channelId = String.valueOf(iLinkmicGuestLinkJoinLinkedChannelContent.b);
                    String msgId = String.valueOf(msg.getMessageId());
                    Intrinsics.checkNotNullParameter(channelId, "channelId");
                    Intrinsics.checkNotNullParameter(msgId, "msgId");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("channel_id", channelId);
                    jSONObject.put("msg_id", msgId);
                    C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerLink, "guest_link_join_linked_channel_msg_receive", 0, null, jSONObject, 88);
                    guestLinkWidget.d = C0C7H.LJIIJ().LJIIL();
                    guestLinkWidget.e = C0C7H.LJIIJ().LJI;
                    C0C8G c0c8g = (C0C8G) guestLinkWidget.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
                    if (c0c8g != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null && (builder = liveCore.getBuilder()) != null) {
                        videoCaptureDevice = builder.getVideoCaptureDevice();
                    } else {
                        videoCaptureDevice = 0;
                    }
                    guestLinkWidget.f = videoCaptureDevice;
                    final ?? r1 = new InterfaceC299400Bhf() { // from class: X.0BhB
                        @Override // X.InterfaceC299400Bhf
                        public final void LIZ() throws JSONException {
                            int i2;
                            ALogger.i("GuestLinkWidget", "leaveMultiLinkRoom success");
                            String channelId2 = String.valueOf(iLinkmicGuestLinkJoinLinkedChannelContent.b);
                            Intrinsics.checkNotNullParameter(channelId2, "channelId");
                            String str3 = "";
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("channel_id", channelId2);
                            jSONObject2.put("error", "");
                            MultiTraceData$TraceBusiness multiTraceData$TraceBusiness = MultiTraceData$TraceBusiness.GuestLink;
                            MultiTraceData$TraceEvent multiTraceData$TraceEvent = MultiTraceData$TraceEvent.GuestLinkerLink;
                            C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, "guest_link_linkmic_leave_call", 0, null, jSONObject2, 88);
                            GuestLinkWidget guestLinkWidget2 = guestLinkWidget;
                            ILinkmicGuestLinkMessage.ILinkmicGuestLinkJoinLinkedChannelContent iLinkmicGuestLinkJoinLinkedChannelContent2 = iLinkmicGuestLinkJoinLinkedChannelContent;
                            guestLinkWidget2.getClass();
                            ALogger.i("GuestLinkWidget", "showMainPageForLinker");
                            if (C0Q6W.LJJIL().LJJIFFI) {
                                i2 = 2;
                            } else {
                                i2 = guestLinkWidget2.e;
                            }
                            guestLinkWidget2.g = iLinkmicGuestLinkJoinLinkedChannelContent2.c;
                            String channelId3 = String.valueOf(iLinkmicGuestLinkJoinLinkedChannelContent2.b);
                            String str4 = guestLinkWidget2.g;
                            if (str4 == null) {
                                str4 = "";
                            }
                            System.currentTimeMillis();
                            Intrinsics.checkNotNullParameter(channelId3, "channelId");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("channel_id", channelId3);
                            jSONObject3.put("rtc_extra_info", str4);
                            C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, "guest_link_join_rtc_room", 0, null, jSONObject3, 88);
                            InterfaceC299080Bh9 interfaceC299080Bh9Ig = guestLinkWidget2.Ig();
                            if (interfaceC299080Bh9Ig != null) {
                                long jLJJJJZ = C309430Bxq.LJJJJZ();
                                long j = iLinkmicGuestLinkJoinLinkedChannelContent2.b;
                                int i3 = guestLinkWidget2.f;
                                String str5 = guestLinkWidget2.g;
                                if (str5 != null) {
                                    str3 = str5;
                                }
                                interfaceC299080Bh9Ig.LJFF(jLJJJJZ, j, i2, i3, str3, iLinkmicGuestLinkJoinLinkedChannelContent2.d, iLinkmicGuestLinkJoinLinkedChannelContent2.f, true);
                            }
                            GuestLinkMainPageDialogForLinker guestLinkMainPageDialogForLinker = guestLinkWidget2.b;
                            if (guestLinkMainPageDialogForLinker != null) {
                                guestLinkMainPageDialogForLinker.dismiss();
                            }
                            C299090BhA c299090BhA = GuestLinkMainPageDialogForLinker.Companion;
                            InterfaceC299080Bh9 interfaceC299080Bh9Ig2 = guestLinkWidget2.Ig();
                            long j2 = iLinkmicGuestLinkJoinLinkedChannelContent2.b;
                            long j3 = iLinkmicGuestLinkJoinLinkedChannelContent2.e;
                            long j4 = iLinkmicGuestLinkJoinLinkedChannelContent2.f;
                            IVoiceLiveTheme iVoiceLiveTheme = iLinkmicGuestLinkJoinLinkedChannelContent2.h;
                            c299090BhA.getClass();
                            GuestLinkMainPageDialogForLinker guestLinkMainPageDialogForLinker2 = new GuestLinkMainPageDialogForLinker(guestLinkWidget2);
                            guestLinkMainPageDialogForLinker2.updateInitParams(interfaceC299080Bh9Ig2, j2, j3, j4, iVoiceLiveTheme);
                            guestLinkWidget2.b = guestLinkMainPageDialogForLinker2;
                            Context context = guestLinkWidget2.context;
                            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                            guestLinkMainPageDialogForLinker2.show(supportFragmentManager, "GuestLinkMainPageDialogForLinker");
                        }
                    };
                    MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0Bhb
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r1v2, types: [X.0Bhc] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("leaveMultiLinkRoom, isGuest: ");
                            sb2.append(zLJIIL);
                            ALogger.i("MultiLinkRoomUtils", StringBuilderCache.release(sb2));
                            if (zLJIIL) {
                                final InterfaceC299400Bhf interfaceC299400Bhf = r1;
                                C299390Bhe.LIZ = new InterfaceC1698806eF() { // from class: X.0Bhc
                                    @Override // X.InterfaceC1698806eF
                                    public final void onChanged(Object obj) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("leaveMultiLinkRoom, linkPlayerState onChanged: ");
                                        sb3.append(obj);
                                        ALogger.i("MultiLinkRoomUtils", StringBuilderCache.release(sb3));
                                        if (!C0C7H.LJIIJ().LJIIL()) {
                                            ALogger.i("MultiLinkRoomUtils", "leaveMultiLinkRoom success");
                                            final InterfaceC299400Bhf interfaceC299400Bhf2 = interfaceC299400Bhf;
                                            MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0Bhd
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    InterfaceC299400Bhf interfaceC299400Bhf3 = interfaceC299400Bhf2;
                                                    if (interfaceC299400Bhf3 != null) {
                                                        interfaceC299400Bhf3.LIZ();
                                                    }
                                                }
                                            }, 1000L);
                                            C0C7H.LJIIJ().LJIIIZ(C299390Bhe.LIZ);
                                            C299390Bhe.LIZ = null;
                                        }
                                    }
                                };
                                C0C7H.LJIIJ().LJI(C299390Bhe.LIZ);
                                int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
                                if (C270180Abd.LIZ(linkMode, 32)) {
                                    InterfaceC309940Byf.o2.getClass();
                                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                                    if (interfaceC309940ByfLIZ != null) {
                                        interfaceC309940ByfLIZ.S7(205, false, false, null);
                                        return;
                                    }
                                    return;
                                }
                                if (!C270180Abd.LIZ(linkMode, 8)) {
                                    return;
                                }
                                IVoiceChatGuestService.Companion.getClass();
                                IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                                if (iVoiceChatGuestServiceLIZ == null) {
                                    return;
                                }
                                iVoiceChatGuestServiceLIZ.disconnect(205, false, false, false, null);
                                return;
                            }
                            InterfaceC299400Bhf interfaceC299400Bhf2 = r1;
                            if (interfaceC299400Bhf2 == null) {
                                return;
                            }
                            interfaceC299400Bhf2.LIZ();
                        }
                    });
                    return;
                }
                return;
            }
            String str3 = "";
            if (i == ILinkmicGuestLinkMessage.LinkChannelMessageType.LinkmicGuestLink_ChannelFinish.getValue()) {
                guestLinkWidget.Kg("LinkmicGuestLink_ChannelFinish", true);
                guestLinkWidget.Jg("LinkmicGuestLink_ChannelFinish");
                String strValueOf = String.valueOf(msg.getMessageId());
                C2520309nS c2520309nS = msg.i;
                if (c2520309nS != null && (str2 = c2520309nS.c) != null) {
                    str3 = str2;
                }
                C299130BhE.LIZLLL(strValueOf, "LinkmicGuestLink_ChannelFinish", str3);
                return;
            }
            if (i != ILinkmicGuestLinkMessage.LinkChannelMessageType.LinkmicGuestLink_Finish.getValue()) {
                return;
            }
            guestLinkWidget.Kg("LinkmicGuestLink_Finish", true);
            guestLinkWidget.Jg("LinkmicGuestLink_Finish");
            String strValueOf2 = String.valueOf(msg.getMessageId());
            C2520309nS c2520309nS2 = msg.i;
            if (c2520309nS2 != null && (str = c2520309nS2.c) != null) {
                str3 = str;
            }
            C299130BhE.LIZLLL(strValueOf2, "LinkmicGuestLink_Finish", str3);
        }

        @Override // X.C299350Bha, X.InterfaceC299660Bi5
        public final void LJIILIIL(long j, Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            ALogger.e("GuestLinkWidget", "onFinishChanneFailed", throwable);
            super.LJIILIIL(j, throwable);
            this.LIZ.Kg("onFinishChanneFailed", true);
        }

        @Override // X.C299350Bha, X.InterfaceC299670Bi6
        public final void LJIILJJIL(long j, C12M5<? extends C2521009nZ> response) {
            Intrinsics.checkNotNullParameter(response, "response");
            super.LJIILJJIL(j, response);
            ALogger.i("GuestLinkWidget", "onLeaveChannelSuccess");
            this.LIZ.Jg("onLeaveChannelSuccess");
        }

        @Override // X.C299350Bha, X.InterfaceC299570Bhw
        public final void LLFII(long j, Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            super.LLFII(j, throwable);
            ALogger.e("GuestLinkWidget", "onJoinChannelFailed", throwable);
            this.LIZ.Kg("onJoinChannelFailed", true);
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LIZJ(String rtcRoomId, String rtcUserId) {
            Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
            Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelfJoinRtcRoomSuccess, rtcRoomId: ");
            sb.append(rtcRoomId);
            sb.append(", rtcUserId: ");
            sb.append(rtcUserId);
            ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
            System.currentTimeMillis();
            C299130BhE.LIZ(rtcRoomId, "");
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LJIIL(String rtcRoomId, int i) {
            Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelfJoinRtcRoomFailed: ");
            sb.append(i);
            ALogger.e("GuestLinkWidget", StringBuilderCache.release(sb));
            this.LIZ.Kg("onSelfJoinRtcRoomFailed", true);
            String strValueOf = String.valueOf(i);
            System.currentTimeMillis();
            C299130BhE.LIZ(rtcRoomId, strValueOf);
        }

        @Override // X.C299350Bha, X.InterfaceC299510Bhq
        public final void LJIIZILJ(String str, int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRemoteRtcUserLeave, rtcUserId: ");
            sb.append(str);
            sb.append(", reason:");
            sb.append(i);
            ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
            this.LIZ.Kg("onRemoteRtcUserLeave", true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.C299350Bha, X.InterfaceC299570Bhw
        public final void LLZZ(long j, C12M5<? extends IGuestLinkJoinLinkedChannelResponse> response) throws JSONException {
            String string;
            Intrinsics.checkNotNullParameter(response, "response");
            super.LLZZ(j, response);
            ALogger.i("GuestLinkWidget", "onJoinChannelSuccess");
            IGuestLinkChannelInfo iGuestLinkChannelInfo = ((IGuestLinkJoinLinkedChannelResponse) response.LIZJ).b;
            if (iGuestLinkChannelInfo == null || (string = Long.valueOf(iGuestLinkChannelInfo.d).toString()) == null) {
                string = "";
            }
            String roomId = String.valueOf(C309430Bxq.LJJJJZ());
            int i = this.LIZ.e;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel_id", string);
            jSONObject.put("room_id", roomId);
            jSONObject.put("link_type", i);
            jSONObject.put("duration", jCurrentTimeMillis);
            C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerLink, "guest_link_join_linked_channel_api_call", 0, null, jSONObject, 88);
        }

        @Override // X.C299350Bha, X.InterfaceC299540Bht
        public final void LJIJI(long j, Throwable throwable, long j2) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            ALogger.e("GuestLinkWidget", "onEnterChannelFailed", throwable);
            super.LJIJI(j, throwable, j2);
        }

        @Override // X.C299350Bha, X.InterfaceC299660Bi5
        public final void LJII(long j, String requestSource, C12M5<? extends C2520809nX> response) {
            Intrinsics.checkNotNullParameter(requestSource, "requestSource");
            Intrinsics.checkNotNullParameter(response, "response");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFinishChannelSuccess, requestSource: ");
            sb.append(requestSource);
            ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
            super.LJII(j, requestSource, response);
            this.LIZ.Kg("onFinishChanneSuccess", true);
            if (Intrinsics.areEqual(ChannelFinishReason.ANCHOR.getRequestSource(), requestSource)) {
                ToastUtil.centerToast(R.string.__res_0x7f1199df);
                return;
            }
            if (Intrinsics.areEqual(ChannelFinishReason.CLIENT_TIME_OUT.getRequestSource(), requestSource)) {
                ToastUtil.centerToast(R.string.__res_0x7f1199e2);
            } else if (Intrinsics.areEqual(ChannelFinishReason.SELF_RTC_EXCEPTION.getRequestSource(), requestSource)) {
                ToastUtil.centerToast(R.string.__res_0x7f1199e1);
            } else {
                if (!Intrinsics.areEqual(ChannelFinishReason.REMOTE_USER_LEAVE.getRequestSource(), requestSource)) {
                    return;
                }
                ToastUtil.centerToast(R.string.__res_0x7f1199e0);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.C299350Bha, X.InterfaceC299540Bht
        public final void LJIIJ(long j, C12M5<? extends IGuestLinkEnterChannelResponse> response, long j2) {
            Intrinsics.checkNotNullParameter(response, "response");
            super.LJIIJ(j, response, j2);
            ALogger.i("GuestLinkWidget", "onEnterChannelSuccess");
            if (j2 == 3) {
                GuestLinkWidget guestLinkWidget = this.LIZ;
                IGuestLinkEnterChannelResponse enterChannelResponse = (IGuestLinkEnterChannelResponse) response.LIZJ;
                guestLinkWidget.getClass();
                ALogger.i("GuestLinkWidget", "showMainPageForAudience");
                GuestLinkMainPageDialogForAudience guestLinkMainPageDialogForAudience = guestLinkWidget.c;
                if (guestLinkMainPageDialogForAudience != null) {
                    guestLinkMainPageDialogForAudience.dismiss();
                }
                C298950Bgw c298950Bgw = GuestLinkMainPageDialogForAudience.Companion;
                InterfaceC299080Bh9 interfaceC299080Bh9Ig = guestLinkWidget.Ig();
                DataCenter dataCenter = guestLinkWidget.dataCenter;
                c298950Bgw.getClass();
                Intrinsics.checkNotNullParameter(enterChannelResponse, "enterChannelResponse");
                GuestLinkMainPageDialogForAudience guestLinkMainPageDialogForAudience2 = new GuestLinkMainPageDialogForAudience(guestLinkWidget);
                guestLinkMainPageDialogForAudience2.updateInitParams(interfaceC299080Bh9Ig, enterChannelResponse, dataCenter);
                guestLinkWidget.c = guestLinkMainPageDialogForAudience2;
                Context context = guestLinkWidget.context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                guestLinkMainPageDialogForAudience2.show(supportFragmentManager, "GuestLinkMainPageDialogForAudience");
            }
        }
    };

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        return null;
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        return false;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
    }

    @Override // X.InterfaceC300000Bid
    public final C299410Bhg LJIJJLI() {
        InterfaceC299080Bh9 interfaceC299080Bh9Ig = Ig();
        if (interfaceC299080Bh9Ig != null) {
            return interfaceC299080Bh9Ig.LJIJJLI();
        }
        return null;
    }

    public final InterfaceC299080Bh9 Ig() {
        C0C8G c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g != null) {
            return c0c8g.DD();
        }
        return null;
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199d4);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(37, strLJJIII);
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        LiveDialog liveDialog;
        ALogger.i("GuestLinkWidget", "onDestroy");
        super.onDestroy();
        Kg("onDestroy", false);
        Jg("onDestroy");
        LiveDialog liveDialog2 = this.i;
        if (liveDialog2 != null && liveDialog2.isShowing() && (liveDialog = this.i) != null) {
            liveDialog.dismiss();
        }
        this.a.clear();
        InterfaceC299080Bh9 interfaceC299080Bh9Ig = Ig();
        if (interfaceC299080Bh9Ig != null) {
            interfaceC299080Bh9Ig.LIZJ(this.h);
        }
        this.dataCenter.lambda$put$1("data_guest_link_changed_list", null);
    }

    public static void Lg() {
        ALogger.i("GuestLinkWidget", "onApplyTalkRoom");
        C312970C8m c312970C8m = new C312970C8m(-1, 117, LinkApplyType.GUEST_LINK_AGAIN.getValue(), 0, LinkMatchType.NONE, false, "", "guest_link_again", 0, 0, 0, false, false, 0, null, null, 0, 261888);
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            ALogger.i("GuestLinkWidget", "onApplyTalkRoom, voiceTalkRoom");
            iVoiceChatGuestServiceLIZ.apply(c312970C8m);
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            ALogger.i("GuestLinkWidget", "onApplyTalkRoom, videoTalkRoom");
            interfaceC309940ByfLIZ.apply(c312970C8m);
        }
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Room currentRoom;
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        C299410Bhg c299410BhgLJIJJLI;
        PublishSubject publishSubject;
        Disposable disposableSubscribe;
        ALogger.i("GuestLinkWidget", "onCreate");
        super.onCreate();
        InterfaceC299080Bh9 interfaceC299080Bh9Ig = Ig();
        if (interfaceC299080Bh9Ig != null) {
            interfaceC299080Bh9Ig.LIZLLL(this.h, false);
        }
        Pair pairLIZ = C183P.LIZ(GuestLinkWidget$initDataContext$pair$1.INSTANCE);
        C299980Bib c299980Bib = (C299980Bib) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c299980Bib.b.LIZ(c299980Bib, C299980Bib.e[0])).LIZLLL(this);
        C183Q.LIZ(C0BS0.class, c299980Bib);
        this.a.add((Disposable) pairLIZ.getSecond());
        InterfaceC299080Bh9 interfaceC299080Bh9Ig2 = Ig();
        if (interfaceC299080Bh9Ig2 != null && (c299410BhgLJIJJLI = interfaceC299080Bh9Ig2.LJIJJLI()) != null && (publishSubject = c299410BhgLJIJJLI.LJ) != null && (disposableSubscribe = publishSubject.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 49), BalanceExecutionNormalLow.ID), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(111), BalanceExecutionNormalLow.ID))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
        if (!C309430Bxq.LJIIL() && C0Q6W.LJJIL().LIZIZ && (currentRoom = C309360Bxj.LJIIJJI(this).getCurrentRoom()) != null && (linkerDetail = currentRoom.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(37L)) {
            ALogger.i("GuestLinkWidget", "onEnterRoom, show guest link open toast");
            String strLJJIII = C0Q6W.LJJIL().LJIIJ;
            if (strLJJIII == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199dc);
            }
            ToastUtil.centerToast(strLJJIII);
        }
    }

    public final void Jg(String str) {
        GuestLinkMainPageDialogForAudience guestLinkMainPageDialogForAudience = this.c;
        if (guestLinkMainPageDialogForAudience != null && guestLinkMainPageDialogForAudience.isShowing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideMainPageForAudience, source: ");
            sb.append(str);
            ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
            GuestLinkMainPageDialogForAudience guestLinkMainPageDialogForAudience2 = this.c;
            if (guestLinkMainPageDialogForAudience2 != null) {
                guestLinkMainPageDialogForAudience2.dismiss();
            }
            this.c = null;
        }
    }

    @Override // X.InterfaceC300000Bid
    public final void k5(JsonObject jsonObject) throws NumberFormatException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bizExtUpdate, extraInfo: ");
        sb.append(jsonObject);
        ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
        try {
            String asString = jsonObject.get("type").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = asString.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            int i = C299970Bia.LIZ[GuestLinkJsbType.valueOf(upperCase).ordinal()];
            if (i != 1) {
                if (i == 2) {
                    JsonObject asJsonObject = jsonObject.getAsJsonObject("response");
                    int asInt = asJsonObject.getAsJsonObject("raw").get("status_code").getAsInt();
                    String string = asJsonObject.getAsJsonObject("raw").get(MiPushMessage.KEY_EXTRA).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String asString2 = asJsonObject.getAsJsonObject("raw").getAsJsonObject("data").get("prompts").getAsString();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleServerException: errorCode: ");
                    sb2.append(asInt);
                    sb2.append(", extra: ");
                    sb2.append(string);
                    sb2.append(", prompt: ");
                    sb2.append(asString2);
                    ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb2));
                    if (asInt != 30010 && asInt != 4004272) {
                        return;
                    }
                    ApiServerException apiServerException = new ApiServerException(asInt);
                    apiServerException.setExtra(string);
                    apiServerException.setPrompt(asString2);
                    new C1417120ms7(2, AFLambdaS302S0000000_6.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), AFLambdaS302S0000000_6.get$arr$(148)).LIZJ(apiServerException);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            String asString3 = jsonObject.get("channel_id_str").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
            long j = Long.parseLong(asString3);
            InterfaceC299080Bh9 interfaceC299080Bh9Ig = Ig();
            if (interfaceC299080Bh9Ig != null) {
                interfaceC299080Bh9Ig.enterChannel(C309430Bxq.LJJJJZ(), 0L, j, 3L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gue4.gue15", "bizext1u", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("GuestLinkWidget", "bizExtUpdate, parse error", e);
        }
    }

    public final void Kg(String str, boolean z) {
        GuestLinkMainPageDialogForLinker guestLinkMainPageDialogForLinker = this.b;
        if (guestLinkMainPageDialogForLinker != null && guestLinkMainPageDialogForLinker.isShowing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideMainPageForLinker, source: ");
            sb.append(str);
            sb.append(", needApplyTalkRoom: ");
            sb.append(z);
            ALogger.i("GuestLinkWidget", StringBuilderCache.release(sb));
            GuestLinkMainPageDialogForLinker guestLinkMainPageDialogForLinker2 = this.b;
            if (guestLinkMainPageDialogForLinker2 != null) {
                guestLinkMainPageDialogForLinker2.dismiss();
            }
            this.b = null;
            if (z) {
                C299980Bib.d.getClass();
                C299410Bhg c299410BhgLIZIZ = C299990Bic.LIZIZ();
                if (c299410BhgLIZIZ != null) {
                    c299410BhgLIZIZ.LIZIZ = false;
                }
                if (!C309430Bxq.LJIIL()) {
                    if (!this.d) {
                        ALogger.i("GuestLinkWidget", "applyTalkRoom return, cause: IsGuestBeforeJoinChannel false");
                        return;
                    }
                    this.d = false;
                    if (((Boolean) C0Q6W.D1.getValue(null, C0Q6W.LIZ[365])).booleanValue()) {
                        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0BUb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ALogger.i("GuestLinkWidget", "applyTalkRoom");
                                String strLJJIII = C0Q6W.LJJIL().LJIIZILJ;
                                if (strLJJIII == null) {
                                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199d5);
                                }
                                String strLJJIII2 = C0Q6W.LJJIL().LJIJ;
                                if (strLJJIII2 == null) {
                                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1199d6);
                                }
                                String strLJJIII3 = C0Q6W.LJJIL().LJIJI;
                                if (strLJJIII3 == null) {
                                    strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f1199d7);
                                }
                                GuestLinkWidget guestLinkWidget = this.a;
                                LiveDialog.Builder builder = new LiveDialog.Builder(guestLinkWidget.context, 0);
                                builder.LIZ.LIZJ = strLJJIII;
                                builder.LJ(16.0f);
                                builder.LIZJ(0, strLJJIII2, new ACListenerS535S0100000_6(this.a, 32));
                                builder.LIZJ(1, strLJJIII3, new ACListenerS535S0100000_6(this.a, 33));
                                guestLinkWidget.i = builder.LIZ();
                                LiveDialog liveDialog = this.a.i;
                                if (liveDialog != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveDialog);
                                }
                            }
                        });
                    } else {
                        Lg();
                    }
                }
            }
        }
    }
}

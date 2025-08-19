package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.RedPacketSuccessEvent;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.fund.redpacket.def.RedPacketType;
import com.ss.android.ugc.aweme.fund.redpacket.model.FavourRpEffectInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketPaymentInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendResponse;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model.RedPacketRecvCondition;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model.VideoRedPacketSendParams;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.1AYJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYJ {
    public static int LIZJ;
    public static boolean LIZLLL;
    public static String LJ;
    public static final RunnableC2185161AXf LJII;
    public static final TransmitHandler LJIIIIZZ;
    public static final AtomicBoolean LJIIIZ;
    public static String LJIIJ;
    public static final C2185171AXg LJIIJJI;
    public static final C1AYL LJIIL;
    public static final C1AYF LJIILIIL;
    public static final C1AYG LJIILJJIL;
    public static final C1AYJ LIZ = new C1AYJ();
    public static final String LIZIZ = "RedPacketSendUtils";
    public static long LJFF = -1;
    public static String LJI = "";

    public static String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("teaSource: ");
        sb.append(LJI);
        sb.append(", conversationType: ");
        sb.append(LIZJ);
        sb.append(", isFansCreatorRedPacket: ");
        sb.append(LIZLLL);
        sb.append(", videoItemId: ");
        String str = LJ;
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append(", invokeTime: ");
        sb.append(LJFF);
        return StringBuilderCache.release(sb);
    }

    public static void LJII() {
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeTask() invoke time: ");
        sb.append(System.currentTimeMillis());
        sb.append(' ');
        sb.append(LIZJ());
        C0MRZ.LIZJ(str, StringBuilderCache.release(sb));
        RunnableC2185161AXf runnableC2185161AXf = LJII;
        if (runnableC2185161AXf != null) {
            QmiHandler.removeCallbacks2(LJIIIIZZ, runnableC2185161AXf);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1AYG] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1AXg] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1AYL] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1AYF] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RedPacketSendUtils_<clinit>_handler");
        LJIIIIZZ = transmitHandler;
        LJIIIZ = new AtomicBoolean(false);
        LJIIJ = "";
        LJII = RunnableC2185161AXf.a;
        LJIIJJI = new JsEventSubscriber() { // from class: X.1AXg
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String str = C1AYJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive AWERedPacketSendClose ");
                final C1AYJ c1ayj = C1AYJ.LIZ;
                c1ayj.getClass();
                sb.append(C1AYJ.LIZJ());
                C0MRZ.LIZJ(str, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invokeTask() invoke time: ");
                sb2.append(System.currentTimeMillis());
                sb2.append(' ');
                sb2.append(C1AYJ.LIZJ());
                C0MRZ.LIZJ(str, StringBuilderCache.release(sb2));
                RunnableC2185161AXf runnableC2185161AXf = C1AYJ.LJII;
                if (runnableC2185161AXf != null) {
                    C1AYJ.LJIIIIZZ.postDelayed(runnableC2185161AXf, 300L);
                } else {
                    C1AYJ.LJIIIIZZ.postDelayed(new Runnable() { // from class: X.1AXh
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1ayj.getClass();
                            C1AYJ.LJI();
                        }
                    }, 300L);
                }
            }
        };
        LJIIL = new JsEventSubscriber() { // from class: X.1AYL
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                AtomicBoolean atomicBoolean = C1AYJ.LJIIIZ;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    String str = C1AYJ.LJI;
                    C1AYJ c1ayj = C1AYJ.LIZ;
                    long j = C1AYJ.LJFF;
                    int i = C1AYJ.LIZJ;
                    boolean z = C1AYJ.LIZLLL;
                    String str2 = C1AYJ.LJ;
                    c1ayj.getClass();
                    C1AYN.LJIJJLI("wallet_rd_redpacket_send_lynx_loaded", str, C1AYJ.LIZ(j, str2, z, true, i));
                    String str3 = C1AYJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive AWERedPacketSendLoaded ");
                    sb.append(C1AYJ.LIZJ());
                    C0MRZ.LIZJ(str3, StringBuilderCache.release(sb));
                }
            }
        };
        LJIILIIL = new JsEventSubscriber() { // from class: X.1AYF
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                String string;
                boolean z;
                int redPacketType;
                String emojiSourceName;
                Integer numValueOf;
                String strLJIILIIL;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1AYJ.LIZ.getClass();
                C1AYJ.LJII();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                XReadableMap params = jsEvent.getParams();
                String str = "";
                if (params == null || (string = params.getString("task_info")) == null) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    linkedHashMap.put("task_info", string);
                }
                EventBusWrapper.post(new RedPacketSuccessEvent("send", linkedHashMap));
                final RedPacketSendResponse redPacketSendResponseLJ = C1AYJ.LJ(jsEvent);
                final C1AYI c1ayiLIZLLL = C1AYJ.LIZLLL(jsEvent);
                if (ABManager.getInstance().getIntValue(true, "awepay_red_packet_fake_msg", 31744, 0) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Map map = null;
                if (!z && c1ayiLIZLLL != null && redPacketSendResponseLJ != null) {
                    RedPacketContent redPacketContent = new RedPacketContent();
                    if (C1AYJ.LIZLLL) {
                        redPacketContent.setType(7401);
                    }
                    redPacketContent.setTitle(redPacketSendResponseLJ.LJJLIIIJLJLI());
                    String title = redPacketContent.getTitle();
                    if (title == null || title.length() == 0) {
                        redPacketContent.setTitle(c1ayiLIZLLL.LJIILJJIL());
                    }
                    redPacketContent.setOpenCommand(c1ayiLIZLLL.LJIIJJI());
                    redPacketContent.setOpenMode(c1ayiLIZLLL.LJIIL());
                    RedPacketPaymentInfo redPacketPaymentInfoLJJLIIJ = redPacketSendResponseLJ.LJJLIIJ();
                    if (redPacketPaymentInfoLJJLIIJ != null) {
                        redPacketContent.setOrderNo(redPacketPaymentInfoLJJLIIJ.getOrderNumber());
                        redPacketContent.setRedPacketNo(redPacketPaymentInfoLJJLIIJ.getRedPacketNumber());
                        redPacketContent.setRedPacketType(redPacketPaymentInfoLJJLIIJ.getRedPacketType());
                        redPacketContent.setCoverId(c1ayiLIZLLL.LJFF());
                        redPacketContent.setCoverUrl(c1ayiLIZLLL.LJIIIIZZ());
                        redPacketContent.setCoverType(c1ayiLIZLLL.LJII());
                        redPacketContent.setCoverSubTitle(c1ayiLIZLLL.LJI());
                        InterfaceC557060LmH.LIZ.getClass();
                        C0MPA.LIZ();
                        final Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
                        C1AYX c1ayx = RedPacketType.Companion;
                        RedPacketPaymentInfo redPacketPaymentInfoLJJLIIJ2 = redPacketSendResponseLJ.LJJLIIJ();
                        if (redPacketPaymentInfoLJJLIIJ2 != null) {
                            numValueOf = Integer.valueOf(redPacketPaymentInfoLJJLIIJ2.getRedPacketType());
                        } else {
                            numValueOf = null;
                        }
                        c1ayx.getClass();
                        if (C1AYX.LIZ(numValueOf) && (strLJIILIIL = c1ayiLIZLLL.LJIILIIL()) != null && (!StringsKt__StringsKt.isBlank(strLJIILIIL))) {
                            redPacketContent.setRecvUserIds(GsonUtil.LJIIL(new String[]{strLJIILIIL}));
                        }
                        redPacketContent.setRedPacketChannel(c1ayiLIZLLL.LIZ());
                        C0MRZ.LIZJ(C1AYJ.LIZIZ, "request.type " + c1ayiLIZLLL.LJIILLIIL() + ", " + C1AYJ.LIZJ());
                        if (!C1AYJ.LIZLLL && C1AYX.LJFF(Integer.valueOf(c1ayiLIZLLL.LJIILLIIL()))) {
                            messageBuild.setMsgType(140);
                            redPacketContent.setType(14000);
                        } else {
                            messageBuild.setMsgType(74);
                        }
                        messageBuild.setUuid(c1ayiLIZLLL.LIZJ());
                        messageBuild.setSender(C568800MCl.LIZLLL());
                        messageBuild.setContent(GsonUtil.LJIIJJI(redPacketContent));
                        messageBuild.setSecSender(C568800MCl.LIZJ());
                        messageBuild.setCreatedAt(System.currentTimeMillis());
                        messageBuild.setMsgStatus(1);
                        messageBuild.setConversationType(C1AYJ.LIZJ);
                        Intrinsics.checkNotNull(messageBuild);
                        Runnable runnable = new Runnable() { // from class: X.1AXa
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Message lastMessage;
                                Message messageLJII = C1745320vPT.LIZ().LJII(c1ayiLIZLLL.LIZLLL(), messageBuild.getUuid());
                                if (messageLJII != null) {
                                    String str2 = C1AYJ.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("find real msg ");
                                    C1AYJ.LIZ.getClass();
                                    sb.append(C1AYJ.LIZJ());
                                    C0MRZ.LIZJ(str2, StringBuilderCache.release(sb));
                                    messageBuild.setContent(messageLJII.getContent());
                                    messageBuild.setMsgType(messageLJII.getMsgType());
                                    messageBuild.setExt(messageLJII.getExt());
                                    messageBuild.setLocalExt(messageLJII.getLocalExt());
                                    messageBuild.setMsgId(messageLJII.getMsgId());
                                    messageBuild.setMsgStatus(messageLJII.getMsgStatus());
                                    messageBuild.setIndex(messageLJII.getIndex());
                                    messageBuild.setOrderIndex(messageLJII.getOrderIndex());
                                } else {
                                    String str3 = C1AYJ.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("not find real msg ");
                                    C1AYJ.LIZ.getClass();
                                    sb2.append(C1AYJ.LIZJ());
                                    C0MRZ.LIZJ(str3, StringBuilderCache.release(sb2));
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1ayiLIZLLL.LIZLLL());
                                    if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
                                        Message message = messageBuild;
                                        message.setIndex(lastMessage.getIndex() + 1);
                                        message.setOrderIndex(lastMessage.getOrderIndex() + 1);
                                    } else {
                                        Message message2 = messageBuild;
                                        message2.setIndex(1L);
                                        message2.setOrderIndex(1L);
                                        C0MRZ.LIZIZ(str3, "addRedPacketMessage conversation or lastMessage null");
                                    }
                                }
                                messageBuild.setConversationId(c1ayiLIZLLL.LIZLLL());
                                messageBuild.setConversationShortId(C23435090c.LJI(c1ayiLIZLLL.LJ()));
                                Message message3 = messageBuild;
                                C1AYI request = c1ayiLIZLLL;
                                Intrinsics.checkNotNullParameter(message3, "message");
                                Intrinsics.checkNotNullParameter(request, "request");
                                String strLJIILL = request.LJIILL();
                                String str4 = "";
                                if (strLJIILL == null) {
                                    strLJIILL = "";
                                }
                                EventMapBuilder eventMapBuilderLIZJ = C1AYN.LIZJ(strLJIILL);
                                eventMapBuilderLIZJ.appendParam("message_id", message3.getMsgId());
                                eventMapBuilderLIZJ.appendParam(PushMessageHelper.MESSAGE_TYPE, message3.getMsgType());
                                eventMapBuilderLIZJ.appendParam("message_status", message3.getMsgStatus());
                                String strLIZLLL = request.LIZLLL();
                                if (strLIZLLL != null) {
                                    str4 = strLIZLLL;
                                }
                                C1AYN.LIZ(str4, eventMapBuilderLIZJ);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("wallet_rd_redpacket_send_message", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketLogger", "logSendMessage", "(Lcom/bytedance/im/core/model/Message;Lcom/ss/android/ugc/aweme/fund/redpacket/model/RedPacketSendRequestGson;)V", "0");
                                String str5 = C1AYJ.LIZIZ;
                                StringBuilder sb3 = new StringBuilder("sendPacket msg ");
                                C1AYJ.LIZ.getClass();
                                sb3.append(C1AYJ.LIZJ());
                                sb3.append(" uuid:");
                                sb3.append(messageBuild.getUuid());
                                sb3.append(" status:");
                                sb3.append(messageBuild.getMsgStatus());
                                C0MRZ.LIZJ(str5, sb3.toString());
                            }
                        };
                        if (!CommonExtKt.LJJIZ(messageBuild)) {
                            C1745320vPT.LIZ().LIZJ(messageBuild, runnable, null, null);
                        }
                    } else {
                        C0MRZ.LIZIZ(C1AYJ.LIZIZ, "addMessageByLynx failed for redPacketPaymentInfo invalid");
                    }
                }
                FavourRpEffectInfo favourRpEffectInfoLJJLIIIJLLLLLLLZ = redPacketSendResponseLJ.LJJLIIIJLLLLLLLZ();
                if (favourRpEffectInfoLJJLIIIJLLLLLLLZ != null && (emojiSourceName = favourRpEffectInfoLJJLIIIJLLLLLLLZ.getEmojiSourceName()) != null && emojiSourceName.length() != 0) {
                    C1298230jmM c1298230jmM = new C1298230jmM(emojiSourceName, c1ayiLIZLLL.LIZLLL(), "send", new InterfaceC1297890jlo() { // from class: X.1AYE
                        @Override // X.InterfaceC1297890jlo
                        public final void LJ() {
                        }

                        @Override // X.InterfaceC1297890jlo
                        public final void LIZ(boolean z2) {
                            String orderNumber;
                            int redPacketType2;
                            if (!z2) {
                                RedPacketPaymentInfo redPacketPaymentInfoLJJLIIJ3 = redPacketSendResponseLJ.LJJLIIJ();
                                if (redPacketPaymentInfoLJJLIIJ3 != null) {
                                    orderNumber = redPacketPaymentInfoLJJLIIJ3.getOrderNumber();
                                } else {
                                    orderNumber = null;
                                }
                                RedPacketPaymentInfo redPacketPaymentInfoLJJLIIJ4 = redPacketSendResponseLJ.LJJLIIJ();
                                if (redPacketPaymentInfoLJJLIIJ4 != null) {
                                    redPacketType2 = redPacketPaymentInfoLJJLIIJ4.getRedPacketType();
                                } else {
                                    redPacketType2 = 0;
                                }
                                C1AZ6.LIZ("chat_red_envelope_sender_feel_good", orderNumber, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("redpacket_type", String.valueOf(redPacketType2))), 8);
                            }
                        }
                    });
                    c1298230jmM.LJ = 1;
                    C1298250jmO.LIZIZ(c1298230jmM);
                }
                String str2 = C1AYJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive AWERedPacketSendSuccess ");
                sb.append(C1AYJ.LIZJ());
                C0MRZ.LIZJ(str2, StringBuilderCache.release(sb));
                String str3 = C1AYJ.LJI;
                Map mapLIZ = C1AYJ.LIZ(C1AYJ.LJFF, C1AYJ.LJ, C1AYJ.LIZLLL, false, C1AYJ.LIZJ);
                if (mapLIZ != null) {
                    RedPacketPaymentInfo redPacketPaymentInfoLJJLIIJ3 = redPacketSendResponseLJ.LJJLIIJ();
                    if (redPacketPaymentInfoLJJLIIJ3 != null) {
                        redPacketType = redPacketPaymentInfoLJJLIIJ3.getRedPacketType();
                    } else {
                        redPacketType = -1;
                    }
                    mapLIZ.put("redpacket_type_server", Integer.valueOf(redPacketType));
                    mapLIZ.put("conversation_id", c1ayiLIZLLL.LIZLLL());
                    String strLIZIZ = c1ayiLIZLLL.LIZIZ();
                    if (strLIZIZ != null) {
                        str = strLIZIZ;
                    }
                    mapLIZ.put("chat_type", str);
                    map = mapLIZ;
                }
                C1AYN.LJIJJLI("wallet_rd_redpacket_send_succeed_callback", str3, map);
                C1AYJ.LJI();
            }
        };
        LJIILJJIL = new JsEventSubscriber() { // from class: X.1AYG
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                String orderNumber;
                String orderNumber2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1AYJ.LIZ.getClass();
                C1AYJ.LJII();
                String strLJIIJ = C1AYJ.LIZLLL(jsEvent).LJIIJ();
                String str = "";
                if (strLJIIJ == null) {
                    strLJIIJ = "";
                }
                RedPacketPaymentInfo redPacketPaymentInfoLJJLIIJ = C1AYJ.LJ(jsEvent).LJJLIIJ();
                if (redPacketPaymentInfoLJJLIIJ == null || (orderNumber = redPacketPaymentInfoLJJLIIJ.getOrderNumber()) == null) {
                    orderNumber = "";
                }
                RedPacketRecvCondition redPacketRecvConditionLJIIIZ = C1AYJ.LIZLLL(jsEvent).LJIIIZ();
                if (redPacketRecvConditionLJIIIZ == null) {
                    redPacketRecvConditionLJIIIZ = RedPacketRecvCondition.ONLY_FANS;
                }
                EventBusWrapper.post(new C2185411AYe(strLJIIJ, orderNumber, redPacketRecvConditionLJIIIZ));
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(C1AYJ.LJ);
                if (awemeById != null) {
                    RedPacketPaymentInfo redPacketPaymentInfoLJJLIIJ2 = C1AYJ.LJ(jsEvent).LJJLIIJ();
                    if (redPacketPaymentInfoLJJLIIJ2 != null && (orderNumber2 = redPacketPaymentInfoLJJLIIJ2.getOrderNumber()) != null) {
                        str = orderNumber2;
                    }
                    awemeById.favourRpNo = str;
                }
                String str2 = C1AYJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive AWERedPacketSendSuccess for video ");
                sb.append(C1AYJ.LIZJ());
                C0MRZ.LIZJ(str2, StringBuilderCache.release(sb));
                C1AYN.LJIJJLI("wallet_rd_redpacket_send_succeed_callback", C1AYJ.LJI, C1AYJ.LIZ(C1AYJ.LJFF, C1AYJ.LJ, C1AYJ.LIZLLL, false, C1AYJ.LIZJ));
                C1AYJ.LJI();
            }
        };
    }

    public static void LJI() {
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release() invoke time: ");
        sb.append(System.currentTimeMillis());
        sb.append(' ');
        sb.append(LIZJ());
        C0MRZ.LIZJ(str, StringBuilderCache.release(sb));
        LIZJ = 0;
        LIZLLL = false;
        LJ = null;
        LJFF = -1L;
        LJI = "";
        LJIIIZ.set(false);
        EventCenter.unregisterJsEventSubscriber("AWERedPacketSendClose", LJIIJJI);
        EventCenter.unregisterJsEventSubscriber("AWERedPacketSendSuccess", LJIILIIL);
        EventCenter.unregisterJsEventSubscriber("AWERedPacketSendSuccess", LJIILJJIL);
        EventCenter.unregisterJsEventSubscriber("AWERedPacketSendLoaded", LJIIL);
        TTCJPayUtils.Companion.getInstance().setObserver(null);
    }

    public static C1AYI LIZLLL(Js2NativeEvent js2NativeEvent) {
        String string;
        XReadableMap params = js2NativeEvent.getParams();
        if (params != null) {
            string = params.getString("send_request");
        } else {
            string = null;
        }
        return (C1AYI) GsonUtil.LIZ(string, C1AYI.class);
    }

    public static RedPacketSendResponse LJ(Js2NativeEvent js2NativeEvent) {
        String string;
        XReadableMap params = js2NativeEvent.getParams();
        if (params != null) {
            string = params.getString("send_response");
        } else {
            string = null;
        }
        return (RedPacketSendResponse) GsonUtil.LIZ(string, RedPacketSendResponse.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1440650nU4 LIZIZ(com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams r3, java.lang.String r4) {
        /*
            X.0nU4 r2 = new X.0nU4
            r2.<init>(r4)
            java.lang.String r1 = r3.getTeaSource()
            java.lang.String r0 = "tea_source"
            r2.LIZLLL(r0, r1)
            java.lang.String r1 = "conversation_id"
            java.lang.String r0 = r3.getConversationId()
            r2.LIZLLL(r1, r0)
            boolean r0 = r3.isGroupConversation()
            if (r0 == 0) goto L73
            java.lang.String r1 = "group"
        L1f:
            java.lang.String r0 = "chat_type"
            r2.LIZLLL(r0, r1)
            java.lang.String r1 = "action_id"
            java.lang.String r0 = r3.getConfigId()
            r2.LIZLLL(r1, r0)
            java.lang.String r1 = "chat_user_count"
            int r0 = r3.getGroupMemberCount()
            r2.LIZIZ(r1, r0)
            java.lang.String r1 = "conversation_short_id"
            java.lang.String r0 = r3.getConversationShortId()
            r2.LIZLLL(r1, r0)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "cms_id"
            r2.LIZLLL(r0, r1)
            com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams$FansCreatorRedPacketInfo r0 = r3.getFansCreatorRedPacketInfo()
            if (r0 == 0) goto L71
            boolean r0 = r0.isSendFansRedPacket()
            r1 = 1
            if (r0 != r1) goto L71
        L59:
            java.lang.String r0 = "redpacket_sub_type"
            r2.LIZIZ(r0, r1)
            java.lang.String r1 = "sec_target_uid"
            java.lang.String r0 = r3.getTargetSecUid()
            r2.LIZLLL(r1, r0)
            java.lang.String r1 = "to_user_id"
            java.lang.String r0 = r3.getTargetUid()
            r2.LIZLLL(r1, r0)
            return r2
        L71:
            r1 = 0
            goto L59
        L73:
            java.lang.String r1 = "private"
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AYJ.LIZIZ(com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams, java.lang.String):X.0nU4");
    }

    public final void LJFF(RedPacketSendParams redPacketSendParams, String str, boolean z) throws JSONException {
        int i;
        boolean z2;
        VideoRedPacketSendParams videoRedPacketSendParams;
        String teaSource = redPacketSendParams.getTeaSource();
        if (teaSource == null || teaSource.length() == 0) {
            if (z) {
                teaSource = "selfvideo_page";
            } else {
                teaSource = "babus";
            }
        }
        long j = LJFF;
        if (z) {
            i = 0;
        } else if (redPacketSendParams.isGroupConversation()) {
            i = IMEnum.ConversationType.GROUP_CHAT;
        } else {
            i = IMEnum.ConversationType.SINGLE_CHAT;
        }
        RedPacketSendParams.FansCreatorRedPacketInfo fansCreatorRedPacketInfo = redPacketSendParams.getFansCreatorRedPacketInfo();
        if (fansCreatorRedPacketInfo != null && fansCreatorRedPacketInfo.isSendFansRedPacket()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String videoItemId = null;
        if ((redPacketSendParams instanceof VideoRedPacketSendParams) && (videoRedPacketSendParams = (VideoRedPacketSendParams) redPacketSendParams) != null) {
            videoItemId = videoRedPacketSendParams.getVideoItemId();
        }
        C1AYN.LJIJJLI(str, teaSource, LIZ(j, videoItemId, z2, false, i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r12.isValid() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(android.app.Activity r10, final boolean r11, com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams r12) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AYJ.LJIIIIZZ(android.app.Activity, boolean, com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketSendParams):boolean");
    }

    public static Map LIZ(long j, String str, boolean z, boolean z2, int i) {
        String str2;
        String str3;
        long jCurrentTimeMillis;
        try {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("platform", "android");
            if (!RedPacketUtils.LJIIJJI(RedPacketUtils.LIZ, LJIIJ, null, 2)) {
                str2 = "";
            } else {
                str2 = "2025mango";
            }
            pairArr[1] = TuplesKt.to("params_for_activity", str2);
            pairArr[2] = TuplesKt.to("conversation_type", String.valueOf(i));
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            pairArr[3] = TuplesKt.to("is_fans_creator", str3);
            if (str == null) {
                str = "";
            }
            pairArr[4] = TuplesKt.to("video_item_id", str);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (z2) {
                if (j > 0 && j < System.currentTimeMillis()) {
                    jCurrentTimeMillis = System.currentTimeMillis() - j;
                } else {
                    jCurrentTimeMillis = -1;
                }
                mapMutableMapOf.put("cost_duration", Long.valueOf(jCurrentTimeMillis));
                return mapMutableMapOf;
            }
            return mapMutableMapOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.ut.red50", "bucomlp", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}

package Y;

import X.C1430760nE7;
import X.C1576280r0p;
import X.C1576350r0w;
import X.C1576430r14;
import X.C1578090r3k;
import X.C1578240r3z;
import X.C1578250r40;
import X.C1674706aM;
import X.InterfaceC1576300r0r;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1702406ep;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.profit.privilege.model.danmu.PrivilegeBarrageResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.event.SendBarrageEvent;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.event.SendOGCFixedEmojiEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelChatResponse;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class AConsumerS1S0200200_32 implements Consumer {
    public final int $t;
    public long j2;
    public long j3;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
        }
    }

    public static final void accept$2(AConsumerS1S0200200_32 aConsumerS1S0200200_32, Object obj) {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS1S0200200_32.l0;
        long j = aConsumerS1S0200200_32.j2;
        long j2 = aConsumerS1S0200200_32.j3;
        CommentFlowContext commentFlowContext = (CommentFlowContext) aConsumerS1S0200200_32.l1;
        Throwable th = (Throwable) obj;
        c1576430r14.d = true;
        ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).traceChatFailed(j, "", j2, "", th);
        C1578240r3z.LJ("room_channel_comment", th.getMessage(), th);
        if (c1576430r14.getViewInterface() != 0 && (th instanceof Exception)) {
            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).OT0(commentFlowContext, (Exception) th);
        }
    }

    public static final void accept$0(AConsumerS1S0200200_32 aConsumerS1S0200200_32, Object obj) throws JSONException {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS1S0200200_32.l0;
        long j = aConsumerS1S0200200_32.j2;
        SendOGCFixedEmojiEvent sendOGCFixedEmojiEvent = (SendOGCFixedEmojiEvent) aConsumerS1S0200200_32.l1;
        long j2 = aConsumerS1S0200200_32.j3;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        c1576430r14.getClass();
        c1576430r14.LJJJJLI(sendOGCFixedEmojiEvent.getEmojiId(), SystemClock.uptimeMillis() - j, null, true);
        if (c1576430r14.getViewInterface() == 0) {
            C1578240r3z.LIZLLL("subscribe", "request success but view interface is null");
            return;
        }
        C1578240r3z.LJFF("subscribe");
        IEmojiChatMessage iEmojiChatMessageLIZ = C1576280r0p.LIZ(c1576430r14.f.getId(), (IChatResult) c1430760nE7.data);
        iEmojiChatMessageLIZ.setEmojiId(Long.valueOf(sendOGCFixedEmojiEvent.getEmojiId()));
        iEmojiChatMessageLIZ.setSelfSendFake(true);
        iEmojiChatMessageLIZ.setHttpSendTime(j2);
        ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).lo0(iEmojiChatMessageLIZ);
        C1576350r0w.LIZIZ();
    }

    public static final void accept$1(AConsumerS1S0200200_32 aConsumerS1S0200200_32, Object obj) throws JSONException {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS1S0200200_32.l0;
        long j = aConsumerS1S0200200_32.j2;
        SendSubscribeEmojiEvent sendSubscribeEmojiEvent = (SendSubscribeEmojiEvent) aConsumerS1S0200200_32.l1;
        long j2 = aConsumerS1S0200200_32.j3;
        IChatResult iChatResult = (IChatResult) obj;
        c1576430r14.getClass();
        c1576430r14.LJJJJLI(sendSubscribeEmojiEvent.getEmojiId(), SystemClock.uptimeMillis() - j, null, true);
        if (c1576430r14.getViewInterface() == 0) {
            C1578240r3z.LIZLLL("subscribe", "request success but view interface is null");
            C1578250r40.LJ("subscribe", "view interface is null", null);
            return;
        }
        C1578240r3z.LJFF("subscribe");
        RxBus.LIZJ().LIZ(new SendCommentResult(sendSubscribeEmojiEvent, true));
        IEmojiChatMessage iEmojiChatMessageLIZ = C1576280r0p.LIZ(c1576430r14.f.getId(), iChatResult);
        iEmojiChatMessageLIZ.setEmojiId(Long.valueOf(sendSubscribeEmojiEvent.getEmojiId()));
        iEmojiChatMessageLIZ.setSelfSendFake(true);
        iEmojiChatMessageLIZ.setHttpSendTime(j2);
        ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).ad0(sendSubscribeEmojiEvent, iEmojiChatMessageLIZ);
        C1576350r0w.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$3(AConsumerS1S0200200_32 aConsumerS1S0200200_32, Object obj) {
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS1S0200200_32.l0;
        long j = aConsumerS1S0200200_32.j2;
        long j2 = aConsumerS1S0200200_32.j3;
        CommentFlowContext commentFlowContext = (CommentFlowContext) aConsumerS1S0200200_32.l1;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        c1576430r14.d = true;
        if (c1576430r14.getViewInterface() == 0) {
            C1578240r3z.LIZLLL("room_channel_comment", "request success but view interface is null");
        } else {
            if (c1430760nE7.data == 0) {
                C1578240r3z.LIZLLL("room_channel_comment", "empty data");
                return;
            }
            IMessage iMessageMockChatTextMessageWithResponse = ((IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class)).mockChatTextMessageWithResponse(j, (ChannelChatResponse) c1430760nE7.data);
            iMessageMockChatTextMessageWithResponse.setHttpSendTime(j2);
            ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).Z51(commentFlowContext, iMessageMockChatTextMessageWithResponse);
        }
    }

    public static final void accept$4(AConsumerS1S0200200_32 aConsumerS1S0200200_32, Object obj) throws JSONException {
        InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
        C1576350r0w value;
        C1576430r14 c1576430r14 = (C1576430r14) aConsumerS1S0200200_32.l0;
        long j = aConsumerS1S0200200_32.j2;
        SendBarrageEvent sendBarrageEvent = (SendBarrageEvent) aConsumerS1S0200200_32.l1;
        long j2 = aConsumerS1S0200200_32.j3;
        PrivilegeBarrageResponse privilegeBarrageResponse = (PrivilegeBarrageResponse) obj;
        c1576430r14.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        sendBarrageEvent.getArgs().put("api_success_time", Long.valueOf(jCurrentTimeMillis));
        c1576430r14.LJJJJLL(jUptimeMillis, true, sendBarrageEvent.getStyle(), null);
        RxBus.LIZJ().LIZ(new SendCommentResult(sendBarrageEvent, true));
        c1576430r14.c = true;
        if (c1576430r14.getViewInterface() == 0) {
            C1578240r3z.LIZLLL("privilege", "request success but view interface is null");
            C1578250r40.LJ("privilege", "view interface is null", null);
            return;
        }
        ((InterfaceC1576300r0r) c1576430r14.getViewInterface()).vZ0(j2, sendBarrageEvent, privilegeBarrageResponse);
        Intrinsics.checkNotNullParameter(C1578090r3k.LIZ, "<this>");
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value = interfaceC1702406epG11.getValue()) != null) {
            value.LIZLLL++;
        }
        C1578240r3z.LJFF("privilege");
    }

    public AConsumerS1S0200200_32(Object obj, long j, long j2, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j2 = j;
        this.j3 = j2;
        this.l1 = obj2;
    }
}

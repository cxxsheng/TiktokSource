package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeIndicatorSuffix;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRealtimeValueNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatConstantNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatDescNode;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.PSRoomStatValueNode;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rP8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591350rP8 implements InterfaceC1589690rMS {
    public static final C1591350rP8 LIZ = new C1591350rP8();
    public static C1591360rP9 LIZIZ;

    @Override // X.InterfaceC1589690rMS
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJFF() {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIZ(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJJI(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    public static void LJIL() {
        long jCurrentTimeMillis;
        C1591360rP9 c1591360rP9 = LIZIZ;
        if (c1591360rP9 != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - c1591360rP9.LIZJ;
        } else {
            jCurrentTimeMillis = 0;
        }
        C1591370rPA.LIZLLL(PSRoomStatValueNode.ReceiveHistoryMsgCostTime, jCurrentTimeMillis);
        PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "ReceiveHistoryMessage");
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (LIZIZ != null) {
            C1591370rPA.LIZJ(PSRoomStatValueNode.TotalOvertimeDrop);
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
        C1591360rP9 c1591360rP9 = LIZIZ;
        if (c1591360rP9 != null) {
            c1591360rP9.LJI = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (LIZIZ != null) {
            C1591370rPA.LIZJ(PSRoomStatValueNode.TotalEnqueueCount);
            C1591380rPB.LIZJ(PSRealtimeValueNode.EnqueueCount);
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILL(IMessage iMessage) {
        C1591360rP9 c1591360rP9 = LIZIZ;
        if (c1591360rP9 != null) {
            c1591360rP9.LJIIIIZZ++;
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (LIZIZ != null) {
            C1591370rPA.LIZJ(PSRoomStatValueNode.TotalOverlimitDrop);
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (LIZIZ != null) {
            C1591370rPA.LIZJ(PSRoomStatValueNode.TotalFoldCount);
            C1591370rPA.LIZJ(PSRoomStatValueNode.TotalShowCount);
            C1591380rPB.LIZJ(PSRealtimeValueNode.ShowCount);
        }
    }

    public final String LJIJJLI(AbstractC1587520rIx<?> abstractC1587520rIx) {
        String messageMethod;
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 == 0) {
            return "";
        }
        if (C1577560r2t.LIZ(t2)) {
            return "WebcastGiftMessage";
        }
        T t3 = abstractC1587520rIx.LIZIZ;
        if (t3 == 0 || (messageMethod = t3.getMessageMethod()) == null) {
            return "";
        }
        return messageMethod;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        C1591360rP9 c1591360rP9 = LIZIZ;
        if (c1591360rP9 != null) {
            if (!c1591360rP9.LJFF) {
                c1591360rP9.LJFF = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - c1591360rP9.LIZJ;
                c1591360rP9.LJII = jCurrentTimeMillis;
                PSRoomStatConstantNode node = PSRoomStatConstantNode.FirstMessageShowDelay;
                String value = String.valueOf(jCurrentTimeMillis);
                C1591370rPA c1591370rPA = C1591370rPA.LIZIZ;
                Intrinsics.checkNotNullParameter(node, "node");
                Intrinsics.checkNotNullParameter(value, "value");
                C1591820rPt.LIZIZ(C1591370rPA.LIZIZ.LIZ, node.getNodeName(), value);
                PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "FirstMessageBind");
            }
            C1591380rPB.LIZ(PSRealtimeIndicatorNode.BindAvgConsume, System.currentTimeMillis() - c1591360rP9.LJI);
            C1591370rPA.LIZ(PSRoomStatDescNode.PublicScreenShowStatus, LiveAudienceAvatarConfig.DEFAULT);
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIIZZ(AbstractC1587520rIx<?> message) {
        C1591360rP9 c1591360rP9 = LIZIZ;
        if (c1591360rP9 != null) {
            if (c1591360rP9.LJ == 0) {
                c1591360rP9.LJ = System.currentTimeMillis();
            }
            C1591390rPC c1591390rPC = (C1591390rPC) ((LinkedHashMap) c1591360rP9.LJIIIZ).get(LIZ.LJIJJLI(message));
            if (c1591390rPC != null) {
                Intrinsics.checkNotNullParameter(message, "message");
                T t2 = message.LIZIZ;
                if (t2 != 0 && t2.getReceiveTime() > 0) {
                    C1591370rPA c1591370rPA = C1591370rPA.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1591390rPC.LIZ.getMsgType());
                    sb.append(PSRealtimeIndicatorSuffix.RECEIVE_COUNT.getIndicator());
                    String nodeName = StringBuilderCache.release(sb);
                    c1591370rPA.getClass();
                    Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                    C1591820rPt.LJFF(c1591370rPA.LIZ, nodeName, 1L);
                }
            }
            C1591370rPA.LIZJ(PSRoomStatValueNode.TotalMsgCount);
            C1591380rPB.LIZJ(PSRealtimeValueNode.MsgCount);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a8  */
    @Override // X.InterfaceC1589690rMS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.AbstractC1587520rIx<?> r22) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1591350rP8.LJIILLIIL(X.0rIx):void");
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJI(IWidget iWidget, String str) {
        C1578290r44.LIZIZ(iWidget, str);
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILJJIL(IWidget widget, IRoom room, C1578230r3y c1578230r3y) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        C1591360rP9 c1591360rP9 = LIZIZ;
        if (c1591360rP9 != null && c1591360rP9.LIZ == room.getId()) {
            c1591360rP9.LIZLLL = System.currentTimeMillis();
            PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "ComponentUnloaded");
            long j = c1591360rP9.LIZLLL - c1591360rP9.LIZJ;
            PublicScreenTraceMonitor publicScreenTraceMonitor = PublicScreenTraceMonitor.LIZ;
            long j2 = PublicScreenTraceMonitor.LIZIZ.LIZIZ;
            if (!c1591360rP9.LJFF) {
                if (j >= j2) {
                    PublicScreenTraceMonitor.LJ(j, c1591360rP9.LJIIIIZZ, "no_message");
                }
            } else {
                long j3 = c1591360rP9.LJII;
                if (j3 >= j2) {
                    PublicScreenTraceMonitor.LJ(j3, c1591360rP9.LJIIIIZZ, "show_delay");
                }
            }
            ((LinkedHashMap) PublicScreenTraceMonitor.LIZJ).clear();
        }
        LIZIZ = null;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJI(TextMessageWidget widget, IRoom room, boolean z, boolean z2, InterfaceC1578220r3x publicScreenData) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(publicScreenData, "publicScreenData");
        C1591360rP9 c1591360rP9 = new C1591360rP9();
        LIZIZ = c1591360rP9;
        c1591360rP9.LIZ = room.getId();
        c1591360rP9.LIZIZ = room;
        c1591360rP9.LIZJ = System.currentTimeMillis();
        PublicScreenTraceMonitor.LJIIIZ(System.currentTimeMillis(), "ComponentLoaded");
    }

    public static final void LJIJJ(long j, IBaseLiveMessage iBaseLiveMessage, boolean z, long j2, long j3, long j4) {
        if (z && j2 > 0 && j3 >= j2 && j4 >= j3 && j >= j4) {
            C1591820rPt.LIZLLL(EventName.ChatSendToShowDelay, MapsKt__MapsKt.mapOf(TuplesKt.to("send_to_show_cost_time", String.valueOf(j - j2)), TuplesKt.to("api_success_to_show_cost_time", String.valueOf(j - j4)), TuplesKt.to("api_network_cost_time", String.valueOf(j4 - j3)), TuplesKt.to("show_area", "public_screen"), TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, iBaseLiveMessage.getMessageMethod())));
        }
    }
}

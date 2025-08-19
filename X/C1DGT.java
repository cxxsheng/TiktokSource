package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.config.HOST_WS_MESSAGE_DEBUG_ENABLE;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.android.livesdkapi.ws.host.LiveHostWsMessageBridge;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.1DGT, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGT extends C1DHP<LiveWsMessage> {
    public final InterfaceC1144304Sw<C1DGE> d;
    public final List<String> e;
    public final C1DGU f;

    @Override // X.C1DHP, X.C1DHU
    public final void onInit() {
    }

    @Override // X.C1DHP, X.C1DHU
    public final void onRelease() {
        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
        C1DGU c1dgu = this.f;
        if (c1dgu == null) {
            liveHostWsMessageBridgeLIZ.getClass();
        } else {
            liveHostWsMessageBridgeLIZ.LIZIZ.remove(c1dgu);
        }
        C1DGN.LIZ("unregister host ws listener");
    }

    @Override // X.C1DHP, X.C1DHU
    public final void onResume() {
        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
        C1DGU c1dgu = this.f;
        if (c1dgu == null) {
            liveHostWsMessageBridgeLIZ.getClass();
        } else {
            liveHostWsMessageBridgeLIZ.LIZIZ.add(c1dgu);
        }
        C1DGN.LIZ("register host ws listener");
    }

    @Override // X.C1DHP, X.C1DHU
    public final void onStart() {
        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
        C1DGU c1dgu = this.f;
        if (c1dgu == null) {
            liveHostWsMessageBridgeLIZ.getClass();
        } else {
            liveHostWsMessageBridgeLIZ.LIZIZ.add(c1dgu);
        }
        C1DGN.LIZ("register host ws listener");
    }

    public final Pair<String, String> LIZIZ() {
        if (this.e.isEmpty()) {
            return null;
        }
        Pair<String, String> pair = TuplesKt.to(PayloadItemType.PAYLOAD_TYPE_HOST_ACK.getType(), TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, this.e));
        this.e.clear();
        return pair;
    }

    @Override // X.C1DHP, X.C1DHU
    public final void LIZ(boolean z) {
        LiveHostWsMessageBridge liveHostWsMessageBridgeLIZ = LiveHostWsMessageBridge.LIZ();
        C1DGU c1dgu = this.f;
        if (c1dgu == null) {
            liveHostWsMessageBridgeLIZ.getClass();
        } else {
            liveHostWsMessageBridgeLIZ.LIZIZ.remove(c1dgu);
        }
        C1DGN.LIZ("unregister host ws listener");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1DGO] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1DGU] */
    public C1DGT(final C1620750sAY messageDecoder, final C1DGM c1dgm) {
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Intrinsics.checkNotNullParameter(messageDecoder, "messageDecoder");
        super(new C1DGS<LiveWsMessage>() { // from class: X.1DGO
            @Override // X.C1DGS
            public final List LIZ(LiveWsMessage liveWsMessage) {
                boolean z;
                C1DGE c1dge;
                long jCurrentTimeMillis;
                AbstractC1602990rhu abstractC1602990rhu;
                LiveWsMessage origin = liveWsMessage;
                Intrinsics.checkNotNullParameter(origin, "origin");
                ArrayList arrayList = new ArrayList();
                List<LiveWsMessage.MsgHeader> list = origin.e;
                if (list != null) {
                    for (LiveWsMessage.MsgHeader msgHeader : list) {
                        arrayList.add(new C1603020rhx(msgHeader.a, msgHeader.b));
                    }
                }
                PayloadItem payloadItem = new PayloadItem(origin.c, origin.d, origin.g, origin.f, origin.LIZ(), arrayList, origin.b, origin.a);
                C1DGN.LJ(payloadItem);
                SdkResponse sdkResponseLIZ = C1DGP.LIZ(C1611380rvR.LIZ(payloadItem));
                ArrayList arrayList2 = new ArrayList();
                if (sdkResponseLIZ != null) {
                    List<SdkMessage> list2 = sdkResponseLIZ.messages;
                    boolean z2 = false;
                    if (list2 != null && !list2.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        HOST_WS_MESSAGE_DEBUG_ENABLE.INSTANCE.getValue().booleanValue();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        List<SdkMessage> messages = sdkResponseLIZ.messages;
                        Intrinsics.checkNotNullExpressionValue(messages, "messages");
                        C1DGR c1dgr = messageDecoder;
                        for (SdkMessage sdkMessage : messages) {
                            Long l = sdkResponseLIZ.now;
                            if (l != null) {
                                jCurrentTimeMillis = l.longValue();
                            } else {
                                jCurrentTimeMillis = System.currentTimeMillis();
                            }
                            Long lLJII = C2257601DHv.LJII(payloadItem.getHeaders());
                            if (lLJII != null) {
                                jCurrentTimeMillis = lLJII.longValue();
                            }
                            sdkMessage.timestamp = jCurrentTimeMillis;
                            sdkMessage.fromHttp = z2;
                            Intrinsics.checkNotNull(sdkMessage);
                            IMessage iMessageDecode = c1dgr.decode(sdkMessage);
                            if (iMessageDecode != null) {
                                if ((iMessageDecode instanceof BaseLiveMessage) && (abstractC1602990rhu = (AbstractC1602990rhu) iMessageDecode) != null) {
                                    abstractC1602990rhu.setMessageFrom(2);
                                }
                                iMessageDecode.setMessageMethod(sdkMessage.method);
                                iMessageDecode.setReceiveTime(origin.l);
                                arrayList2.add(iMessageDecode);
                            }
                            z2 = false;
                        }
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            IMessage iMessage = (IMessage) it.next();
                            iMessage.setDecodeStartTime(jCurrentTimeMillis2);
                            iMessage.setDecodeEndTime(jCurrentTimeMillis3);
                        }
                    }
                    String strLIZJ = C2257601DHv.LIZJ(payloadItem.getHeaders());
                    if (strLIZJ != null || (strLIZJ = sdkResponseLIZ.internal_ext) != null) {
                        InterfaceC1144304Sw<C1DGE> interfaceC1144304Sw = c1dgm;
                        List<String> list3 = copyOnWriteArrayList;
                        if (interfaceC1144304Sw != null && (c1dge = interfaceC1144304Sw.get()) != null && c1dge.isConnected()) {
                            C1DG0 c1dg0 = new C1DG0(c1dge.LIZJ());
                            long j = origin.b;
                            c1dg0.LIZJ = j;
                            c1dg0.LJIIIIZZ = j;
                            c1dg0.LIZLLL = 1;
                            c1dg0.LJ = 1;
                            byte[] bytes = strLIZJ.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            c1dg0.LJFF = bytes;
                            c1dg0.LJI = PayloadItemType.PAYLOAD_TYPE_HOST_ACK.getType();
                            c1dg0.LJII = "none";
                            c1dg0.LJIIJ = 2;
                            c1dge.LIZIZ(c1dg0.LIZIZ());
                            return arrayList2;
                        }
                        list3.add(strLIZJ);
                    }
                }
                return arrayList2;
            }
        });
        this.d = c1dgm;
        this.e = copyOnWriteArrayList;
        this.f = new C1DG2() { // from class: X.1DGU
            @Override // X.C1DG2
            public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
            }

            @Override // X.C1DG2
            public final void LIZ(LiveWsMessage liveWsMessage) {
                liveWsMessage.l = System.currentTimeMillis();
                C1DGT c1dgt = this.a;
                C1DHQ c1dhq = c1dgt.a;
                if (c1dhq != null) {
                    final C1DGS<T> c1dgs = c1dgt.c;
                    c1dhq.i.LIZIZ(new AbstractC2258091DJs<T, List<? extends IMessage>>(c1dgs) { // from class: X.1DHh
                        public final C1DGS<T> LIZJ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(C1DIO.LIZ);
                            Intrinsics.checkNotNullParameter(c1dgs, "decoder");
                            this.LIZJ = c1dgs;
                        }

                        @Override // X.AbstractC2258091DJs
                        public final void LIZJ(T t2) {
                            List<IMessage> listLIZ = this.LIZJ.LIZ(t2);
                            if (listLIZ == null) {
                                listLIZ = CollectionsKt__CollectionsKt.emptyList();
                            }
                            LIZIZ(new C1607250rom(listLIZ));
                        }
                    }, liveWsMessage, c1dgt.b);
                }
            }
        };
    }
}

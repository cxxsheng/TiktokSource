package com.bytedance.android.livesdk.chatroom.ui;

import X.C04YG;
import X.C07GC;
import X.C07GD;
import X.C07GL;
import X.C2380481I0l;
import X.C2473109fq;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EnterRoomAuthCompactManager implements OnMessageListener {
    public final DataCenter a;
    public final String b;
    public List<C2380481I0l> c;

    public EnterRoomAuthCompactManager(DataCenter dataCenter) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = "RoomAuthMsgV2";
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS889S0100000_5(this, 99));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Object next;
        if (iMessage instanceof C2473109fq) {
            C2473109fq c2473109fq = (C2473109fq) iMessage;
            String str = c2473109fq.a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            long j = c2473109fq.b;
            RoomAuthStatus.Style style = new RoomAuthStatus.Style();
            style.unableStyle = c2473109fq.c;
            String str3 = c2473109fq.d;
            if (str3 != null) {
                str2 = str3;
            }
            style.content = str2;
            style.switchStatusAnchorTipMsg = c2473109fq.f;
            style.switchStatusTipMsg = c2473109fq.e;
            String str4 = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive msg: ");
            sb.append(str);
            sb.append(" status:");
            sb.append(j);
            sb.append("  style:");
            sb.append(style.unableStyle);
            ALogger.i(str4, StringBuilderCache.release(sb));
            List<C2380481I0l> list = this.c;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C2380481I0l) next).LIZ, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C2380481I0l c2380481I0l = (C2380481I0l) next;
                if (c2380481I0l != null) {
                    String str5 = this.b;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update roomAuth ");
                    sb2.append(str);
                    sb2.append(" status:");
                    sb2.append(j);
                    sb2.append("  style:");
                    sb2.append(style.unableStyle);
                    ALogger.i(str5, StringBuilderCache.release(sb2));
                    c2380481I0l.LIZJ.invoke(Integer.valueOf((int) j), style);
                }
            }
            C07GL c07gl = C07GC.B2;
            DataCenter dataCenter = this.a;
            c07gl.getClass();
            C07GL.LIZ(dataCenter).fI0(str, new C07GD((int) j, style));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v54, types: [T, com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r24) {
        /*
            Method dump skipped, instructions count: 1255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.EnterRoomAuthCompactManager.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }
}

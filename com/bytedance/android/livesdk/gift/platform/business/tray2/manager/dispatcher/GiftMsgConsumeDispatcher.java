package com.bytedance.android.livesdk.gift.platform.business.tray2.manager.dispatcher;

import X.C1638650sdQ;
import X.C1638910sdq;
import X.C1639090se8;
import X.C1640400sgF;
import X.C1642800sk7;
import X.C1646420spx;
import X.InterfaceC1639040se3;
import X.InterfaceC1639660sf3;
import X.InterfaceC1639770sfE;
import X.InterfaceC1640220sfx;
import Y.AComparatorS812S0100000_32;
import android.os.Message;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.ErrorNo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class GiftMsgConsumeDispatcher implements InterfaceC1640220sfx {
    public InterfaceC1639660sf3<NormalGiftMessage> b;
    public boolean f;
    public final String a = "GiftMsgConsumeDispatcher";
    public final TreeMap<Integer, InterfaceC1639770sfE<NormalGiftMessage>> c = new TreeMap<>(new AComparatorS812S0100000_32(new Function2<Integer, Integer, Integer>() { // from class: com.bytedance.android.livesdk.gift.platform.business.tray2.manager.dispatcher.GiftMsgConsumeDispatcher$mConsumers$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            Integer num3 = num;
            int iIntValue = num2.intValue();
            Intrinsics.checkNotNull(num3);
            return Integer.valueOf(iIntValue - num3.intValue());
        }
    }, 4));
    public final long d = ((Number) C1638650sdQ.LJI.getValue(null, C1638650sdQ.LIZ[5])).intValue() * 1000;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 173));

    public final void LIZJ() {
        if (((Number) C1646420spx.LJII.getValue(null, C1646420spx.LIZ[6])).intValue() > 0) {
            this.f = true;
            GlobalHandler.LIZIZ().postDelayed((Runnable) this.e.getValue(), ((Number) r6.getValue(null, r5[6])).intValue());
        } else {
            LIZIZ();
        }
    }

    @Override // X.InterfaceC1640220sfx
    public final boolean tc() {
        Iterator<Map.Entry<Integer, InterfaceC1639770sfE<NormalGiftMessage>>> it = this.c.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry<Integer, InterfaceC1639770sfE<NormalGiftMessage>> next = it.next();
                if (!next.getValue().isIdle()) {
                    String str = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next);
                    sb.append(" is busy");
                    C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
                    break;
                }
            } else if (!this.f) {
                return LIZIZ();
            }
        }
        LIZ();
        String str2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("one of consumers is not idle or interval is ");
        sb2.append(this.f);
        sb2.append(", ignore");
        C1638910sdq.LIZJ(str2, StringBuilderCache.release(sb2));
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x000a, code lost:
    
        r4 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray2.manager.dispatcher.GiftMsgConsumeDispatcher.LIZIZ():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03a9 A[EDGE_INSN: B:270:0x03a9->B:150:0x03a9 BREAK  A[LOOP:5: B:131:0x0350->B:149:0x039e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 1555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray2.manager.dispatcher.GiftMsgConsumeDispatcher.LIZ():void");
    }

    public final void LIZLLL(InterfaceC1639770sfE<NormalGiftMessage> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Iterator<Map.Entry<Integer, InterfaceC1639770sfE<NormalGiftMessage>>> it = this.c.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getValue(), consumer)) {
                it.remove();
                z = true;
            }
        }
        if (!z) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unregisterConsumer failed ");
            sb.append(consumer);
            C1638910sdq.LIZIZ(str, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1640220sfx
    public final void jb(Message message) throws JSONException {
        Object obj;
        Map map;
        Object obj2;
        Object obj3;
        Map map2;
        Map map3;
        C1638910sdq.LIZJ(this.a, "comsume timeout , force Idle,then notify consume next message");
        Iterator<Map.Entry<Integer, InterfaceC1639770sfE<NormalGiftMessage>>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().fd();
        }
        Object obj4 = null;
        if (message != null) {
            Object obj5 = message.obj;
            if ((obj5 instanceof Map) && (map3 = (Map) obj5) != null) {
                obj2 = map3.get("msgId");
            } else {
                obj2 = null;
            }
            String strValueOf = String.valueOf(obj2);
            Object obj6 = message.obj;
            if ((obj6 instanceof Map) && (map2 = (Map) obj6) != null) {
                obj3 = map2.get("assetId");
            } else {
                obj3 = null;
            }
            C1642800sk7.LIZ.onConsumeTimeoutEvent(strValueOf, String.valueOf(obj3));
        }
        LIZIZ();
        InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
        if (message != null) {
            obj4 = message.obj;
        }
        if (!(obj4 instanceof Map) || (map = (Map) obj4) == null || (obj = map.get("msgId")) == null) {
            obj = "";
        }
        ErrorNo errorNo = ErrorNo.CONSUME_TIMEOUT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" consume timeout");
        interfaceC1639040se3.LIZLLL(obj, "consume timeout", new C1640400sgF(errorNo, StringBuilderCache.release(sb)));
    }
}

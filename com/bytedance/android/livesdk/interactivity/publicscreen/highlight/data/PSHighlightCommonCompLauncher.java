package com.bytedance.android.livesdk.interactivity.publicscreen.highlight.data;

import X.AbstractC1594610rUO;
import X.C1448570ngq;
import X.C260050A0y;
import X.InterfaceC1594190rTi;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.AbsPSHighlightComp;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight.PSHighlightType;
import com.bytedance.android.livesdk.interactivity.publicscreen.highlight.comp.PSHighlightCommonComp;
import com.bytedance.android.livesdk.message.model.RoomHighlightAreaContainerMessage;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class PSHighlightCommonCompLauncher extends AbstractC1594610rUO implements OnMessageListener, Observer<KVData> {
    public final Map<String, PSHighlightCommonComp> e = new LinkedHashMap();
    public final List<PSHighlightCommonComp> f = new ArrayList();

    @Override // X.InterfaceC1594680rUV
    public final void LIZ() {
        ((ArrayList) this.f).clear();
        Map<String, PSHighlightCommonComp> map = this.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (!((AbsPSHighlightComp) entry.getValue()).LJII()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ((ArrayList) this.f).addAll(linkedHashMap.values());
    }

    @Override // X.InterfaceC1594680rUV
    public final void LIZIZ() {
        List<PSHighlightCommonComp> list = this.f;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (PSHighlightCommonComp pSHighlightCommonComp : list) {
                if (!pSHighlightCommonComp.LJII()) {
                    arrayList.add(pSHighlightCommonComp);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbsPSHighlightComp absPSHighlightComp = (AbsPSHighlightComp) it.next();
                absPSHighlightComp.LJIILLIIL("extra_key_reshow_from_rotate", Boolean.TRUE);
                absPSHighlightComp.LJIIZILJ();
            }
        }
    }

    @Override // X.InterfaceC1594680rUV
    public final void onUnload() {
        DataCenter dataCenter;
        this.a = null;
        this.b = null;
        this.d.clear();
        Map<String, PSHighlightCommonComp> map = this.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (!((AbsPSHighlightComp) entry.getValue()).LJII()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((AbsPSHighlightComp) ((Map.Entry) it.next()).getValue()).LIZIZ();
        }
        InterfaceC1594190rTi interfaceC1594190rTi = this.b;
        if (interfaceC1594190rTi != null && (dataCenter = interfaceC1594190rTi.getDataCenter()) != null) {
            dataCenter.removeObserver(this);
        }
        ((LinkedHashMap) this.e).clear();
        ((ArrayList) this.f).clear();
        InterfaceC1702406ep<IMessageManager> interfaceC1702406ep = this.c;
        if (interfaceC1702406ep != null) {
            interfaceC1702406ep.LIZ(new ALambdaS916S0100000_32(this, 821));
        }
    }

    public static String LIZLLL(C260050A0y c260050A0y) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c260050A0y.b);
        sb.append('_');
        sb.append(c260050A0y.c);
        sb.append('_');
        sb.append(c260050A0y.e);
        return StringBuilderCache.release(sb);
    }

    public static boolean LJ(C260050A0y c260050A0y) {
        Long longOrNull;
        String str;
        String str2;
        Map<String, String> map = c260050A0y.f;
        Long longOrNull2 = null;
        if (map != null && (str2 = map.get("end_time")) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        } else {
            longOrNull = null;
        }
        boolean z = true;
        if (longOrNull == null) {
            C1448570ngq.LIZJ("msg endTime is null, default show");
            return true;
        }
        long jLongValue = longOrNull.longValue() * 1000;
        Map<String, String> map2 = c260050A0y.f;
        if (map2 != null && (str = map2.get("end_time_left_ms")) != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        }
        long jLIZJ = TimeUtil.LIZJ();
        if (longOrNull2 != null) {
            long jLIZJ2 = TimeUtil.LIZJ();
            long j = jLongValue - jLIZJ2;
            if (j < longOrNull2.longValue()) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg isInDisplayTime=");
            sb.append(z);
            sb.append(", endTime:");
            sb.append(longOrNull);
            sb.append(", now:");
            sb.append(jLIZJ2);
            sb.append(", canDisplayTime:");
            sb.append(j);
            sb.append(", endTimeLeftMs:");
            sb.append(longOrNull2);
            C1448570ngq.LIZJ(StringBuilderCache.release(sb));
            return z;
        }
        if (jLIZJ > jLongValue) {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("msg isInDisplayTime=");
        sb2.append(z);
        sb2.append(", endTime:");
        sb2.append(longOrNull);
        sb2.append(", now:");
        sb2.append(jLIZJ);
        C1448570ngq.LIZJ(StringBuilderCache.release(sb2));
        return z;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        Integer num;
        KVData kvData = kVData;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        String key = kvData.getKey();
        if (key != null && key.hashCode() == 62101746 && key.equals("live_highlight_common_comp_roomauth_change") && (num = (Integer) kvData.getData(0)) != null && num.intValue() == 2) {
            num.intValue();
            C1448570ngq.LIZJ("receive room auth msg,the disable");
            Map<String, PSHighlightCommonComp> map = this.e;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (!((AbsPSHighlightComp) entry.getValue()).LJII()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                ((AbsPSHighlightComp) ((Map.Entry) it.next()).getValue()).LIZIZ();
            }
            ((LinkedHashMap) this.e).clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r20) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.highlight.data.PSHighlightCommonCompLauncher.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public final PSHighlightCommonComp LIZJ(RoomHighlightAreaContainerMessage roomHighlightAreaContainerMessage, PSHighlightType.CommonHighlightComp commonHighlightComp) {
        DataCenter dataCenter;
        Context context = this.a;
        InterfaceC1594190rTi interfaceC1594190rTi = this.b;
        if (interfaceC1594190rTi != null) {
            dataCenter = interfaceC1594190rTi.getDataCenter();
        } else {
            dataCenter = null;
        }
        PSHighlightCommonComp pSHighlightCommonComp = new PSHighlightCommonComp(roomHighlightAreaContainerMessage, commonHighlightComp, context, dataCenter);
        pSHighlightCommonComp.LJIILLIIL("extra_key_keep_show_when_rotation", Boolean.TRUE);
        RxUtilKt.LIZIZ(pSHighlightCommonComp.LJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, pSHighlightCommonComp, 218), 366)), this.d);
        return pSHighlightCommonComp;
    }

    public final void LJFF(Context context, InterfaceC1594190rTi psHighlightContext) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        Intrinsics.checkNotNullParameter(psHighlightContext, "psHighlightContext");
        this.a = context;
        this.b = psHighlightContext;
        MiddlewareRoomContext roomContext = psHighlightContext.getRoomContext();
        if (roomContext != null) {
            interfaceC1702406epLJIIL = roomContext.LJIIL();
        } else {
            interfaceC1702406epLJIIL = null;
        }
        this.c = interfaceC1702406epLJIIL;
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 820));
        }
        DataCenter dataCenter = psHighlightContext.getDataCenter();
        if (dataCenter != null) {
            dataCenter.observe("live_highlight_common_comp_roomauth_change", this);
        }
    }
}

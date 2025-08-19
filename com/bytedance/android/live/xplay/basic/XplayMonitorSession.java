package com.bytedance.android.live.xplay.basic;

import X.C07VH;
import X.C0C43;
import X.C1477650oRk;
import X.C1477710oRq;
import X.C1484290ocS;
import X.InterfaceC1467590oBW;
import X.InterfaceC1477940oSD;
import X.InterfaceC311640C3j;
import X.InterfaceC311650C3k;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class XplayMonitorSession implements C07VH {
    public static final Regex e = new Regex("[^_0-9a-zA-Z]");
    public final C1477710oRq a;
    public long b;
    public Boolean c;
    public final Map<String, Long> d;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.b = System.currentTimeMillis();
    }

    public XplayMonitorSession(C1477710oRq newEnv) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        this.a = newEnv;
        this.d = new LinkedHashMap();
    }

    public final void LIZ(JSONObject jSONObject) throws JSONException {
        String str;
        jSONObject.put("game_id", this.a.LJFF.LIZ);
        jSONObject.put("channel", this.a.LJFF.LIZIZ);
        jSONObject.put("anchor_id", this.a.LIZIZ);
        if (this.a.LIZJ) {
            str = "anchor";
        } else {
            str = "audience";
        }
        jSONObject.put("launch_from", str);
        jSONObject.put("is_xplay", 1);
    }

    public static final class Companion {
        public static void LIZ(InterfaceC1477940oSD interfaceC1477940oSD, XplayMonitorSession session) {
            Intrinsics.checkNotNullParameter(interfaceC1477940oSD, "<this>");
            Intrinsics.checkNotNullParameter(session, "session");
            interfaceC1477940oSD.LIZIZ(new ALambdaS967S0100000_30(new ALambdaS967S0100000_30(session, 100), (Function2<? super InterfaceC1467590oBW, ? super C1484290ocS, Unit>) 102));
        }
    }

    public final void LIZIZ(int i, int i2) {
        InterfaceC311640C3j linkMicXplayBasicFullLinkMonitor;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(i);
        sb.append(", reason: ");
        sb.append(i2);
        LIZLLL(i, "xplayForceStop", StringBuilderCache.release(sb));
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicXplayBasicFullLinkMonitor = iInteractService.getLinkMicXplayBasicFullLinkMonitor()) != null) {
            C1477650oRk.LIZ(linkMicXplayBasicFullLinkMonitor, LinkMonitorData.XplayForceStop, null, i, Integer.valueOf(i2), null, null, null, 114);
        }
    }

    public final void LIZLLL(int i, String event, String statusMsg) {
        InterfaceC311650C3k linkMicXplayBasicTraceUtils;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkMicXplayBasicTraceUtils = iInteractService.getLinkMicXplayBasicTraceUtils()) != null) {
            ((C0C43) linkMicXplayBasicTraceUtils).LIZ(i, event, statusMsg, this.a.LIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x014e A[PHI: r12
      0x014e: PHI (r12v1 java.lang.Integer) = (r12v0 java.lang.Integer), (r12v3 java.lang.Integer), (r12v3 java.lang.Integer) binds: [B:83:0x0193, B:61:0x0146, B:63:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(long r26, int r28, X.C1477700oRp r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.xplay.basic.XplayMonitorSession.LIZJ(long, int, X.0oRp):void");
    }
}

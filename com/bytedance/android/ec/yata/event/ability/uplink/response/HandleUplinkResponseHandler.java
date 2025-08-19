package com.bytedance.android.ec.yata.event.ability.uplink.response;

import X.C0E62;
import X.C0E6E;
import X.C352370Dku;
import X.C353200DmF;
import X.C363140E5l;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.InterfaceC363520E6x;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.perf.YataUplinkPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.ec.yata.common.utils.YataThreadExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;

/* loaded from: classes53.dex */
public final class HandleUplinkResponseHandler {
    public DownLinkDataResponse LIZ;
    public final IYaTaInstance LIZIZ;
    public final C0E62 LIZJ;
    public final C363140E5l LIZLLL;
    public final YataUplinkPerfMonitor LJ;

    public final void LIZJ(String str) {
        if (str != null && str.length() != 0) {
            YataThreadExtKt.LIZLLL(this.LIZIZ, new ALambdaS183S1100000_7(this, str, 9));
        }
    }

    public final void LIZLLL(C0E62 c0e62) {
        String successToast;
        String statusMsg;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DownLinkDataResponse downLinkDataResponse = this.LIZ;
        if (downLinkDataResponse != null && !downLinkDataResponse.LJ) {
            Integer statusCode = downLinkDataResponse.getStatusCode();
            if (statusCode != null) {
                linkedHashMap.put("status_code", Integer.valueOf(statusCode.intValue()));
            }
            DownLinkDataResponse downLinkDataResponse2 = this.LIZ;
            if (downLinkDataResponse2 != null && (statusMsg = downLinkDataResponse2.getStatusMsg()) != null) {
                linkedHashMap.put("status_msg", statusMsg);
            }
            DownLinkDataResponse downLinkDataResponse3 = this.LIZ;
            if (downLinkDataResponse3 != null && (successToast = downLinkDataResponse3.getSuccessToast()) != null) {
                linkedHashMap.put("success_toast", successToast);
            }
        }
        c0e62.LJJIJ(linkedHashMap);
    }

    public final void LIZIZ(Function1<? super DownLinkData, Unit> function1, Function2<Object, ? super String, Unit> function2) {
        ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(this, function1, 9);
        Function2<Object, ? super String, Unit> aLambdaS583S0200000_7 = new ALambdaS583S0200000_7(this, function2, 4);
        try {
            LIZ(aLambdaS480S0200000_7, aLambdaS583S0200000_7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.ev.abi.upl3.res4.HandleUplinkResponseHandler", "doHandleInternal", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZLLL = this.LIZIZ.LIZLLL();
            C363660E7l c363660E7lLJ = C363640E7j.LJ();
            c363660E7lLJ.LIZ("handle_uplink_response_crash");
            C363340E6f.LIZ(c363660E7lLJ, this.LIZJ);
            c363660E7lLJ.LJ(e);
            c363660E7lLJ.LJIIIZ = true;
            c363660E7lLJ.LJIIJ = "处理Uplink返回的Response Crash";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJ);
            InterfaceC363520E6x interfaceC363520E6xLIZIZ = this.LIZIZ.LJ().LIZIZ();
            C0E6E c0e6e = C0E6E.LIZIZ;
            Object objCreateFailure = ResultKt.createFailure(e);
            Result.m1866constructorimpl(objCreateFailure);
            interfaceC363520E6xLIZIZ.LJIILL(c0e6e, objCreateFailure, this.LIZLLL.LIZLLL, this.LIZLLL, new C352370Dku(null, null), new C353200DmF(false));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uplink失败 crash=");
            sb.append(e.getMessage());
            aLambdaS583S0200000_7.invoke(e, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02cf A[LOOP:0: B:67:0x02c9->B:69:0x02cf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x032d  */
    /* JADX WARN: Type inference failed for: r28v0, types: [kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2<java.lang.Object, ? super java.lang.String, kotlin.Unit>] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.bytedance.android.ec.yata.common.protocol.data.DownLinkData, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.yata.common.protocol.data.DownLinkData, kotlin.Unit> r27, kotlin.jvm.functions.Function2<java.lang.Object, ? super java.lang.String, kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.event.ability.uplink.response.HandleUplinkResponseHandler.LIZ(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2):void");
    }

    public HandleUplinkResponseHandler(IYaTaInstance iYaTaInstance, C0E62 c0e62, C363140E5l c363140E5l, YataUplinkPerfMonitor yataUplinkPerfMonitor) {
        this.LIZIZ = iYaTaInstance;
        this.LIZJ = c0e62;
        this.LIZLLL = c363140E5l;
        this.LJ = yataUplinkPerfMonitor;
    }
}

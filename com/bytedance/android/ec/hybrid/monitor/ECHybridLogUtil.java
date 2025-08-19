package com.bytedance.android.ec.hybrid.monitor;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.hybrid.monitor.ECHybridLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridLogUtil {
    public static final ECHybridLogUtil INSTANCE = new ECHybridLogUtil();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECHybridLogUtil$logService$2) new Function0<IHybridHostALogService>() { // from class: com.bytedance.android.ec.hybrid.monitor.ECHybridLogUtil$logService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IHybridHostALogService invoke() {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null) {
                return iHybridHostServiceObtainECHostService.getIHybridHostALogService();
            }
            return null;
        }
    });

    public final void logNaJsbCall(final String str, final Map<String, ? extends Object> callMsg, final Map<String, ? extends Object> backMsg, final String eventName) {
        IHybridHostABService hostAB;
        Map<String, List<String>> mapLJFF;
        List<String> list;
        Intrinsics.checkNotNullParameter(callMsg, "callMsg");
        Intrinsics.checkNotNullParameter(backMsg, "backMsg");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (mapLJFF = hostAB.LJFF()) != null && (list = mapLJFF.get("jsb")) != null && list.contains(eventName)) {
            return;
        }
        ECHybrid.LJFF(new Runnable() { // from class: X.0MsL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String jSONString = ECHybridGsonUtilKt.toJSONString(callMsg);
                String jSONString2 = ECHybridGsonUtilKt.toJSONString(backMsg);
                ECHybridLogUtil.INSTANCE.getClass();
                IHybridHostALogService iHybridHostALogService = (IHybridHostALogService) ECHybridLogUtil.LIZ.getValue();
                if (iHybridHostALogService != null) {
                    String str2 = str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jsbName: ");
                    sb.append(eventName);
                    sb.append(", callParams: ");
                    sb.append(jSONString);
                    sb.append(", backStr: ");
                    sb.append(jSONString2);
                    iHybridHostALogService.log(4, str2, StringBuilderCache.release(sb));
                }
            }
        });
    }
}

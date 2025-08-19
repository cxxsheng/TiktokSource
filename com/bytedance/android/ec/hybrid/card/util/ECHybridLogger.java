package com.bytedance.android.ec.hybrid.card.util;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostALogService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridLogger {
    public static final ECHybridLogger LIZ = new ECHybridLogger();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ECHybridLogger$SERVICE$2) new Function0<IHybridHostALogService>() { // from class: com.bytedance.android.ec.hybrid.card.util.ECHybridLogger$SERVICE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IHybridHostALogService invoke() {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null) {
                return iHybridHostServiceObtainECHostService.getIHybridHostALogService();
            }
            return null;
        }
    });

    public static void LIZ(final String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        final IHybridHostALogService iHybridHostALogService = (IHybridHostALogService) LIZIZ.getValue();
        if (iHybridHostALogService == null) {
            return;
        }
        AsyncKt.safeAsync(new Runnable() { // from class: X.0MsN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iHybridHostALogService.log(4, "ECHybrid", msg);
            }
        });
    }
}

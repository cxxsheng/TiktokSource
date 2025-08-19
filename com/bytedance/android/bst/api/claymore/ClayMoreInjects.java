package com.bytedance.android.bst.api.claymore;

import X.C1F23;
import X.C1F28;
import X.C1F2E;
import X.C2304821F3l;
import com.bytedance.android.bst.api.ab.EmptyBstAbPageControlService;
import com.bytedance.android.bst.api.ab.IBstAbPageControl;
import com.bytedance.android.bst.api.inner.IBstMonitorService;
import com.bytedance.android.btm.api.bst.EmptyBstInnerService;
import com.bytedance.android.btm.api.bst.IBstDebugService;
import com.bytedance.android.btm.api.bst.IBstInnerService;
import com.bytedance.android.btm.api.claymore.ClaymoreServiceLoader;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class ClayMoreInjects {
    public static volatile boolean LIZ;

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        ClaymoreServiceLoader claymoreServiceLoader = ClaymoreServiceLoader.INSTANCE;
        claymoreServiceLoader.injectService(C1F2E.class, C1F28.class, true);
        claymoreServiceLoader.injectService(C1F2E.class, "com.bytedance.android.bst.impl.BstServiceImpl", false);
        claymoreServiceLoader.injectService(IBstDebugService.class, C2304821F3l.class, true);
        claymoreServiceLoader.injectService(IBstDebugService.class, "com.bytedance.android.bst.devtools.BstDebugService", false);
        claymoreServiceLoader.injectService(IBstAbPageControl.class, EmptyBstAbPageControlService.class, true);
        claymoreServiceLoader.injectService(IBstAbPageControl.class, "com.bytedance.android.bst.impl.ab.BstAbPageControlService", false);
        claymoreServiceLoader.injectService(IBstInnerService.class, EmptyBstInnerService.class, true);
        claymoreServiceLoader.injectService(IBstInnerService.class, "com.bytedance.android.bst.impl.inner.BstInnerService", false);
        claymoreServiceLoader.injectService(IBstMonitorService.class, C1F23.class, true);
        claymoreServiceLoader.injectService(IBstMonitorService.class, "com.bytedance.android.bst.devtools.monitor.BstMonitorService", false);
    }

    public static void LIZIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        ClaymoreServiceLoader claymoreServiceLoader = ClaymoreServiceLoader.INSTANCE;
        claymoreServiceLoader.addInjectTask(C1F2E.class, new ALambdaS881S0100000_50(claymoreServiceLoader, 10));
        claymoreServiceLoader.addInjectTask(IBstDebugService.class, new ALambdaS881S0100000_50(claymoreServiceLoader, 11));
        claymoreServiceLoader.addInjectTask(IBstAbPageControl.class, new ALambdaS881S0100000_50(claymoreServiceLoader, 12));
        claymoreServiceLoader.addInjectTask(IBstInnerService.class, new ALambdaS881S0100000_50(claymoreServiceLoader, 13));
        claymoreServiceLoader.addInjectTask(IBstMonitorService.class, new ALambdaS881S0100000_50(claymoreServiceLoader, 14));
    }
}

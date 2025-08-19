package com.bytedance.android.gamecp.business.monitorlink;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;

/* loaded from: classes35.dex */
public final class MonitorData {
    public static final Lazy<String> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(133));
    public final int LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final boolean LIZLLL;
    public final HashMap<String, Object> LJ;
    public final HashMap<String, String> LJFF;
    public final HashMap<String, String> LJI;

    public static int LIZ(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.mon8.MonitorData", "safcon1str7int3", "java/lang/NumberFormatException", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0499 A[Catch: all -> 0x05e2, TryCatch #1 {all -> 0x05e2, blocks: (B:280:0x048f, B:281:0x0495, B:283:0x0499, B:284:0x049b, B:286:0x04a3, B:288:0x04a9), top: B:473:0x048f }] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04b4 A[Catch: all -> 0x059c, TryCatch #3 {all -> 0x059c, blocks: (B:275:0x0483, B:290:0x04b0, B:292:0x04b4, B:293:0x04b6, B:295:0x04c0, B:299:0x04c9, B:301:0x04d4, B:304:0x04da, B:306:0x04e3, B:315:0x04f3, B:316:0x0511, B:318:0x0519, B:320:0x051d, B:322:0x0521, B:323:0x0524, B:325:0x052c, B:327:0x0530, B:329:0x0534, B:330:0x0537, B:332:0x053d, B:333:0x0544, B:335:0x054a, B:342:0x055d, B:344:0x0568, B:346:0x056c, B:348:0x0570, B:350:0x0576, B:352:0x057c, B:358:0x058b, B:361:0x0593, B:362:0x0598), top: B:477:0x0483 }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0620 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MonitorData(X.C19601811fp r26) {
        /*
            Method dump skipped, instructions count: 1860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.monitorlink.MonitorData.<init>(X.11fp):void");
    }
}

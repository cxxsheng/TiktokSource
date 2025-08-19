package com.bytedance.android.accessibilityLib_Core.config.remote.step;

import X.AbstractC563080Lvz;
import X.C084R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ViewIdReplaceStep extends AbstractC563080Lvz<Boolean, List<? extends C084R>> {
    public final ParseStep LIZ;

    public ViewIdReplaceStep(ParseStep parseStep) {
        Intrinsics.checkNotNullParameter(parseStep, "parseStep");
        this.LIZ = parseStep;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:4|(1:6)(1:52))(0)|7|(1:(1:(2:11|12)(2:53|54))(1:13))(2:14|(1:16)(1:17))|18|61|19|57|20|(1:24)(4:25|(1:27)(1:31)|28|(1:30)(4:32|(2:34|(1:36)(3:37|59|38))(1:41)|55|42))|47|(1:49)|(1:51)(1:12)) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.acc.con1.rem.ste.vie9", "exc2", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r11 = com.bytedance.memoryx.StringBuilderCache.get();
        r11.append("Try exception occur ");
        r11.append(r0.getMessage());
        com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt.LJ(com.bytedance.memoryx.StringBuilderCache.release(r11));
        com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt.LJ("open raw_r_accessibility.txt file failed");
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0187, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0188, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.acc.con1.rem.ste.vie9", "exc2", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r2 = com.bytedance.memoryx.StringBuilderCache.get();
        r2.append("Try exception occur ");
        r2.append(r0.getMessage());
        com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt.LJ(com.bytedance.memoryx.StringBuilderCache.release(r2));
        com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt.LJ("replaceViewId failed");
        kotlin.Result.m1866constructorimpl(r4);
        r1.resumeWith(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.Boolean r20, kotlin.coroutines.Continuation<? super java.util.List<X.C084R>> r21) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Core.config.remote.step.ViewIdReplaceStep.LIZ(java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

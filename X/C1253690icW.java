package X;

import android.content.Intent;
import android.content.pm.ComponentInfo;
import com.ss.android.ugc.route_monitor.impl.route_out.components_config.SingleIntentComponentConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0icW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253690icW {
    public static C01UM LIZ;

    public static C01UM LIZ() {
        C01UM c01um;
        if (LIZ == null) {
            C1253790icg c1253790icg = C1253790icg.LIZIZ;
            if (c1253790icg.LIZIZ()) {
                c01um = c1253790icg.LJIIIIZZ();
            } else {
                c01um = new C01UM(null, null);
            }
            LIZ = c01um;
        }
        return LIZ;
    }

    public static boolean LIZLLL(ComponentInfo componentInfo) {
        return !Intrinsics.areEqual(C1251150iYQ.LIZIZ(null), LIZIZ(componentInfo));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.pm.ComponentInfo r10) {
        /*
            if (r10 == 0) goto L63
            android.content.pm.ApplicationInfo r6 = r10.applicationInfo
            if (r6 == 0) goto L63
            r2 = 101319(0x18bc7, float:1.41978E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L60
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L60
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = -108831638(0xfffffffff9835c6a, float:-8.525816E34)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 101319(0x18bc7, float:1.41978E-40)
            java.lang.String r4 = "android/content/pm/ApplicationInfo"
            java.lang.String r5 = "packageName"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L55
            java.lang.String r4 = "android/content/pm/ApplicationInfo"
            java.lang.String r5 = "packageName"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.String r8 = (java.lang.String) r8
        L52:
            if (r8 == 0) goto L63
            return r8
        L55:
            java.lang.String r8 = r6.packageName
            java.lang.String r4 = "android/content/pm/ApplicationInfo"
            java.lang.String r5 = "packageName"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L52
        L60:
            java.lang.String r8 = r6.packageName
            goto L52
        L63:
            java.lang.String r8 = ""
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1253690icW.LIZIZ(android.content.pm.ComponentInfo):java.lang.String");
    }

    public static boolean LIZJ(Intent intent, ComponentInfo componentInfo) {
        String str;
        List<String> list;
        SingleIntentComponentConfig singleIntentComponentConfig;
        String action = intent.getAction();
        C01UM c01umLIZ = LIZ();
        if (c01umLIZ == null) {
            Intrinsics.throwNpe();
        }
        Map<String, SingleIntentComponentConfig> map = c01umLIZ.LIZ;
        if (map != null && (singleIntentComponentConfig = map.get(action)) != null) {
            return Intrinsics.areEqual(singleIntentComponentConfig.getPackageName(), LIZIZ(componentInfo));
        }
        String strLIZIZ = LIZIZ(componentInfo);
        if (componentInfo == null || (str = componentInfo.name) == null) {
            str = "";
        }
        C01UM c01umLIZ2 = LIZ();
        if (c01umLIZ2 == null) {
            Intrinsics.throwNpe();
        }
        Map<String, List<String>> map2 = c01umLIZ2.LIZIZ;
        if (map2 != null && (list = map2.get(strLIZIZ)) != null && list.contains(str)) {
            return true;
        }
        return false;
    }
}

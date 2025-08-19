package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HHV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHV {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Context context) {
        List<ResolveInfo> listQueryIntentServices;
        Intent intent = new Intent("android.accessibilityservice.AccessibilityService");
        intent.setPackage(context.getPackageName());
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null || (listQueryIntentServices = packageManager.queryIntentServices(intent, 0)) == null || listQueryIntentServices.size() <= 0) {
            return false;
        }
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            String str = resolveInfo.serviceInfo.packageName;
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            String name = resolveInfo.serviceInfo.name;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNull(str);
            sb.append(StringsKt__StringsKt.removePrefix(name, (CharSequence) str));
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNull(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("accessibilityScreenReaderService:");
            sb2.append(strRelease);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
            TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
            String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("settingValue = ");
            sb3.append(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString);
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb3));
            if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString != null) {
                simpleStringSplitter.setString(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString);
                while (simpleStringSplitter.hasNext()) {
                    String next = simpleStringSplitter.next();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("accessibilityService = ");
                    sb4.append(next);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb4));
                    Intrinsics.checkNotNull(next);
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) next, new String[]{"/"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 2) {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default((String) listSplit$default.get(1), str, "/", false, 4, (Object) null);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append((String) listSplit$default.get(0));
                        sb5.append(strReplace$default);
                        if (Intrinsics.areEqual(strRelease, StringBuilderCache.release(sb5))) {
                            return true;
                        }
                    }
                    if (StringsKt__StringsJVMKt.equals(next, strRelease, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.view.accessibility.AccessibilityManager r10, android.content.Context r11) {
        /*
            r3 = 101307(0x18bbb, float:1.41961E-40)
            r7 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r2 = 1
            if (r0 != 0) goto L71
            java.lang.Object[] r8 = new java.lang.Object[r2]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 0
            r8[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L71
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r10.<init>(r1, r0)
            r0 = -1692964954(0xffffffff9b1767a6, float:-1.2523918E-22)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 101307(0x18bbb, float:1.41961E-40)
            java.lang.String r5 = "android/view/accessibility/AccessibilityManager"
            java.lang.String r6 = "getEnabledAccessibilityServiceList"
            java.lang.String r9 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L47:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "accessibilityServices:"
            r2.append(r1)
            int r1 = r0.size()
            r2.append(r1)
            java.lang.String r1 = ",packageName = "
            r2.append(r1)
            java.lang.String r1 = r11.getPackageName()
            r2.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt.LJ(r1)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            return r0
        L71:
            java.util.List r0 = r7.getEnabledAccessibilityServiceList(r2)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HHV.LIZ(android.view.accessibility.AccessibilityManager, android.content.Context):boolean");
    }

    public static void LIZJ(Context context, AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener accessibilityTouchExplorationStateChangeListener) {
        AccessibilityManager accessibilityManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessibilityStateChangeListener, "accessibilityStateChangeListener");
        Intrinsics.checkNotNullParameter(accessibilityTouchExplorationStateChangeListener, "accessibilityTouchExplorationStateChangeListener");
        try {
            Object systemService = context.getSystemService("accessibility");
            if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null) {
                accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
                accessibilityManager.addTouchExplorationStateChangeListener(accessibilityTouchExplorationStateChangeListener);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.too1.acc8", "obs1accsta1cha", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
            AccessibilityCommonToolExtKt.LJ(O.C("observerAccessibilityServiceState exception occur ", e.getMessage()));
        }
    }
}

package com.bytedance.android.ec.core.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class AccessibilityUtil {
    public static final AccessibilityUtil INSTANCE = new AccessibilityUtil();

    public final boolean isAccessibilityEnabled() {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext == null) {
            return false;
        }
        try {
            Object systemService = applicationContext.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            boolean zIsEnabled = ((AccessibilityManager) systemService).isEnabled();
            boolean zLIZJ = LIZJ(applicationContext);
            if (!zIsEnabled || !zLIZJ) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.acc22", "isaccena2", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @JvmStatic
    public static final void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAccessibility(4);
        }
    }

    @JvmStatic
    public static final void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT >= 26) {
            view.setFocusable(0);
            view.setImportantForAccessibility(2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.content.Context r24) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.utils.AccessibilityUtil.LIZJ(android.content.Context):boolean");
    }

    @JvmStatic
    public static final void LIZ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            view.setImportantForAccessibility(1);
        } else {
            view.setImportantForAccessibility(4);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            view.setFocusable(z ? 1 : 0);
        }
    }

    public static boolean LIZIZ(Context context, String str) {
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services");
        if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString != null) {
            simpleStringSplitter.setString(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString);
            while (simpleStringSplitter.hasNext()) {
                if (StringsKt__StringsJVMKt.equals(simpleStringSplitter.next(), str, true)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}

package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ipc.IPCOpt;
import com.ss.android.ugc.aweme.ipc.IPCOptDevAB;

/* renamed from: X.0HHR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHR {
    public static boolean LIZIZ(Context context) {
        if ((!IPCOptDevAB.INSTANCE.checkAccessibility() || IPCOpt.isAccessibilityEnabled(context)) && context != null) {
            try {
                boolean zIsEnabled = ((AccessibilityManager) context.getSystemService("accessibility")).isEnabled();
                boolean zLIZLLL = LIZLLL(context, false);
                if (zIsEnabled && zLIZLLL) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static void LIZ(View view, final String str) {
        if (view == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.05Aa
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (!TextUtils.isEmpty(str)) {
                    accessibilityNodeInfoCompat.setContentDescription(str);
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                }
            }
        });
    }

    public static void LJ(View view, final C0T9N c0t9n) {
        if (view == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0X4I
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                C0T9N c0t9n2 = c0t9n;
                if (c0t9n2 != null) {
                    c0t9n2.LIZ(view2, accessibilityNodeInfoCompat);
                }
            }
        });
    }

    public static boolean LIZJ(Context context, String str) {
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(':');
        String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(context.getApplicationContext().getContentResolver(), "enabled_accessibility_services");
        if (strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString != null) {
            simpleStringSplitter.setString(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString);
            while (simpleStringSplitter.hasNext()) {
                if (simpleStringSplitter.next().equalsIgnoreCase(str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(android.content.Context r23, boolean r24) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HHR.LIZLLL(android.content.Context, boolean):boolean");
    }
}

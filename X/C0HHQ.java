package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;

/* renamed from: X.0HHQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHQ {
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r24) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HHQ.LIZIZ(android.content.Context):boolean");
    }

    public static void LIZJ(View view, final InterfaceC832040Wdj interfaceC832040Wdj) {
        if (view == null) {
            return;
        }
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0Wdo
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                InterfaceC832040Wdj interfaceC832040Wdj2 = interfaceC832040Wdj;
                if (interfaceC832040Wdj2 != null) {
                    interfaceC832040Wdj2.LIZ(accessibilityNodeInfoCompat);
                }
            }
        });
    }

    public static boolean LIZ(Context context, String str) {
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
}

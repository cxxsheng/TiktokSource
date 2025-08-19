package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.util.List;

/* renamed from: X.0QZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676670QZi {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.view.View r4, java.util.List r5) {
        /*
            r3 = 1
            if (r5 == 0) goto L20
            if (r4 == 0) goto L22
            int r0 = r4.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r5.contains(r0)
            if (r0 == 0) goto L20
            r2 = 1
        L14:
            r1 = -1
            if (r4 == 0) goto L22
            int r0 = r4.getId()
            if (r0 == r1) goto L22
            if (r2 != 0) goto L22
            return r3
        L20:
            r2 = 0
            goto L14
        L22:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C676670QZi.LIZJ(android.view.View, java.util.List):boolean");
    }

    public static void LIZ(View view, List list, boolean z) {
        if (LIZJ(view, list) && view != null && view.isEnabled() != z) {
            view.setEnabled(z);
        }
    }

    public static void LIZIZ(View view, List list, boolean z) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                if (!LIZJ(view, list)) {
                    return;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    LIZ(view, list, z);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, list, z);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                        LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, list, z);
                    }
                }
                return;
            }
        }
        LIZ(view, list, z);
    }
}

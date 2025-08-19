package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C511620JvB {
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view instanceof InterfaceC511610JvA) {
            ((InterfaceC511610JvA) view).onThemeChanged(i);
            return;
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            LIZ(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        }
    }
}

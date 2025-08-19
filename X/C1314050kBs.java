package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314050kBs {
    public static final int[] LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        float f = 1;
        return new int[]{view.getWidth(), view.getHeight(), (int) (r6[0] - ((view.getPivotX() * (f - view.getScaleX())) + view.getTranslationX())), (int) (r6[1] - ((view.getPivotY() * (f - view.getScaleY())) + view.getTranslationY()))};
    }
}

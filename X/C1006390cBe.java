package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006390cBe {
    public static final C1006380cBd LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return new C1006380cBd(DimensUtilKt.getPx2Dp(Integer.valueOf(iArr[1])), DimensUtilKt.getPx2Dp(Integer.valueOf(iArr[0])), DimensUtilKt.getPx2Dp(Integer.valueOf(view.getWidth())), DimensUtilKt.getPx2Dp(Integer.valueOf(view.getHeight())));
    }
}

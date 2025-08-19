package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072030dtW {
    public final int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LargeFontStyleHelper.Attr.LJIIIZ(context) + LIZIZ(context);
    }

    public final int LIZIZ(Context context) throws Resources.NotFoundException {
        int iRoundToInt;
        WindowInsetsCompat rootWindowInsets;
        Insets insets;
        Integer numValueOf;
        int navigationBarHeight = ScreenUtils.getNavigationBarHeight();
        if ((context instanceof Activity) && (rootWindowInsets = ViewCompat.getRootWindowInsets(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()))) != null && (insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars())) != null && (numValueOf = Integer.valueOf(insets.bottom)) != null && numValueOf.intValue() >= 0) {
            navigationBarHeight = numValueOf.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBottomContainerPaddingBottom navHeight ");
        sb.append(navigationBarHeight);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        if (navigationBarHeight < 0 || (iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - navigationBarHeight) <= 0) {
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getBottomContainerPaddingBottom delta ");
        sb2.append(iRoundToInt);
        C105Y.LIZ(this, StringBuilderCache.release(sb2));
        return iRoundToInt;
    }
}

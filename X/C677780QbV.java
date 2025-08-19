package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677780QbV {
    @JvmStatic
    public static C677770QbU LIZ(Context context, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        C677770QbU c677770QbU = new C677770QbU(context);
        SimpleDraweeView simpleDraweeView = null;
        if (z) {
            c677770QbU.setText(i);
        } else {
            StyleTextView styleTextView = c677770QbU.b;
            if (styleTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolTv");
                styleTextView = null;
            }
            styleTextView.setVisibility(8);
        }
        c677770QbU.setIcon(i2);
        if (z2) {
            StyleTextView styleTextView2 = c677770QbU.b;
            if (styleTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolTv");
                styleTextView2 = null;
            }
            styleTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c677770QbU.getContext().getResources(), R.color.__res_0x7f061b77));
            SimpleDraweeView simpleDraweeView2 = c677770QbU.c;
            if (simpleDraweeView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mToolIv");
            } else {
                simpleDraweeView = simpleDraweeView2;
            }
            simpleDraweeView.setAlpha(0.5f);
        }
        return c677770QbU;
    }
}

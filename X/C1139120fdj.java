package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139120fdj {
    public static final Drawable LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060d3c));
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 12.0f));
        return gradientDrawable;
    }
}

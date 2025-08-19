package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DYF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DYF {
    public static final void LIZ(Context context, AttributeSet attributeSet, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (view == null) {
            return;
        }
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, attributeSet, true);
        backgroundDrawable.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        ECDensityUtil.INSTANCE.getClass();
        backgroundDrawable.setCornerRadius(ECDensityUtil.LIZJ(12, context, true));
        backgroundDrawable.invalidate();
        view.setBackground(backgroundDrawable);
    }
}

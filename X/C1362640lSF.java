package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lSF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362640lSF {
    public static C1362650lSG LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(UIUtils.getScreenWidth(context), (int) UIUtils.dip2Px(context, 8.0f));
        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(context, 8.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        return new C1362650lSG(view);
    }
}

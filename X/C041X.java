package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041X, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C041X {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, SmartImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        if (i > i2) {
            layoutParams.width = UnitUtils.dp2px(166.0d);
            layoutParams.height = UnitUtils.dp2px(124.0d);
        } else if (i < i2) {
            layoutParams.width = UnitUtils.dp2px(124.0d);
            layoutParams.height = UnitUtils.dp2px(166.0d);
        } else {
            layoutParams.width = UnitUtils.dp2px(166.0d);
            layoutParams.height = UnitUtils.dp2px(166.0d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}

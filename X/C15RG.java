package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.commentv3.data.ItemViewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RG {
    public static final /* synthetic */ int LIZ = 0;

    public static C15SV LIZ(int i, ViewGroup viewGroup) {
        C15SV c15sv;
        if (i == ItemViewType.SLICE_TAB_FILTER.getType()) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c15sv = new C2147408Mr(context);
        } else {
            Context context2 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c15sv = new C15SV(context2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c15sv, new FrameLayout.LayoutParams(-1, -2));
        return c15sv;
    }
}

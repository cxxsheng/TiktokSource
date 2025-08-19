package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991570bnk {
    public static C991660bnt LIZ(ViewGroup parent, C991430bnW viewModel) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        RoundFrameLayout roundFrameLayout = new RoundFrameLayout(context, null, 6, 0);
        StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
        layoutParams.setFullSpan(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundFrameLayout, layoutParams);
        return new C991660bnt(roundFrameLayout, viewModel);
    }
}

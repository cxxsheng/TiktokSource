package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zhk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910410zhk {
    public static C1910430zhm LIZ(ViewGroup parent, DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        RoundFrameLayout roundFrameLayout = new RoundFrameLayout(context, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundFrameLayout, new StaggeredGridLayoutManager.LayoutParams(-1, -2));
        return new C1910430zhm(roundFrameLayout, viewModel);
    }
}

package X;

import android.util.TypedValue;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.business.integration.IntegratedLoginViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VCK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCK {
    public final C0VDG LIZ;

    public C0VCK(LinearLayout container, C0VDR multiUserViewHolderConfig, IntegratedLoginViewModel viewModel, C0VCX fragmentViewModel, C0VCJ clickListener) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(multiUserViewHolderConfig, "multiUserViewHolderConfig");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(fragmentViewModel, "fragmentViewModel");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        RecyclerView recyclerView = new RecyclerView(container.getContext());
        C0VDG c0vdg = new C0VDG(clickListener, viewModel, multiUserViewHolderConfig, fragmentViewModel);
        this.LIZ = c0vdg;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 24;
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        recyclerView.setAdapter(c0vdg);
        recyclerView.setLayoutManager(new LinearLayoutManager(container.getContext()));
        container.addView(recyclerView, layoutParams);
    }
}

package X;

import android.util.TypedValue;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvFragmentConfig;
import com.ss.android.ugc.aweme.account.business.trusted.TrustedEnvViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VC7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VC7 {
    public final C0VDH LIZ;

    public final void LIZ(List<TrustedEnvFragmentConfig> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TrustedEnvFragmentConfig trustedEnvFragmentConfig = (TrustedEnvFragmentConfig) CollectionsKt___CollectionsKt.firstOrNull((List) data);
        if (trustedEnvFragmentConfig != null) {
            trustedEnvFragmentConfig.f = true;
        }
        C0VDH c0vdh = this.LIZ;
        if (c0vdh != null) {
            c0vdh.d = data;
            c0vdh.notifyDataSetChanged();
        }
    }

    public C0VC7(LinearLayout container, C0VDR viewHolderConfig, TrustedEnvViewModel trustedViewModel, C05CM clickListener) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(viewHolderConfig, "viewHolderConfig");
        Intrinsics.checkNotNullParameter(trustedViewModel, "trustedViewModel");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        RecyclerView recyclerView = new RecyclerView(container.getContext());
        C0VDH c0vdh = new C0VDH(clickListener, trustedViewModel, viewHolderConfig);
        this.LIZ = c0vdh;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        float f = 24;
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        recyclerView.setAdapter(c0vdh);
        recyclerView.setLayoutManager(new LinearLayoutManager(container.getContext()));
        container.addView(recyclerView, layoutParams);
    }
}

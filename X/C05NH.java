package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05NH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05NH {
    public static C1187050gt2 LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = new View(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(parent.getContext().getResources(), R.color.__res_0x7f0600f2));
        view.setImportantForAccessibility(2);
        SmartImageView smartImageView = new SmartImageView(parent.getContext());
        LinearLayout linearLayout = new LinearLayout(parent.getContext());
        linearLayout.setGravity(16);
        linearLayout.addView(view);
        linearLayout.addView(smartImageView);
        return new C1187050gt2(linearLayout, view, smartImageView);
    }
}

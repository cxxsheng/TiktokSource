package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048700dHt {
    public final Context LIZ;
    public final boolean LIZIZ;
    public TextView LIZJ;
    public ViewGroup LIZLLL;
    public ViewGroup LJ;
    public ViewGroup LJFF;

    public C1048700dHt(Context context, boolean z) {
        this.LIZ = context;
        this.LIZIZ = z;
        if (context instanceof FragmentActivity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1041280d5v.LIZIZ((FragmentActivity) context);
        }
    }

    public final void LIZ(TextView textView, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3) {
        Drawable drawable;
        this.LIZJ = textView;
        this.LJFF = viewGroup;
        this.LJ = viewGroup2;
        this.LIZLLL = viewGroup3;
        if (!this.LIZIZ) {
            if (viewGroup3 != null) {
                viewGroup3.setPadding(viewGroup3.getPaddingLeft(), viewGroup3.getPaddingTop(), 0, viewGroup3.getPaddingBottom());
            }
            ViewGroup viewGroup4 = this.LJ;
            if (viewGroup4 != null) {
                viewGroup4.setPadding(viewGroup4.getPaddingLeft(), viewGroup4.getPaddingTop(), 0, viewGroup4.getPaddingBottom());
            }
        }
        ViewGroup viewGroup5 = this.LJFF;
        if (viewGroup5 != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup5.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -2;
            }
            if (viewGroup5.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                if (this.LIZIZ) {
                    ViewGroup.LayoutParams layoutParams2 = viewGroup5.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    ViewGroup.LayoutParams layoutParams3 = viewGroup5.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            viewGroup5.requestLayout();
        }
        TextView textView2 = this.LIZJ;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        if (this.LIZIZ && !C1068910doU.LIZIZ.LIZIZ(this.LIZ)) {
            LongerVideoProxyService.landscapeService().LJ();
            ViewGroup viewGroup6 = this.LIZLLL;
            if (viewGroup6 != null) {
                Context context = this.LIZ;
                if (context != null) {
                    drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0807e4);
                } else {
                    drawable = null;
                }
                viewGroup6.setBackground(drawable);
            }
        }
    }
}

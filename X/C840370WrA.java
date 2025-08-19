package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840370WrA extends RecyclerView.ViewHolder {
    public final Context a;
    public final TextView b;
    public final int c;
    public final SmartImageView d;
    public C840420WrF e;
    public final /* synthetic */ C840390WrC f;

    public C840370WrA() {
        throw null;
    }

    public final boolean i2(C840420WrF data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        String str = data.LIZIZ;
        if (str == null) {
            str = "";
        }
        if (data.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), this.b.getPaint(), h2(z)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(0.0f, 1.0f).setIncludePad(false).build();
        Intrinsics.checkNotNullExpressionValue(staticLayoutBuild, "build(...)");
        if (staticLayoutBuild.getLineCount() > 1) {
            return true;
        }
        return false;
    }

    public final int h2(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        ViewGroup.MarginLayoutParams marginLayoutParams6;
        int screenWidth = (ScreenUtils.getScreenWidth(this.a) - this.f.LIZJ.getPaddingLeft()) - this.f.LIZJ.getPaddingRight();
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int i6 = 0;
        if (marginLayoutParams != null) {
            i = marginLayoutParams.leftMargin;
        } else {
            i = 0;
        }
        int i7 = screenWidth - i;
        ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams6 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i2 = marginLayoutParams6.rightMargin;
        } else {
            i2 = 0;
        }
        int i8 = i7 - i2;
        ViewGroup.LayoutParams layoutParams3 = this.f.LJ.getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            i3 = marginLayoutParams5.leftMargin;
        } else {
            i3 = 0;
        }
        int i9 = i8 - i3;
        ViewGroup.LayoutParams layoutParams4 = this.f.LJ.getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            i4 = marginLayoutParams4.rightMargin;
        } else {
            i4 = 0;
        }
        int i10 = i9 - i4;
        int i11 = this.c;
        ViewGroup.LayoutParams layoutParams5 = this.d.getLayoutParams();
        if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
            i5 = marginLayoutParams3.leftMargin;
        } else {
            i5 = 0;
        }
        int i12 = i11 + i5;
        ViewGroup.LayoutParams layoutParams6 = this.d.getLayoutParams();
        if ((layoutParams6 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6) != null) {
            i6 = marginLayoutParams2.rightMargin;
        }
        int i13 = i12 + i6;
        if (z) {
            return i10 - i13;
        }
        return i10;
    }

    public C840370WrA(C840390WrC c840390WrC, Context context, Function1 function1, int i) {
        FrameLayout rootLayout;
        if ((i & 2) != 0) {
            rootLayout = new FrameLayout(context);
        } else {
            rootLayout = null;
        }
        function1 = (i & 4) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.f = c840390WrC;
        super(rootLayout);
        this.a = context;
        TextView textView = new TextView(context);
        textView.setTextSize(16.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        float f = 12;
        float f2 = 10;
        layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        this.b = textView;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = iRoundToInt;
        SmartImageView smartImageView = new SmartImageView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iRoundToInt, iRoundToInt);
        layoutParams2.setMargins(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams2);
        smartImageView.setVisibility(8);
        this.d = smartImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootLayout, new ACListenerS16S0200000_2(function1, this, 923));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        float f3 = 5;
        layoutParams3.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams3);
        linearLayout.setGravity(16);
        linearLayout.setBackground(C813880VpX.LIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout.getContext(), R.color.__res_0x7f06001d), 60));
        linearLayout.addView(textView);
        linearLayout.addView(smartImageView);
        rootLayout.addView(linearLayout);
    }
}

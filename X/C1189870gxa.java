package X;

import Y.ACListenerS39S0200000_26;
import android.content.Context;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchSugFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189870gxa extends RecyclerView.ViewHolder {
    public final TextView a;
    public final TextView b;
    public SuggestWord c;
    public final /* synthetic */ C1189880gxb d;

    public C1189870gxa() {
        throw null;
    }

    public C1189870gxa(C1189880gxb c1189880gxb, Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        VisualSearchSugFragment visualSearchSugFragment = c1189880gxb.i;
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
        int i = c1189880gxb.d;
        linearLayout.setPadding(i, 0, i, 0);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new ViewGroup.LayoutParams(-1, c1189880gxb.f));
        linearLayout.addView(linearLayout2);
        View view = new View(visualSearchSugFragment.requireContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, 1));
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0600f2));
        linearLayout.addView(view);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = c1189880gxb;
        super(linearLayout);
        ImageView imageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(SearchTools.LJII(16)), MathKt__MathJVMKt.roundToInt(SearchTools.LJII(16))));
        imageView.setImageResource(R.drawable.__res_0x7f082d8c);
        TextView textView = new TextView(context);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        textView.setTextSize(17.0f);
        textView.setMaxLines(1);
        textView.setSingleLine();
        textView.setGravity(16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        marginLayoutParams.setMargins(c1189880gxb.b, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        this.a = textView;
        TextView textView2 = new TextView(context);
        textView2.setBackgroundResource(R.drawable.__res_0x7f0853c9);
        textView2.setTextSize(12.0f);
        textView2.setGravity(17);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601c0));
        int i2 = c1189880gxb.a;
        textView2.setPadding(i2, 0, i2, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams((int) C850710XIs.LIZIZ(56), (int) C850710XIs.LIZIZ(20));
        marginLayoutParams2.setMargins(c1189880gxb.a, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams2);
        this.b = textView2;
        ImageView imageView2 = new ImageView(context);
        VisualSearchSugFragment visualSearchSugFragment2 = c1189880gxb.i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(SearchTools.LJII(28)), MathKt__MathJVMKt.roundToInt(SearchTools.LJII(28))));
        int i3 = c1189880gxb.c;
        int i4 = i3 / 2;
        imageView2.setPadding(i3, i4, 0, i4);
        imageView2.setImageResource(R.drawable.__res_0x7f082ae1);
        imageView2.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS39S0200000_26(this, visualSearchSugFragment2, 29));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.LinearLayout");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, c1189880gxb.f);
        layoutParams.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams);
        linearLayout3.addView(textView);
        linearLayout3.addView(textView2);
        viewGroup.addView(imageView);
        viewGroup.addView(linearLayout3);
        viewGroup.addView(imageView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS39S0200000_26(this, c1189880gxb.i, 28));
    }
}

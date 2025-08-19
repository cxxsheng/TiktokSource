package X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.adapter.performance.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceStruct;
import com.ss.android.ugc.aweme.music.model.PerformanceInfoList;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349960l7n extends RecyclerView.ViewHolder implements InterfaceC1220650hlE {
    public final C0BGW a;
    public final View b;
    public final View c;
    public final Lazy d;

    @Override // X.InterfaceC1220650hlE
    public final void LJII() {
        this.a.bf();
    }

    @Override // X.InterfaceC1220650hlE
    public final void LLIILZL() {
        this.a.ur();
    }

    public final void h2(PerformanceInfoList performanceInfo) {
        int i;
        Intrinsics.checkNotNullParameter(performanceInfo, "performanceInfo");
        View view = this.c;
        if (view != null) {
            if (performanceInfo.hasMore()) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        List<MusicPerformanceStruct> list = performanceInfo.getList();
        if (list != null) {
            C0BGV c0bgv = (C0BGV) this.d.getValue();
            c0bgv.getClass();
            c0bgv.b.clear();
            c0bgv.b.addAll(list);
            c0bgv.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1349960l7n(View itemView, C0BGW interaction) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int marginStart;
        int marginStart2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i31);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2vu_res_0x7f0abb7b);
        ScrollToOpenLayout scrollToOpenLayout = (ScrollToOpenLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wy__res_0x7f0a9619);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.spn);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pn1);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 434));
        this.d = lazy;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setImportantForAccessibility(2);
        }
        if (textView2 != null) {
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
        }
        if (scrollToOpenLayout != null) {
            scrollToOpenLayout.setOnScrollToEndListener(this);
        }
        int marginEnd = 0;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.itemView.getContext(), 0, false));
            recyclerView.setAdapter((RecyclerView.Adapter) lazy.getValue());
            C1349890l7g c1349890l7g = new C1349890l7g();
            C1349920l7j c1349920l7j = new C1349920l7j(new InterfaceC1349930l7k() { // from class: X.0l7o
                @Override // X.InterfaceC1349930l7k
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1349930l7k
                public final void LIZ(int i) {
                    MusicPerformanceStruct musicPerformanceStruct = (MusicPerformanceStruct) CollectionsKt___CollectionsKt.getOrNull(((C0BGV) this.LIZ.d.getValue()).b, i);
                    if (musicPerformanceStruct != null) {
                        this.LIZ.a.jG(musicPerformanceStruct);
                    }
                }
            });
            c1349920l7j.LIZIZ = new C1349870l7e();
            c1349890l7g.a = c1349920l7j;
            recyclerView.addItemDecoration(c1349890l7g);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id._2vr_res_0x7f0abb78)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.nan)) != null) {
            TextPaint paint = textView.getPaint();
            String strSubstring = textView.getText().toString().substring(0, 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int iMeasureText = (int) paint.measureText(strSubstring);
            ProfileLargeFontModeUtil.LIZ.getClass();
            ProfileLargeFontModeUtil.LJJ(ProfileLargeFontModeUtil.LJIILJJIL(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            int i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width;
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginStart = marginLayoutParams3.getMarginStart() + marginLayoutParams3.getMarginEnd();
            } else {
                marginStart = 0;
            }
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                marginStart2 = marginLayoutParams2.getMarginStart() + marginLayoutParams2.getMarginEnd();
            } else {
                marginStart2 = 0;
            }
            int i2 = marginStart + marginStart2 + iMeasureText + i;
            if (i2 > 0) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams()) != null) {
                    layoutParams.width = i2;
                }
                if (scrollToOpenLayout != null) {
                    ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
                    if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                        marginEnd = marginLayoutParams.getMarginEnd();
                    }
                    scrollToOpenLayout.setScrollToEndPercent(1.0d - (marginEnd / i2));
                }
            }
        }
    }
}

package X;

import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.FilterBarConfig;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterMultiSelectPanel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187710gu6 extends FilterMultiSelectPanel {
    public static final List<Float> LJJIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(100.0f), Float.valueOf(70.0f), Float.valueOf(40.0f)});
    public static final List<Float> LJJIIZI;
    public RenderItem LJIJI;
    public int LJIJJ;
    public final boolean LJIJJLI;
    public final String LJIL;
    public final boolean LJJ;
    public final SmartImageView LJJI;
    public final DuxTextView LJJIFFI;
    public final LinearLayout LJJII;
    public final View LJJIII;
    public final DuxTextView LJJIIJ;
    public final LinearLayout LJJIIJZLJL;

    @Override // com.ss.android.ugc.aweme.search.filter.component.panel.FilterMultiSelectPanel
    public final void LIZ() {
        super.LIZ();
        this.LJIJJ = 0;
    }

    static {
        Float fValueOf = Float.valueOf(30.0f);
        LJJIIZI = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf});
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.panel.FilterMultiSelectPanel
    public final void LIZIZ(int i) {
        List<FilterBarConfig> barConfigs;
        FilterBarConfig filterBarConfig;
        View view;
        RenderItem renderItem = this.LJIJI;
        String icon = null;
        if (renderItem != null && (barConfigs = renderItem.getBarConfigs()) != null && (filterBarConfig = barConfigs.get(0)) != null) {
            IconStruct barLeftIcon = filterBarConfig.getBarLeftIcon();
            if (barLeftIcon != null) {
                icon = barLeftIcon.getIcon();
            }
            if (icon == null) {
                SmartImageView smartImageView = this.LJJI;
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
            } else {
                SmartImageView smartImageView2 = this.LJJI;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(0);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(icon)));
                lightenImageRequestBuilderLoad.into(this.LJJI);
                lightenImageRequestBuilderLoad.display();
            }
            View view2 = this.LIZ.j;
            if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() == 1 && (view = this.LJJIII) != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZIZ.getResources(), R.color.__res_0x7f06010b));
            }
            String barText = this.LIZ.v.LIZIZ;
            if (barText == null) {
                barText = filterBarConfig.getBarText();
            }
            DuxTextView duxTextView = this.LJJIFFI;
            if (duxTextView != null) {
                duxTextView.setText(barText);
            }
            DuxTextView duxTextView2 = this.LJJIIJ;
            if (duxTextView2 != null) {
                duxTextView2.setText(filterBarConfig.getBarBtnText());
            }
            LinearLayout linearLayout = this.LJJII;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS63S0100000_26(this, 60));
            }
        }
        super.LIZIZ(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187710gu6(FilterViewModel viewModel, Context context, RenderItem renderItem) throws Throwable {
        super(viewModel, context);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIJI = renderItem;
        this.LJIJJLI = true;
        this.LJIL = "输入城市名搜索";
        this.LJJ = true;
        LinearLayout linearLayout = new LinearLayout(context);
        this.LJJIIJZLJL = linearLayout;
        linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), this.LJIILJJIL));
        linearLayout.setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f8c, linearLayout, false);
        linearLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        linearLayout.addView(this.LIZJ);
        this.LJJI = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.w5o);
        this.LJJIFFI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.w5p);
        this.LJJII = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.w5m);
        this.LJJIIJ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.w5n);
        this.LJJIII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

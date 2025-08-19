package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.search.abtest.experiment.ColorConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.DistanceConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchRSStyleExperiment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ygz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885020Ygz extends AbsSearchViewHolder {
    public SearchResultParam h;
    public final TextView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885020Ygz(View itemView) {
        int cellRadius;
        String light;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        SearchRSStyleExperiment.Config config = SearchRSStyleExperiment.LIZ;
        if (config != null) {
            cellRadius = config.getCellRadius();
        } else {
            cellRadius = 8;
        }
        if (!C866130Xrc.LIZ()) {
            itemView.setOutlineProvider(new C10838045p(DuxUnitExtensionKt.dp2px(cellRadius)));
            itemView.setClipToOutline(true);
        } else {
            C0YN2.LJIIIZ(itemView, cellRadius, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06001d), true, true, true, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xcq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3lo_res_0x7f0ac033);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = textView;
        itemView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0Wcf
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
            }
        });
        if (config != null) {
            boolean zLIZ = C0Z8X.LIZ(getContext());
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = DuxUnitExtensionKt.dp2px(config.getCellHeight());
            marginLayoutParams.leftMargin = DuxUnitExtensionKt.dp2px(config.getCellRowSpace()) / 2;
            marginLayoutParams.rightMargin = DuxUnitExtensionKt.dp2px(config.getCellRowSpace()) / 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            ColorConfig cellBgColor = config.getCellBgColor();
            if (cellBgColor != null) {
                if (zLIZ) {
                    light = cellBgColor.getDark();
                } else {
                    light = cellBgColor.getLight();
                }
                Drawable background = viewGroup.getBackground();
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(light));
                } else if (light != null) {
                    viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(light));
                }
            }
            DistanceConfig wordMargin = config.getWordMargin();
            if (wordMargin != null) {
                viewGroup.setPadding(DuxUnitExtensionKt.dp2px(wordMargin.getLeft()), 0, DuxUnitExtensionKt.dp2px(wordMargin.getRight()), 0);
            }
            textView.setTextSize(config.getWordSize());
            C885050Yh2.LIZJ((int) config.getWordSize(), textView);
            config.getCellHeight();
            C885050Yh2.LIZLLL(config.getCellHeight115(), config.getCellHeight130(), viewGroup);
            C885050Yh2.LIZIZ(config.getIconWidth130(), config.getIconHeight130(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lmi));
            C866530XsG.LIZ(textView, config.getWordBold() == 1);
            ColorConfig wordColor = config.getWordColor();
            if (wordColor != null) {
                if (zLIZ) {
                    String dark = wordColor.getDark();
                    if (dark != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(dark));
                        return;
                    }
                    return;
                }
                String light2 = wordColor.getLight();
                if (light2 == null) {
                    return;
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(light2));
            }
        }
    }
}

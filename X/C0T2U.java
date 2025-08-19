package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontDrawableConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextFontTypeLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.view.TextSelectFontStyleGridLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.ugc.android.editor.base.view.CircleSeekBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS63S0301000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0T2U, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T2U {
    public static final TextStickerEditText.FillMode[] LIZ = {TextStickerEditText.FillMode.MODE_TEXT_COLOR, TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR, TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR, TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR};
    public static final Integer[] LIZIZ = {1, 2, 3, 4, 5};

    public static TextSelectFontStyleGridLayout LIZ(Context context, InterfaceC1371310lgE listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0624e9);
        TextFontTypeLayoutConfig textFontTypeLayoutConfig = new TextFontTypeLayoutConfig(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), new TextFontDrawableConfig(-1, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, -1), new TextFontDrawableConfig(0, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, 0, iRoundToInt, -1), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextSelectFontStyleGridLayout textSelectFontStyleGridLayout = new TextSelectFontStyleGridLayout(context, null, 0, 2);
        textSelectFontStyleGridLayout.setFontUIConfig(textFontTypeLayoutConfig);
        textSelectFontStyleGridLayout.LIZJ(C0T36.LJIIIIZZ().LJI());
        textSelectFontStyleGridLayout.setTag("tag_font_view");
        textSelectFontStyleGridLayout.setClickFontStyleListener(listener);
        return textSelectFontStyleGridLayout;
    }

    public static void LIZJ(Integer num, LinearLayout alignGroup, Drawable drawable) {
        Intrinsics.checkNotNullParameter(alignGroup, "alignGroup");
        int childCount = alignGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(alignGroup, i);
            int iIntValue = LIZIZ[i].intValue();
            if (num != null && num.intValue() == iIntValue) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(drawable);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
            }
        }
    }

    public static void LIZLLL(TextStickerEditText.FillMode fillMode, LinearLayout shadeGroup, Drawable drawable) {
        Intrinsics.checkNotNullParameter(shadeGroup, "shadeGroup");
        int childCount = shadeGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(shadeGroup, i);
            if (fillMode == LIZ[i]) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(drawable);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackground(null);
            }
        }
    }

    public static View LIZIZ(Context context, TextStickerEditText.FillMode fillMode, Integer num, Integer num2, Drawable drawable, Drawable drawable2, Function2 function2, Function2 function22, final Function1 function1, C740960SvD c740960SvD, Function1 function12) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2709, null, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wmk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1r8_res_0x7f0ab49d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        recyclerView.setTag("tag_bg_color_view");
        if (function12 != null) {
            recyclerView.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Xa
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    int itemCount = state.getItemCount();
                    if (childAdapterPosition == 0) {
                        outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else if (childAdapterPosition == itemCount - 1) {
                        outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                }
            });
            recyclerView.setItemAnimator(null);
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            recyclerView.setAdapter(new C05XX(function12));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2af_res_0x7f0ab81c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wua);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        CircleSeekBar circleSeekBar = (CircleSeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        circleSeekBar.setCustomTouchAllowance(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 13.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        circleSeekBar.setTag("tag_text_size_view");
        if (c740960SvD != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            circleSeekBar.setVisibility(0);
            circleSeekBar.setDrawProgressText(false);
            circleSeekBar.setOnSliderChangeListener(c740960SvD);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xz2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ae_res_0x7f0ab81b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        linearLayout.setTag("tag_text_model_view");
        linearLayout.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            C1373670lk2.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i), 300, new ALambdaS63S0301000_17(i, (int) linearLayout, (LinearLayout) drawable2, (Drawable) function2, (Function2<? super Integer, ? super TextStickerEditText.FillMode, Unit>) 7));
        }
        if (fillMode != null) {
            LIZLLL(fillMode, linearLayout, drawable2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ajn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ac_res_0x7f0ab819);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        linearLayout2.setTag("tag_text_align_view");
        linearLayout2.setVisibility(0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(0);
        int childCount2 = linearLayout2.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            C1373670lk2.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i2), 300, new ALambdaS63S0301000_17(i2, (int) linearLayout2, (LinearLayout) drawable, (Drawable) function22, (Function2<? super Integer, ? super TextStickerEditText.FillMode, Unit>) 8));
        }
        if (num != null) {
            LIZJ(Integer.valueOf(num.intValue()), linearLayout2, drawable);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d8a);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.d7__res_0x7f0a1f80);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        ColorSelectLayout colorSelectLayout = (ColorSelectLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ad_res_0x7f0ab81a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        colorSelectLayout.setTag("tag_text_color_view");
        colorSelectLayout.setNewStyle(true);
        if (function1 != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.setVisibility(0);
            colorSelectLayout.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0QbL
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i3) {
                    function1.invoke(Integer.valueOf(i3));
                }
            });
        }
        if (num2 != null) {
            colorSelectLayout.setSelectColorView(num2.intValue());
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

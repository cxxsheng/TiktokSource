package X;

import X.C1827250xXc;
import X.C1827270xXe;
import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827250xXc {
    public static final HashMap<Float, Float> LIZ = new HashMap<>();

    public static final Pair<FrameLayout, EffectResourceStickerView> LIZJ(C1827240xXb c1827240xXb, Context context) {
        Intrinsics.checkNotNullParameter(c1827240xXb, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ(c1827240xXb, context, false, 52.0f, 52.0f, -2.0f, -2.0f, -2.0f, 58.0f, null, 770);
    }

    public static final float LIZIZ(float f, Context context) {
        if (f >= 0.0f) {
            HashMap<Float, Float> map = LIZ;
            Float f2 = map.get(Float.valueOf(f));
            if (f2 != null) {
                return f2.floatValue();
            }
            float fDip2Px = UIUtils.dip2Px(context, f);
            map.put(Float.valueOf(f), Float.valueOf(fDip2Px));
            return fDip2Px;
        }
        return f;
    }

    public static final Pair<FrameLayout, EffectResourceStickerView> LIZLLL(C1827240xXb c1827240xXb, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(c1827240xXb, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ(c1827240xXb, context, z, 0.0f, 0.0f, c1827240xXb.LJII, c1827240xXb.LJIIIIZZ, 0.0f, 0.0f, null, 972);
    }

    public static Pair LIZ(final C1827240xXb c1827240xXb, final Context context, boolean z, float f, float f2, float f3, float f4, float f5, float f6, Function1 function1, int i) {
        AFLambdaS394S0000000_36 configLayout;
        AFLambdaS394S0000000_36 configureImageView = function1;
        float f7 = f6;
        float f8 = f5;
        float f9 = f4;
        float f10 = f3;
        final float f11 = f2;
        final float f12 = f;
        final boolean z2 = z;
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            f12 = c1827240xXb.LJFF;
        }
        if ((i & 8) != 0) {
            f11 = c1827240xXb.LJI;
        }
        if ((i & 16) != 0) {
            f10 = c1827240xXb.LJII;
        }
        if ((i & 32) != 0) {
            f9 = c1827240xXb.LJIIIIZZ;
        }
        if ((i & 64) != 0) {
            f8 = c1827240xXb.LJIIIZ;
        }
        if ((i & 128) != 0) {
            f7 = c1827240xXb.LJIIJ;
        }
        if ((i & 256) != 0) {
            configLayout = AFLambdaS394S0000000_36.get$arr$(151);
        } else {
            configLayout = null;
        }
        if ((i & 512) != 0) {
            configureImageView = AFLambdaS394S0000000_36.get$arr$(152);
        }
        Intrinsics.checkNotNullParameter(c1827240xXb, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configLayout, "configLayout");
        Intrinsics.checkNotNullParameter(configureImageView, "configureImageView");
        float f13 = c1827240xXb.LJIJI;
        final Function1 function12 = configureImageView;
        Function1<EffectResourceStickerView.Builder, Unit> function13 = new Function1<EffectResourceStickerView.Builder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.widget.EffectResourceStickerViewExtKt$createStickerHolderItemView$stickerView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EffectResourceStickerView.Builder builder) {
                EffectResourceStickerView.Builder createEffectResourceStickerView = builder;
                Intrinsics.checkNotNullParameter(createEffectResourceStickerView, "$this$createEffectResourceStickerView");
                createEffectResourceStickerView.setImageWidth((int) C1827250xXc.LIZIZ(f12, context));
                createEffectResourceStickerView.setImageHeight((int) C1827250xXc.LIZIZ(f11, context));
                createEffectResourceStickerView.setCircle(c1827240xXb.LIZ);
                createEffectResourceStickerView.setEnableBorder(true);
                createEffectResourceStickerView.setEnableText(c1827240xXb.LJIIZILJ);
                createEffectResourceStickerView.setTextMarquee(c1827240xXb.LJIJ);
                createEffectResourceStickerView.setTextMarginTop(c1827240xXb.LJIL);
                createEffectResourceStickerView.setTextMarginBottom(c1827240xXb.LJJ);
                createEffectResourceStickerView.setBorderColorRes(c1827240xXb.LIZIZ);
                createEffectResourceStickerView.setTextSelectedColor(c1827240xXb.LJJI);
                createEffectResourceStickerView.setTextDefaultColor(c1827240xXb.LJJIFFI);
                createEffectResourceStickerView.setEnableSelectBold(c1827240xXb.LJJII);
                createEffectResourceStickerView.setBorderAdjustDP(c1827240xXb.LJJIII);
                createEffectResourceStickerView.setDownloadIconRes(c1827240xXb.LJIIL);
                createEffectResourceStickerView.setLoadingIconRes(c1827240xXb.LJIILIIL);
                createEffectResourceStickerView.setRoundRadius((int) C1827250xXc.LIZIZ(c1827240xXb.LIZLLL, context));
                createEffectResourceStickerView.setRoundRadiusForIcon((int) C1827250xXc.LIZIZ(c1827240xXb.LIZJ, context));
                createEffectResourceStickerView.setBorderWidth(c1827240xXb.LJ);
                createEffectResourceStickerView.setEnableDotView(c1827240xXb.LJJIIJ);
                createEffectResourceStickerView.setShouldShowDownloadImg(c1827240xXb.LJJIJ);
                createEffectResourceStickerView.setUseCenterLoadingImg(c1827240xXb.LJJIJIIJI);
                createEffectResourceStickerView.setUseShadowBorder(c1827240xXb.LJJIJIIJIL);
                createEffectResourceStickerView.setUseNewTextEllipse(c1827240xXb.LJJIJL);
                createEffectResourceStickerView.setSimpleLayoutMode(true);
                createEffectResourceStickerView.setEnhancedLoadingEnabled(z2);
                createEffectResourceStickerView.setUseRetryView(c1827240xXb.LJJJJJ);
                createEffectResourceStickerView.setShadowBorderBGColor(c1827240xXb.LJJJLIIL);
                createEffectResourceStickerView.setEnableTemplateEdit(c1827240xXb.LJJJJLI);
                createEffectResourceStickerView.setTextLengthMachIconSize(c1827240xXb.LJJJJLL);
                createEffectResourceStickerView.setTextSize((int) c1827240xXb.LJIJI);
                Function1<? super C1827270xXe, Unit> function14 = c1827240xXb.LJIILLIIL;
                if (function14 != null) {
                    function14.invoke(createEffectResourceStickerView);
                }
                function12.invoke(createEffectResourceStickerView);
                return Unit.INSTANCE;
            }
        };
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(context);
        function13.invoke(builder);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        if (AVViewConfig.LJII.LIZ().LIZIZ) {
            TextView textView = effectResourceStickerViewBuild.getTextView();
            if (textView != null) {
                textView.setTextSize(12.0f);
            }
            TextView textView2 = effectResourceStickerViewBuild.getTextView();
            if (textView2 != null) {
                C0X0R.LIZJ(textView2);
            }
        } else {
            TextView textView3 = effectResourceStickerViewBuild.getTextView();
            if (textView3 != null) {
                if (f13 <= 0.0f) {
                    f13 = 11.0f;
                }
                textView3.setTextSize(f13);
            }
            TextView textView4 = effectResourceStickerViewBuild.getTextView();
            if (textView4 != null) {
                textView4.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) LIZIZ(f10, context), (int) LIZIZ(f9, context));
        layoutParams.gravity = 17;
        configLayout.invoke(layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(effectResourceStickerViewBuild, layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams((int) LIZIZ(f8, context), (int) LIZIZ(f7, context)));
        frameLayout.addView(effectResourceStickerViewBuild);
        return TuplesKt.to(frameLayout, effectResourceStickerViewBuild);
    }
}

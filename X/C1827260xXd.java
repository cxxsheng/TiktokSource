package X;

import X.C1827260xXd;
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
import com.ss.android.ugc.tools.view.widget.textimageview.NewEffectResourceStickerView;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827260xXd {
    public static final HashMap<Float, Float> LIZ = new HashMap<>();

    public static final float LIZ(float f, Context context) {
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

    public static final Pair<FrameLayout, EffectResourceStickerView> LIZIZ(final C1827240xXb c1827240xXb, final Context context) {
        Intrinsics.checkNotNullParameter(c1827240xXb, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        final float f = 44.0f;
        final boolean z = true;
        AFLambdaS394S0000000_36 configLayout = AFLambdaS394S0000000_36.get$arr$(153);
        final AFLambdaS394S0000000_36 configureImageView = AFLambdaS394S0000000_36.get$arr$(154);
        Intrinsics.checkNotNullParameter(configLayout, "configLayout");
        Intrinsics.checkNotNullParameter(configureImageView, "configureImageView");
        int i = c1827240xXb.LJJJIL;
        boolean z2 = c1827240xXb.LJJJI;
        float f2 = c1827240xXb.LJIIJJI;
        int iLJIIIZ = C706770RhA.LJIIIZ(context);
        if (z2) {
            if (i == 3) {
                f2 = 30.0f;
            } else {
                f2 = 18.0f;
            }
        }
        float f3 = iLJIIIZ;
        float f4 = i;
        final int iLIZ = (int) (((f3 - (LIZ(f2, context) * f4)) - LIZ(8.0f, context)) / f4);
        Function1<NewEffectResourceStickerView.Builder, Unit> function1 = new Function1<NewEffectResourceStickerView.Builder, Unit>() { // from class: com.ss.android.ugc.aweme.sticker.widget.NewEffectResourceStickerViewExtKt$createNewStickerHolderItemView$stickerView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NewEffectResourceStickerView.Builder builder) {
                NewEffectResourceStickerView.Builder createNewEffectResourceStickerView = builder;
                Intrinsics.checkNotNullParameter(createNewEffectResourceStickerView, "$this$createNewEffectResourceStickerView");
                createNewEffectResourceStickerView.setImageWidth((int) C1827260xXd.LIZ(f, context));
                createNewEffectResourceStickerView.setImageHeight((int) C1827260xXd.LIZ(f, context));
                createNewEffectResourceStickerView.setContainerWidth(iLIZ);
                createNewEffectResourceStickerView.setContainerHeight(iLIZ);
                createNewEffectResourceStickerView.setCircle(c1827240xXb.LIZ);
                createNewEffectResourceStickerView.setEnableBorder(true);
                createNewEffectResourceStickerView.setEnableText(c1827240xXb.LJIIZILJ);
                createNewEffectResourceStickerView.setTextMarquee(c1827240xXb.LJIJ);
                createNewEffectResourceStickerView.setMarginTop(c1827240xXb.LJIJJ);
                createNewEffectResourceStickerView.setMarginLeft(c1827240xXb.LJIJJLI);
                createNewEffectResourceStickerView.setTextMarginTop(c1827240xXb.LJIL);
                createNewEffectResourceStickerView.setTextMarginBottom(c1827240xXb.LJJ);
                createNewEffectResourceStickerView.setBorderColorRes(c1827240xXb.LIZIZ);
                createNewEffectResourceStickerView.setDownloadIconRes(c1827240xXb.LJIIL);
                createNewEffectResourceStickerView.setLoadingIconRes(c1827240xXb.LJIILIIL);
                createNewEffectResourceStickerView.setRoundRadius((int) C1827260xXd.LIZ(c1827240xXb.LIZLLL, context));
                createNewEffectResourceStickerView.setRoundRadiusForIcon((int) C1827260xXd.LIZ(c1827240xXb.LIZJ, context));
                createNewEffectResourceStickerView.setBorderWidth(c1827240xXb.LJ);
                createNewEffectResourceStickerView.setEnableDotView(c1827240xXb.LJJIIJ);
                createNewEffectResourceStickerView.setShouldShowDownloadImg(c1827240xXb.LJJIJ);
                createNewEffectResourceStickerView.setUseCenterLoadingImg(c1827240xXb.LJJIJIIJI);
                createNewEffectResourceStickerView.setUseNewTextEllipse(c1827240xXb.LJJIJL);
                createNewEffectResourceStickerView.setSimpleLayoutMode(true);
                createNewEffectResourceStickerView.setEnableNewStickerPanel(c1827240xXb.LJJIL);
                createNewEffectResourceStickerView.setEnableExpandBorder(c1827240xXb.LJJJ);
                createNewEffectResourceStickerView.setEnableCellStyle(c1827240xXb.LJJJI);
                createNewEffectResourceStickerView.setMultiStickerItem(z);
                Function1<? super C1827270xXe, Unit> function12 = c1827240xXb.LJIILLIIL;
                if (function12 != null) {
                    function12.invoke(createNewEffectResourceStickerView);
                }
                configureImageView.invoke(createNewEffectResourceStickerView);
                return Unit.INSTANCE;
            }
        };
        NewEffectResourceStickerView.Builder builder = new NewEffectResourceStickerView.Builder(context);
        function1.invoke(builder);
        NewEffectResourceStickerView newEffectResourceStickerViewBuild = builder.build();
        if (AVViewConfig.LJII.LIZ().LIZIZ) {
            TextView textView = newEffectResourceStickerViewBuild.getTextView();
            if (textView != null) {
                textView.setTextSize(12.0f);
            }
            TextView textView2 = newEffectResourceStickerViewBuild.getTextView();
            if (textView2 != null) {
                C0X0R.LIZJ(textView2);
            }
        } else {
            TextView textView3 = newEffectResourceStickerViewBuild.getTextView();
            if (textView3 != null) {
                textView3.setTextSize(11.0f);
            }
            TextView textView4 = newEffectResourceStickerViewBuild.getTextView();
            if (textView4 != null) {
                textView4.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        configLayout.invoke(layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(newEffectResourceStickerViewBuild, layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        if (!c1827240xXb.LJJJ || c1827240xXb.LJJJI) {
            iLIZ = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, iLIZ));
        frameLayout.addView(newEffectResourceStickerViewBuild);
        return TuplesKt.to(frameLayout, newEffectResourceStickerViewBuild);
    }
}

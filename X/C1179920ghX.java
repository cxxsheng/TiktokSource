package X;

import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.GradientStruct;
import com.ss.android.ugc.aweme.discover.model.GsIconStruct;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GuideSearchDataBindConfig;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.helper.imagex.CommoditySearchImageExperiments;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179920ghX extends GuideSearchHeadView.GuideSearchViewHolder {
    public final GuideSearchDataBindConfig k;
    public final DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f2994m;
    public final DmtTextView n;
    public final SmartImageView o;
    public final View p;

    @Override // com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView.GuideSearchViewHolder
    public final void h2(final GuideSearchWord word) {
        String str;
        List<String> urlList;
        UrlModel iconImg;
        String text;
        String text2;
        String textColor;
        String backgroundColor;
        int i;
        UrlModel iconImg2;
        GsIconStruct icon;
        UrlModel iconImg3;
        float fIntValue;
        UrlModel iconImg4;
        Integer height;
        UrlModel iconImg5;
        Integer width;
        Intrinsics.checkNotNullParameter(word, "word");
        this.d = word;
        GuideSearchDataBindConfig guideSearchDataBindConfig = this.k;
        if (guideSearchDataBindConfig != null && guideSearchDataBindConfig.getHideShadow() == 1) {
            this.itemView.setBackgroundResource(R.drawable.__res_0x7f085495);
        } else {
            this.itemView.setBackgroundResource(R.drawable.__res_0x7f085492);
        }
        Object tag = this.o.getTag();
        if (tag == null || !Intrinsics.areEqual(tag, word.getWordImage())) {
            if (CommoditySearchImageExperiments.LIZ()) {
                C1212410hXw c1212410hXw = new C1212410hXw("commodity_search", "guide_word_view");
                SmartImageView wordCoverView = this.o;
                Intrinsics.checkNotNullExpressionValue(wordCoverView, "wordCoverView");
                UrlModel wordImage = word.getWordImage();
                if (wordImage == null || (urlList = wordImage.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
                    str = "";
                }
                C1886730z5Y.LIZ(wordCoverView, str, c1212410hXw, Integer.valueOf(this.o.getWidth()), Integer.valueOf(this.o.getHeight()), ReportExperiment.MASK_REPORT);
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(word.getWordImage()));
                lightenImageRequestBuilderLoad.callerId("guide_word_view");
                lightenImageRequestBuilderLoad.into(this.o);
                lightenImageRequestBuilderLoad.display();
            }
            this.o.setTag(word.getWordImage());
        }
        this.n.setText(word.getViewWord());
        UrlModel iconImg6 = null;
        if (word.getSelected()) {
            ViewExtensionFunctionsKt.setBold(this.n, true, false);
            this.n.setEnabled(false);
        } else {
            ViewExtensionFunctionsKt.setBold(this.n, false, false);
            this.n.setEnabled(true);
        }
        if (word.getSelected()) {
            DmtTextView dmtTextView = this.n;
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060156));
        } else {
            DmtTextView dmtTextView2 = this.n;
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.TextPrimary));
        }
        GsIconStruct icon2 = word.getIcon();
        if (icon2 != null) {
            iconImg = icon2.getIconImg();
        } else {
            iconImg = null;
        }
        float fIntValue2 = 0.0f;
        if (iconImg != null) {
            SmartImageView smartImageView = this.f2994m;
            GsIconStruct icon3 = word.getIcon();
            if (icon3 != null) {
                iconImg6 = icon3.getIconImg();
            }
            FrescoHelper.LIZJ(smartImageView, iconImg6);
            SmartImageView smartImageView2 = this.f2994m;
            ViewGroup.LayoutParams layoutParams = smartImageView2.getLayoutParams();
            layoutParams.height = (int) C938603ev.LIZ(16);
            GsIconStruct icon4 = word.getIcon();
            if (icon4 != null && (iconImg2 = icon4.getIconImg()) != null && iconImg2.getWidth() != null && (icon = word.getIcon()) != null && (iconImg3 = icon.getIconImg()) != null && iconImg3.getHeight() != null) {
                GsIconStruct icon5 = word.getIcon();
                if (icon5 != null && (iconImg5 = icon5.getIconImg()) != null && (width = iconImg5.getWidth()) != null) {
                    fIntValue2 = width.intValue();
                }
                GsIconStruct icon6 = word.getIcon();
                if (icon6 != null && (iconImg4 = icon6.getIconImg()) != null && (height = iconImg4.getHeight()) != null) {
                    fIntValue = height.intValue();
                } else {
                    fIntValue = 1.0f;
                }
                i = (int) (layoutParams.height * (fIntValue2 / fIntValue));
            } else {
                i = -2;
            }
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams);
            DmtTextView tagView = this.l;
            Intrinsics.checkNotNullExpressionValue(tagView, "tagView");
            ViewExtensionsKt.makeGone(tagView);
            SmartImageView tagViewIcon = this.f2994m;
            Intrinsics.checkNotNullExpressionValue(tagViewIcon, "tagViewIcon");
            ViewExtensionsKt.LJIIIIZZ(tagViewIcon);
            return;
        }
        GsIconStruct icon7 = word.getIcon();
        if (icon7 != null) {
            text = icon7.getText();
        } else {
            text = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(text)) {
            final float fApplyDimension = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            DmtTextView dmtTextView3 = this.l;
            GsIconStruct icon8 = word.getIcon();
            if (icon8 != null) {
                text2 = icon8.getText();
            } else {
                text2 = null;
            }
            dmtTextView3.setText(text2);
            DmtTextView dmtTextView4 = this.l;
            GsIconStruct icon9 = word.getIcon();
            if (icon9 == null || (textColor = icon9.getTextColor()) == null) {
                textColor = "#FFFFFF";
            }
            dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor));
            GsIconStruct icon10 = word.getIcon();
            if (icon10 != null && icon10.getBackgroundGradientColor() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.l.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ghY
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        String startColor;
                        GradientStruct backgroundGradientColor;
                        String endColor;
                        GradientStruct backgroundGradientColor2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.l.getViewTreeObserver(), this);
                        DmtTextView dmtTextView5 = this.a.l;
                        float f = fApplyDimension;
                        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, 0.0f, 0.0f, f, f, 0.0f, 0.0f}, null, null));
                        C1179920ghX c1179920ghX = this.a;
                        GuideSearchWord guideSearchWord = word;
                        float width2 = c1179920ghX.l.getWidth();
                        float height2 = c1179920ghX.l.getHeight();
                        GsIconStruct icon11 = guideSearchWord.getIcon();
                        String str2 = "";
                        if (icon11 == null || (backgroundGradientColor2 = icon11.getBackgroundGradientColor()) == null || (startColor = backgroundGradientColor2.getStartColor()) == null) {
                            startColor = "";
                        }
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor);
                        GsIconStruct icon12 = guideSearchWord.getIcon();
                        if (icon12 != null && (backgroundGradientColor = icon12.getBackgroundGradientColor()) != null && (endColor = backgroundGradientColor.getEndColor()) != null) {
                            str2 = endColor;
                        }
                        shapeDrawable.getPaint().setShader(new LinearGradient(0.0f, 0.0f, width2, height2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2), Shader.TileMode.CLAMP));
                        dmtTextView5.setBackground(shapeDrawable);
                    }
                });
            } else {
                DmtTextView dmtTextView5 = this.l;
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{fApplyDimension, fApplyDimension, 0.0f, 0.0f, fApplyDimension, fApplyDimension, 0.0f, 0.0f}, null, null));
                Paint paint = shapeDrawable.getPaint();
                GsIconStruct icon11 = word.getIcon();
                if (icon11 == null || (backgroundColor = icon11.getBackgroundColor()) == null) {
                    backgroundColor = "#FE2C55";
                }
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor));
                dmtTextView5.setBackground(shapeDrawable);
            }
            DmtTextView tagView2 = this.l;
            Intrinsics.checkNotNullExpressionValue(tagView2, "tagView");
            ViewExtensionsKt.LJIIIIZZ(tagView2);
            SmartImageView tagViewIcon2 = this.f2994m;
            Intrinsics.checkNotNullExpressionValue(tagViewIcon2, "tagViewIcon");
            ViewExtensionsKt.makeGone(tagViewIcon2);
            return;
        }
        DmtTextView tagView3 = this.l;
        Intrinsics.checkNotNullExpressionValue(tagView3, "tagView");
        ViewExtensionsKt.makeGone(tagView3);
        SmartImageView tagViewIcon3 = this.f2994m;
        Intrinsics.checkNotNullExpressionValue(tagViewIcon3, "tagViewIcon");
        ViewExtensionsKt.makeGone(tagViewIcon3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1179920ghX(View itemView, String str, GuideSearchDataBindConfig guideSearchDataBindConfig) {
        super(itemView, str, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.k = guideSearchDataBindConfig;
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kfa);
        this.f2994m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kfb);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3lo_res_0x7f0ac033);
        this.n = dmtTextView;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_4_res_0x7f0a52a6);
        this.o = smartImageView;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root);
        dmtTextView.setTextSize(12.0f);
        itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046b
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C938603ev.LIZ(8));
            }
        });
        itemView.setClipToOutline(true);
        smartImageView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046c
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C938603ev.LIZ(6));
            }
        });
        smartImageView.setClipToOutline(true);
    }
}

package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.widget.VerticalDashLineView;
import com.bytedance.android.ec.model.ColorPattern;
import com.bytedance.android.ec.model.DivLinePattern;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.RitTagTrack;
import com.bytedance.android.ec.model.TextPattern;
import com.bytedance.android.ec.model.response.BenefitLabelElementType;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622990OOw extends LinearLayout {
    public static final /* synthetic */ int k = 0;
    public final LivePromotionCardArgsV2 a;
    public final InterfaceC622650ONo b;
    public final C0OIG c;
    public PromotionBenefitLabel d;
    public final LinearLayout e;
    public final VerticalDashLineView f;
    public final LinearLayout g;
    public final List<TickListener> h;
    public final C617640O4h i;
    public final float j;

    public final void LIZJ() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
        for (TickListener tickListener : this.h) {
            LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.a;
            if (livePromotionCardArgsV2 == null || (containerHandler = livePromotionCardArgsV2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
                iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
            }
            iPromotionCardTickManagerTickManager.unRegisterTickListener(tickListener);
            if (ECLiveABUtils.INSTANCE.getEC_LIVE_FIX_TAG_COUNTDOWN_GONE() && (tickListener instanceof C0OKA)) {
                ((C0OKA) tickListener).d = null;
            }
        }
        ((ArrayList) this.h).clear();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECBenefitLabelView", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECBenefitLabelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setDivLineStyle(PromotionBenefitLabel promotionBenefitLabel) {
        boolean z;
        float fLIZIZ;
        DivLinePattern divLinePattern = promotionBenefitLabel.getDivLinePattern();
        if (divLinePattern == null) {
            return;
        }
        int i = 0;
        if (divLinePattern.getStyle() == 1) {
            z = true;
        } else {
            z = false;
        }
        VerticalDashLineView verticalDashLineView = this.f;
        float fLIZIZ2 = 0.0f;
        if (z) {
            fLIZIZ = UtilityKotlinExtentionsKt.LIZIZ(2);
            fLIZIZ2 = UtilityKotlinExtentionsKt.LIZIZ(2);
        } else {
            fLIZIZ = 0.0f;
        }
        verticalDashLineView.LIZ(fLIZIZ, fLIZIZ2, (UtilityKotlinExtentionsKt.LIZIZ(2) / 2) + 2.0f);
        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
        String divLineColor = divLinePattern.getDivLineColor();
        eCColorUtils.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ(divLineColor);
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            this.f.setDashLineColor(iIntValue);
            if (iIntValue == 0) {
                this.f.setVisibility(8);
            }
        }
        TextPattern textPattern = promotionBenefitLabel.getTextPattern();
        if (textPattern != null && divLinePattern.getDivLineHeight() == textPattern.getHeight()) {
            i = 4;
        }
        this.f.getLayoutParams().height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(divLinePattern.getDivLineHeight())) - i;
    }

    private final void setStyle(PromotionBenefitLabel promotionBenefitLabel) {
        boolean z;
        boolean z2;
        ColorPattern colorPattern = promotionBenefitLabel.getColorPattern();
        if (colorPattern != null) {
            if (promotionBenefitLabel.getLeft() == null) {
                z = true;
            } else {
                z = false;
            }
            List<C623080OPf> right = promotionBenefitLabel.getRight();
            if (right != null && !right.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = !z2;
            ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
            String leftBgColor = colorPattern.getLeftBgColor();
            eCColorUtils.getClass();
            Integer numLIZIZ = ECColorUtils.LIZIZ(leftBgColor);
            if (numLIZIZ != null) {
                int iIntValue = numLIZIZ.intValue();
                LinearLayout linearLayout = this.e;
                float f = this.j;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iIntValue);
                if (ECLiveABUtils.INSTANCE.getEC_LIVE_FIX_PROMOTION_CARD_LABEL() && z3) {
                    gradientDrawable.setCornerRadii(new float[]{f, f, f, f, f, f, f, f});
                } else {
                    gradientDrawable.setCornerRadii(new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f});
                }
                linearLayout.setBackground(gradientDrawable);
                numLIZIZ.intValue();
            } else {
                this.e.setBackground(null);
            }
            Integer numLIZIZ2 = ECColorUtils.LIZIZ(colorPattern.getRightBgColor());
            if (numLIZIZ2 != null) {
                int iIntValue2 = numLIZIZ2.intValue();
                LinearLayout linearLayout2 = this.g;
                float f2 = this.j;
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(iIntValue2);
                if (ECLiveABUtils.INSTANCE.getEC_LIVE_FIX_PROMOTION_CARD_LABEL() && z) {
                    gradientDrawable2.setCornerRadii(new float[]{f2, f2, f2, f2, f2, f2, f2, f2});
                } else {
                    gradientDrawable2.setCornerRadii(new float[]{0.0f, 0.0f, f2, f2, f2, f2, 0.0f, 0.0f});
                }
                linearLayout2.setBackground(gradientDrawable2);
            } else {
                this.g.setBackground(null);
            }
            Integer numLIZIZ3 = ECColorUtils.LIZIZ(colorPattern.getBorderColor());
            if (numLIZIZ3 != null) {
                int iIntValue3 = numLIZIZ3.intValue();
                if (ECLiveABUtils.INSTANCE.getEC_LIVE_FIX_PROMOTION_CARD_LABEL()) {
                    float f3 = this.j;
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setStroke(2, iIntValue3);
                    gradientDrawable3.setCornerRadius(f3);
                    setForeground(gradientDrawable3);
                } else {
                    float f4 = this.j;
                    GradientDrawable gradientDrawable4 = new GradientDrawable();
                    gradientDrawable4.setStroke(2, iIntValue3);
                    gradientDrawable4.setCornerRadius(f4);
                    setBackground(gradientDrawable4);
                }
            } else if (ECLiveABUtils.INSTANCE.getEC_LIVE_FIX_PROMOTION_CARD_LABEL()) {
                setForeground(null);
            } else {
                setBackground(null);
            }
        }
        TextPattern textPattern = promotionBenefitLabel.getTextPattern();
        if (textPattern != null) {
            int iIntValue4 = Integer.valueOf(textPattern.getInnerPadding()).intValue();
            this.e.setPadding(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue4)), 0, UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue4)), 0);
            this.g.setPadding(UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue4)), 0, UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue4)), 0);
        }
    }

    public final void LIZ(PromotionBenefitLabel label, StringBuilder sb) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(label, "label");
        if (!label.isUsable() && ECLiveABUtils.INSTANCE.getEC_LIVE_FIX_TAG_COUNTDOWN_GONE()) {
            LIZJ();
            setVisibility(8);
            return;
        }
        if (Intrinsics.areEqual(this.d, label)) {
            return;
        }
        this.d = label;
        LIZJ();
        C623020OOz.LIZ(label);
        if (label.getTextPattern() != null && label.getColorPattern() != null && label.getDivLinePattern() != null) {
            setStyle(label);
            C623080OPf left = label.getLeft();
            if (left != null) {
                ExtensionsKt.visible(this.e);
                View viewLIZIZ = LIZIZ(left, label, true, sb);
                if (viewLIZIZ != null) {
                    this.e.addView(viewLIZIZ);
                    ViewGroup.LayoutParams layoutParams3 = viewLIZIZ.getLayoutParams();
                    if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                        if (ViewKt.getChildren(this.e).size() > 1) {
                            layoutParams2.leftMargin = UtilityKotlinExtentionsKt.LIZJ(2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, layoutParams2);
                        } else {
                            layoutParams2.leftMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ, layoutParams2);
                        }
                    }
                }
                ExtensionsKt.visible(this.f);
                setDivLineStyle(label);
            } else {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
            }
            List<C623080OPf> right = label.getRight();
            if (right != null) {
                ExtensionsKt.visible(this.g);
                Iterator<T> it = right.iterator();
                while (it.hasNext()) {
                    View viewLIZIZ2 = LIZIZ((C623080OPf) it.next(), label, false, sb);
                    if (viewLIZIZ2 != null) {
                        this.g.addView(viewLIZIZ2);
                        ViewGroup.LayoutParams layoutParams4 = viewLIZIZ2.getLayoutParams();
                        if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                            if (ViewKt.getChildren(this.g).size() > 1) {
                                layoutParams.leftMargin = UtilityKotlinExtentionsKt.LIZJ(1);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ2, layoutParams);
                            } else {
                                layoutParams.leftMargin = 0;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZIZ2, layoutParams);
                            }
                        }
                    }
                }
            } else {
                this.g.setVisibility(8);
            }
            RitTagTrack tagTrack = label.getTagTrack();
            if (tagTrack != null) {
                tagTrack.setVisibile(true);
                return;
            }
            return;
        }
        setVisibility(8);
    }

    public final void LIZLLL(TextView textView, PromotionBenefitLabel promotionBenefitLabel, boolean z) {
        IPromotionUIConfig.Style styleLIZ;
        IPromotionUIConfig.Design design;
        TextPattern textPattern = promotionBenefitLabel.getTextPattern();
        if (textPattern != null) {
            textView.setTextSize(0, UtilityKotlinExtentionsKt.LIZIZ(Integer.valueOf(textPattern.getTextSize())));
        }
        ColorPattern colorPattern = promotionBenefitLabel.getColorPattern();
        if (colorPattern != null) {
            if (z) {
                ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                String leftTextColor = colorPattern.getLeftTextColor();
                eCColorUtils.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(leftTextColor);
                if (numLIZIZ != null) {
                    textView.setTextColor(numLIZIZ.intValue());
                }
            } else {
                ECColorUtils eCColorUtils2 = ECColorUtils.INSTANCE;
                String rightTextColor = colorPattern.getRightTextColor();
                eCColorUtils2.getClass();
                Integer numLIZIZ2 = ECColorUtils.LIZIZ(rightTextColor);
                if (numLIZIZ2 != null) {
                    textView.setTextColor(numLIZIZ2.intValue());
                }
            }
        }
        C0OIG c0oig = this.c;
        if (c0oig != null && (styleLIZ = c0oig.LIZ(PromotionCardModuleName.InfoAreaBenefitLabelTextModule)) != null && (design = styleLIZ.getDesign()) != null) {
            UIConfigHelper.LIZJ(textView, design);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C622990OOw(Context context, LivePromotionCardArgsV2 livePromotionCardArgsV2, InterfaceC622650ONo interfaceC622650ONo, C0OIG c0oig) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = livePromotionCardArgsV2;
        this.b = interfaceC622650ONo;
        this.c = c0oig;
        this.h = new ArrayList();
        this.i = new C617640O4h();
        this.j = UtilityKotlinExtentionsKt.LIZIZ(2);
        setOrientation(0);
        setGravity(16);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -1));
        this.e = linearLayout;
        addView(linearLayout);
        linearLayout.setVisibility(8);
        VerticalDashLineView verticalDashLineView = new VerticalDashLineView(context, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(verticalDashLineView, new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(2), -1));
        this.f = verticalDashLineView;
        addView(verticalDashLineView);
        verticalDashLineView.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new LinearLayout.LayoutParams(-2, -1));
        this.g = linearLayout2;
        addView(linearLayout2);
        linearLayout2.setVisibility(8);
        AccessibilityUtil.LJ(this);
    }

    public final View LIZIZ(C623080OPf c623080OPf, PromotionBenefitLabel promotionBenefitLabel, boolean z, StringBuilder sb) {
        int i;
        C0OK8 c0ok8LIZ;
        long jLongValue;
        IPromotionCardTickManager iPromotionCardTickManagerTickManager;
        ILivePromotionCardContainerHandler containerHandler;
        Long lLJ;
        BenefitLabelElementType benefitLabelElementTypeLIZIZ = c623080OPf.LIZIZ();
        if (benefitLabelElementTypeLIZIZ == null) {
            i = -1;
        } else {
            i = C0OPZ.LIZ[benefitLabelElementTypeLIZIZ.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (c0ok8LIZ = c623080OPf.LIZ()) != null) {
                    InterfaceC622650ONo interfaceC622650ONo = this.b;
                    if (interfaceC622650ONo != null && (lLJ = interfaceC622650ONo.LJ(c0ok8LIZ.LIZJ(), c0ok8LIZ.LIZ(), false, false)) != null) {
                        jLongValue = lLJ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C0OKA c0oka = new C0OKA(context, jLongValue);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0oka, new LinearLayout.LayoutParams(-2, -2));
                    c0oka.setTextSize(0, UtilityKotlinExtentionsKt.LIZJ(10));
                    c0oka.setLineSpacing(UtilityKotlinExtentionsKt.LIZIZ(2), 1.0f);
                    c0oka.setCountDown(c0ok8LIZ);
                    c0oka.setStringBuilder(sb);
                    TransmitHandler transmitHandler = C0OP7.LIZ;
                    c0oka.onTick(SystemClock.elapsedRealtime());
                    if (ECLiveABUtils.INSTANCE.getEC_LIVE_FIX_TAG_COUNTDOWN_GONE()) {
                        c0oka.setOnCountFinishCallback(new ALambdaS845S0100000_14(this, 175));
                    }
                    LivePromotionCardArgsV2 livePromotionCardArgsV2 = this.a;
                    if (livePromotionCardArgsV2 == null || (containerHandler = livePromotionCardArgsV2.getContainerHandler()) == null || (iPromotionCardTickManagerTickManager = containerHandler.tickManager()) == null) {
                        iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
                    }
                    iPromotionCardTickManagerTickManager.registerTickListener(c0oka);
                    ((ArrayList) this.h).add(c0oka);
                    LIZLLL(c0oka, promotionBenefitLabel, z);
                    return c0oka;
                }
            } else {
                final ECUrlModel eCUrlModelLIZJ = c623080OPf.LIZJ();
                if (eCUrlModelLIZJ != null) {
                    final Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    GenericDraweeView genericDraweeView = (GenericDraweeView) this.i.LIZ(new InterfaceC617650O4i<ECDraweeView>() { // from class: X.0O4Q
                        @Override // X.InterfaceC617650O4i
                        public final String type() {
                            return "label_item_image";
                        }

                        @Override // X.InterfaceC617650O4i
                        public final ECDraweeView create() {
                            int iIntValue;
                            ECDraweeView eCDraweeView = new ECDraweeView(context2, null, 0);
                            ECUrlModel eCUrlModel = eCUrlModelLIZJ;
                            Integer numValueOf = Integer.valueOf(eCUrlModel.getWidth());
                            if (numValueOf.intValue() <= 0) {
                                numValueOf = null;
                            }
                            int iIntValue2 = 9;
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = 9;
                            }
                            int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue));
                            Integer numValueOf2 = Integer.valueOf(eCUrlModel.getHeight());
                            if (numValueOf2.intValue() > 0) {
                                iIntValue2 = numValueOf2.intValue();
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new LinearLayout.LayoutParams(iLIZJ, UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(iIntValue2))));
                            eCDraweeView.setScaleType(ImageView.ScaleType.FIT_XY);
                            return eCDraweeView;
                        }
                    });
                    ImageHelper.LIZIZ(genericDraweeView, eCUrlModelLIZJ, null, null, null, null, null);
                    return genericDraweeView;
                }
            }
        } else {
            String strLIZLLL = c623080OPf.LIZLLL();
            if (strLIZLLL != null) {
                final Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                TextView textView = (TextView) this.i.LIZ(new InterfaceC617650O4i<TextView>() { // from class: X.0O4R
                    @Override // X.InterfaceC617650O4i
                    public final String type() {
                        return "label_item_text";
                    }

                    @Override // X.InterfaceC617650O4i
                    public final TextView create() {
                        TextView textView2 = new TextView(context3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new LinearLayout.LayoutParams(-2, -1));
                        textView2.setGravity(17);
                        return textView2;
                    }
                });
                textView.setText(strLIZLLL);
                if (sb != null) {
                    sb.append(strLIZLLL);
                }
                LIZLLL(textView, promotionBenefitLabel, z);
                return textView;
            }
        }
        return null;
    }
}

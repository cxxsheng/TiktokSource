package com.bytedance.android.ec.common.impl.sku.view;

import X.C0DZ4;
import X.C0XNL;
import X.C348120De3;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.model.sku.BlankObject;
import com.bytedance.android.ec.model.sku.ContentInfo;
import com.bytedance.android.ec.model.sku.ImageObject;
import com.bytedance.android.ec.model.sku.TextObject;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuContentsLayout extends LinearLayout {
    public final List<ContentInfo> a;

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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.sku38", "com_bytedance_android_ec_common_impl_sku_view_SkuContentsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkuContentsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
    }

    public final void LIZ(List<ContentInfo> contents, int i, SkuViewModel viewModel) {
        String strLJIJI;
        String strLJIJI2;
        SimpleDraweeView simpleDraweeView;
        Typeface typeface;
        List<String> urlList;
        String str;
        int dp;
        int dp2;
        Intrinsics.checkNotNullParameter(contents, "contents");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        int measuredWidth = 0;
        for (ContentInfo contentInfo : contents) {
            ImageObject imageObject = contentInfo.getImageObject();
            if (imageObject != null && (urlList = imageObject.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                SimpleDraweeView simpleDraweeView2 = new SimpleDraweeView(getContext());
                simpleDraweeView2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                simpleDraweeView2.setImageURI(str);
                Integer width = imageObject.getWidth();
                if (width != null) {
                    dp = DimensUtilKt.getDp(width);
                } else {
                    dp = -2;
                }
                Integer height = imageObject.getHeight();
                if (height != null) {
                    dp2 = DimensUtilKt.getDp(height);
                } else {
                    dp2 = -1;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp, dp2);
                layoutParams.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, layoutParams);
                simpleDraweeView = simpleDraweeView2;
            } else {
                simpleDraweeView = null;
            }
            TextObject textObject = contentInfo.getTextObject();
            View view = simpleDraweeView;
            if (textObject != null) {
                TextView textView = new TextView(getContext());
                String text = textObject.getText();
                if (text != null) {
                    textView.setText(text);
                    String fontColor = textObject.getFontColor();
                    if (fontColor != null) {
                        try {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.sku38", "gtev", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    if (textObject.getFontSize() != null) {
                        textView.setTextSize(r0.intValue());
                    }
                    Boolean bold = textObject.getBold();
                    if (bold != null) {
                        if (bold.booleanValue()) {
                            typeface = Typeface.DEFAULT_BOLD;
                        } else {
                            typeface = Typeface.DEFAULT;
                        }
                        textView.setTypeface(typeface);
                    }
                    textView.setGravity(16);
                    textView.setSingleLine();
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
                    view = textView;
                } else {
                    view = null;
                }
            }
            BlankObject blankObject = contentInfo.getBlankObject();
            if (blankObject != null) {
                view = new View(getContext());
                DimensUtilKt.getDp(0);
                Integer width2 = blankObject.getWidth();
                if (width2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(DimensUtilKt.getDp(Integer.valueOf(width2.intValue())), DimensUtilKt.getDp(2)));
                }
            }
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                if (view.getMeasuredWidth() + measuredWidth < i) {
                    addView(view);
                    measuredWidth += view.getMeasuredWidth();
                    ((ArrayList) this.a).add(contentInfo);
                }
            }
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ContentInfo contentInfo2 = (ContentInfo) it.next();
            Map<String, String> showEventTrack = contentInfo2.getShowEventTrack();
            if (showEventTrack != null) {
                strLJIJI = C0DZ4.LJIJI(showEventTrack, "show_service_code", null);
            } else {
                strLJIJI = null;
            }
            if (C348120De3.LIZ(strLJIJI)) {
                List<String> list = viewModel.s4;
                Map<String, String> showEventTrack2 = contentInfo2.getShowEventTrack();
                if (showEventTrack2 == null || (strLJIJI2 = C0DZ4.LJIJI(showEventTrack2, "show_service_code", null)) == null) {
                    strLJIJI2 = "";
                }
                ((ArrayList) list).add(strLJIJI2);
            }
        }
        SkuViewModel.hl1(viewModel, "sku_panel_module_show", new Pair[]{TuplesKt.to("module_name", "service_info")}, null, null, null, 28);
    }
}

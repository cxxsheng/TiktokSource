package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727280uwN {
    public static final C1727280uwN LIZ = new C1727280uwN();

    public static void LIZIZ(InputPanelParams inputPanelParams, TextView textView) {
        if (C1722330uoO.LIZJ(Boolean.valueOf(inputPanelParams.LIZ.getFromHalfScreen()), Boolean.valueOf(inputPanelParams.LIZ.getChatWallpaperSet()), inputPanelParams.LIZ.getConversationId())) {
            textView.setTextColor(-1);
            textView.setShadowLayer(12.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"));
        } else if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF"));
            textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
            textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    public static void LIZLLL(View view, InputPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (view != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sip);
            if (imageView != null) {
                C1727280uwN c1727280uwN = LIZ;
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iLJI = ZoomUtils.LJI(context, 10);
                c1727280uwN.getClass();
                LIZ(params, imageView, iLJI, R.drawable.__res_0x7f082791, R.drawable.__res_0x7f082b0d, R.drawable.__res_0x7f082b0f);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnw);
            if (textView != null) {
                LIZ.getClass();
                LIZIZ(params, textView);
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lbp);
            if (imageView2 != null) {
                C1727280uwN c1727280uwN2 = LIZ;
                Context context2 = imageView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iLJ = ZoomUtils.LJ(context2, 12.5d);
                c1727280uwN2.getClass();
                LIZ(params, imageView2, iLJ, R.drawable.__res_0x7f0826c4, R.drawable.im_selector_icon_dark_2, R.drawable.im_selector_icon_light_2);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lbq);
            if (textView2 != null) {
                LIZ.getClass();
                LIZIZ(params, textView2);
            }
        }
    }

    public static void LIZ(InputPanelParams inputPanelParams, ImageView imageView, int i, int i2, int i3, int i4) {
        if (C1722330uoO.LIZJ(Boolean.valueOf(inputPanelParams.LIZ.getFromHalfScreen()), Boolean.valueOf(inputPanelParams.LIZ.getChatWallpaperSet()), inputPanelParams.LIZ.getConversationId())) {
            imageView.setPadding(0, 0, 0, 0);
            imageView.setImageResource(i2);
        } else if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            imageView.setPadding(i, i, i, i);
            imageView.setImageResource(i3);
        } else {
            imageView.setPadding(i, i, i, i);
            imageView.setImageResource(i4);
        }
    }

    public static LinearLayout LIZJ(View parentView, View view, ImImageView imImageView, DmtTextView dmtTextView, View view2, DmtTextView dmtTextView2, ImageView imageView) {
        int id;
        LinearLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        ConstraintLayout.LayoutParams layoutParams5;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJI = ZoomUtils.LJI(context, 6);
        Context context2 = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iLJI2 = ZoomUtils.LJI(context2, 44);
        if (view != null) {
            ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
            if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams6) != null) {
                layoutParams5.horizontalWeight = 0.0f;
                ((ViewGroup.MarginLayoutParams) layoutParams5).width = -2;
                ((ViewGroup.MarginLayoutParams) layoutParams5).height = -2;
                layoutParams5.rightToLeft = -1;
            } else {
                layoutParams5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams5);
        }
        if (view != null) {
            view.setPadding(0, 0, 0, 0);
        }
        if (imImageView != null) {
            ViewGroup.LayoutParams layoutParams7 = imImageView.getLayoutParams();
            if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams7) != null) {
                layoutParams4.width = iLJI2;
                layoutParams4.height = iLJI2;
            } else {
                layoutParams4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imImageView, layoutParams4);
        }
        if (dmtTextView != null) {
            ViewGroup.LayoutParams layoutParams8 = dmtTextView.getLayoutParams();
            if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams8) != null) {
                Context context3 = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                layoutParams3.leftMargin = -ZoomUtils.LJI(context3, 10);
                layoutParams3.width = -2;
                layoutParams3.height = -2;
            } else {
                layoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams3);
        }
        if (dmtTextView != null) {
            dmtTextView.setGravity(17);
            dmtTextView.setPadding(iLJI, iLJI, iLJI, iLJI);
        }
        if (dmtTextView != null) {
            Intrinsics.checkNotNullExpressionValue(parentView.getContext(), "getContext(...)");
            dmtTextView.setTextSize(0, ZoomUtils.LJI(r0, 15));
            dmtTextView.setText(parentView.getContext().getString(R.string.__res_0x7f113e8a));
        }
        LinearLayout linearLayout = new LinearLayout(parentView.getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        ViewGroup viewGroup = (ViewGroup) parentView;
        Context context4 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        ConstraintLayout.LayoutParams layoutParams9 = new ConstraintLayout.LayoutParams(-2, ZoomUtils.LJI(context4, 44));
        if (view != null) {
            id = view.getId();
        } else {
            id = -1;
        }
        layoutParams9.leftToRight = id;
        layoutParams9.topToTop = 0;
        layoutParams9.bottomToBottom = 0;
        viewGroup.addView(linearLayout, layoutParams9);
        Intrinsics.checkNotNullExpressionValue(viewGroup.getContext(), "getContext(...)");
        linearLayout.setTranslationX(-ZoomUtils.LJ(r9, 4.5d));
        Context context5 = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        ImImageView imImageView2 = new ImImageView(context5);
        imImageView2.setDuplicateParentStateEnabled(true);
        imImageView2.setId(R.id.lbp);
        SceneContextHookUtil.setViewInvokePoint(imImageView2, "com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeUtil.setSendRawPicLayout()");
        linearLayout.addView(imImageView2, new LinearLayout.LayoutParams(iLJI2, iLJI2));
        DmtTextView dmtTextView3 = new DmtTextView(parentView.getContext());
        dmtTextView3.setText(R.string.__res_0x7f114710);
        Intrinsics.checkNotNullExpressionValue(parentView.getContext(), "getContext(...)");
        dmtTextView3.setTextSize(0, ZoomUtils.LJI(r0, 15));
        dmtTextView3.setPadding(iLJI, iLJI, iLJI, iLJI);
        dmtTextView3.setGravity(17);
        dmtTextView3.setId(R.id.lbq);
        SceneContextHookUtil.setViewInvokePoint(dmtTextView3, "com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.InputExchangeUtil.setSendRawPicLayout()");
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-2, -1);
        Context context6 = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        layoutParams10.leftMargin = -ZoomUtils.LJ(context6, 12.5d);
        linearLayout.addView(dmtTextView3, layoutParams10);
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams11 = view2.getLayoutParams();
            if ((layoutParams11 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams11) != null) {
                layoutParams2.horizontalWeight = 0.0f;
                Context context7 = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = ZoomUtils.LJI(context7, 72);
                Context context8 = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = ZoomUtils.LJI(context8, 44);
                layoutParams2.leftToRight = -1;
                Context context9 = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = ZoomUtils.LJI(context9, 12);
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams12 = imageView.getLayoutParams();
            if ((layoutParams12 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams12) != null) {
                Context context10 = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                layoutParams.width = ZoomUtils.LJI(context10, 24);
                Context context11 = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                layoutParams.height = ZoomUtils.LJI(context11, 24);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
        return linearLayout;
    }
}

package X;

import Y.ACListenerS16S0200000_2;
import Y.AConsumerS92S0100000_4;
import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPopupItemKey;
import com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0haL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213900haL extends AbstractC1213790haA {
    public static final C1213900haL LJIILJJIL = new C1213900haL();

    public final View LIZ(C1213760ha7 sContext, List<ScreenshotPanelConfig.ItemConfig> items) throws Throwable {
        int i;
        String strLIZJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(items, "items");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(sContext.LIZ), R.layout.__res_0x7f0d09b4, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        float f = 8;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#82FFFFFF")), null, null, Float.valueOf(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
        FrameLayout frameLayout = new FrameLayout(sContext.LIZ);
        int i2 = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.MarginLayoutParams(-2, -2));
        DuxRadiusImageView duxRadiusImageView = new DuxRadiusImageView(sContext.LIZ, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 130, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 173, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        duxRadiusImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        float f2 = 6;
        duxRadiusImageView.LJ(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0.0f, 0.0f);
        ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(sContext.LIZ, sContext.LIZIZ, sContext.LIZJ, new AConsumerS92S0100000_4(duxRadiusImageView, 60));
        frameLayout.addView(duxRadiusImageView);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ogr);
        viewGroup.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF")), null, null, Float.valueOf(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ogs);
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = this.LIZLLL;
        }
        for (ScreenshotPanelConfig.ItemConfig itemConfig : items) {
            ScreenshotPopupItemModel screenshotPopupItemModelLIZ = C1213910haM.LIZ(itemConfig, sContext);
            if (screenshotPopupItemModelLIZ != null) {
                screenshotPopupItemModelLIZ.LIZJ = itemConfig;
                if (Intrinsics.areEqual(itemConfig.getKey(), ScreenshotPopupItemKey.SEARCH.getKey())) {
                    C1213900haL c1213900haL = LJIILJJIL;
                    c1213900haL.getClass();
                    Activity activity = screenshotPopupItemModelLIZ.LIZ.LIZ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    LinearLayout linearLayout = new LinearLayout(activity);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, i2));
                    int i3 = c1213900haL.LJFF;
                    int i4 = c1213900haL.LJII;
                    linearLayout.setPadding(i3, i4, i3, i4);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(17);
                    linearLayout.setTag("normal_item");
                    String strLIZJ2 = null;
                    DuxImageView duxImageView = new DuxImageView(activity, null, 6, 0);
                    int i5 = c1213900haL.LJIIIIZZ;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(i5, i5);
                    marginLayoutParams2.rightMargin = c1213900haL.LIZLLL;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams2);
                    duxImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    Drawable drawableLIZIZ = screenshotPopupItemModelLIZ.LIZIZ();
                    if (drawableLIZIZ != null) {
                        duxImageView.setImageDrawable(drawableLIZIZ);
                    }
                    Integer numLIZJ = screenshotPopupItemModelLIZ.LIZJ();
                    if (numLIZJ != null) {
                        duxImageView.setImageResource(numLIZJ.intValue());
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f0601ae);
                    DuxTextView duxTextView = new DuxTextView(activity, null, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-2, c1213900haL.LJIIJJI));
                    duxTextView.setTextSize(1, 15.0f);
                    duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    duxTextView.setTypeface(Typeface.defaultFromStyle(1));
                    ScreenshotPanelConfig.ItemConfig itemConfig2 = screenshotPopupItemModelLIZ.LIZJ;
                    if (itemConfig2 != null) {
                        strLIZJ2 = itemConfig2.LIZJ();
                    }
                    duxTextView.setText(strLIZJ2);
                    linearLayout.addView(duxImageView);
                    linearLayout.addView(duxTextView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, screenshotPopupItemModelLIZ, 1329));
                    viewGroup.addView(linearLayout);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS16S0200000_2(frameLayout, screenshotPopupItemModelLIZ, 1315));
                } else {
                    C1213900haL c1213900haL2 = LJIILJJIL;
                    c1213900haL2.getClass();
                    Activity activity2 = screenshotPopupItemModelLIZ.LIZ.LIZ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    LinearLayout linearLayout2 = new LinearLayout(activity2);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams2.setMargins(0, 0, 0, c1213900haL2.LIZLLL);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
                    int i6 = c1213900haL2.LJFF;
                    int i7 = c1213900haL2.LJ;
                    linearLayout2.setPadding(i6, i7, i6, i7);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setTag("normal_item");
                    DuxImageView duxImageView2 = new DuxImageView(activity2, null, 6, 0);
                    int i8 = c1213900haL2.LJIIIIZZ;
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(i8, i8);
                    marginLayoutParams3.rightMargin = c1213900haL2.LIZLLL;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, marginLayoutParams3);
                    duxImageView2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                    Drawable drawableLIZIZ2 = screenshotPopupItemModelLIZ.LIZIZ();
                    if (drawableLIZIZ2 != null) {
                        duxImageView2.setImageDrawable(drawableLIZIZ2);
                    }
                    Integer numLIZJ2 = screenshotPopupItemModelLIZ.LIZJ();
                    if (numLIZJ2 != null) {
                        duxImageView2.setImageResource(numLIZJ2.intValue());
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity2.getResources(), R.color.__res_0x7f0601ae);
                    DuxTextView duxTextView2 = new DuxTextView(activity2, null, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, new ViewGroup.LayoutParams(-2, c1213900haL2.LJIIJJI));
                    duxTextView2.setTextSize(1, 15.0f);
                    duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    duxTextView2.setTypeface(Typeface.defaultFromStyle(1));
                    ScreenshotPanelConfig.ItemConfig itemConfig3 = screenshotPopupItemModelLIZ.LIZJ;
                    if (itemConfig3 != null) {
                        strLIZJ = itemConfig3.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    duxTextView2.setText(strLIZJ);
                    linearLayout2.addView(duxImageView2);
                    linearLayout2.addView(duxTextView2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS16S0200000_2(linearLayout2, screenshotPopupItemModelLIZ, 1328));
                    viewGroup2.addView(linearLayout2);
                }
            }
            i2 = -2;
        }
        if (viewGroup2.getChildCount() > 0) {
            i = 0;
            viewGroup2.setVisibility(0);
        } else {
            i = 0;
        }
        viewGroup.addView(frameLayout, i);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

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

/* renamed from: X.0haK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213890haK extends AbstractC1213790haA {
    public static final C1213890haK LJIILJJIL = new C1213890haK();

    public final View LIZ(C1213760ha7 sContext, List<ScreenshotPanelConfig.ItemConfig> items) throws Throwable {
        int i;
        String strLIZJ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String strLIZJ2;
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(items, "items");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(sContext.LIZ), R.layout.__res_0x7f0d09b4, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        FrameLayout frameLayout = new FrameLayout(sContext.LIZ);
        int i2 = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
        C1213890haK c1213890haK = LJIILJJIL;
        marginLayoutParams2.setMargins(0, 0, 0, c1213890haK.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
        int i3 = c1213890haK.LIZLLL;
        frameLayout.setPadding(i3, i3, i3, 0);
        DuxRadiusImageView duxRadiusImageView = new DuxRadiusImageView(sContext.LIZ, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        duxRadiusImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        duxRadiusImageView.setRadius(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(sContext.LIZ, sContext.LIZIZ, sContext.LIZJ, new AConsumerS92S0100000_4(duxRadiusImageView, 57));
        frameLayout.addView(duxRadiusImageView);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ogr);
        float f = 8;
        viewGroup.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), null, null, Float.valueOf(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ogs);
        for (ScreenshotPanelConfig.ItemConfig itemConfig : items) {
            ScreenshotPopupItemModel screenshotPopupItemModelLIZ = C1213910haM.LIZ(itemConfig, sContext);
            if (screenshotPopupItemModelLIZ != null) {
                screenshotPopupItemModelLIZ.LIZJ = itemConfig;
                if (Intrinsics.areEqual(itemConfig.getKey(), ScreenshotPopupItemKey.SEARCH.getKey())) {
                    C1213890haK c1213890haK2 = LJIILJJIL;
                    c1213890haK2.getClass();
                    Activity activity = screenshotPopupItemModelLIZ.LIZ.LIZ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    LinearLayout linearLayout = new LinearLayout(activity);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i2);
                    layoutParams.setMargins(0, 0, 0, c1213890haK2.LIZLLL);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                    int i4 = c1213890haK2.LJI;
                    int i5 = c1213890haK2.LJ;
                    linearLayout.setPadding(i4, i5, i4, i5);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(17);
                    linearLayout.setTag("normal_item");
                    DuxImageView duxImageView = new DuxImageView(activity, null, 6, 0);
                    int i6 = c1213890haK2.LJIIIIZZ;
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(i6, i6);
                    marginLayoutParams3.rightMargin = c1213890haK2.LIZJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams3);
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-2, c1213890haK2.LJIIJJI));
                    duxTextView.setTextSize(1, 14.0f);
                    duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    duxTextView.setTypeface(Typeface.defaultFromStyle(1));
                    ScreenshotPanelConfig.ItemConfig itemConfig2 = screenshotPopupItemModelLIZ.LIZJ;
                    if (itemConfig2 != null) {
                        strLIZJ2 = itemConfig2.LIZJ();
                    } else {
                        strLIZJ2 = null;
                    }
                    duxTextView.setText(strLIZJ2);
                    linearLayout.addView(duxImageView);
                    linearLayout.addView(duxTextView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, screenshotPopupItemModelLIZ, 1319));
                    viewGroup.addView(linearLayout);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS16S0200000_2(frameLayout, screenshotPopupItemModelLIZ, 1320));
                } else {
                    ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                        marginLayoutParams.topMargin = LJIILJJIL.LIZLLL;
                    }
                    C1213890haK c1213890haK3 = LJIILJJIL;
                    c1213890haK3.getClass();
                    Activity activity2 = screenshotPopupItemModelLIZ.LIZ.LIZ;
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF");
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                    LinearLayout linearLayout2 = new LinearLayout(activity2);
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams3.setMargins(0, 0, 0, c1213890haK3.LIZLLL);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams3);
                    int i7 = c1213890haK3.LJI;
                    int i8 = c1213890haK3.LJ;
                    linearLayout2.setPadding(i7, i8, i7, i8);
                    linearLayout2.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2), null, null, Float.valueOf(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setTag("normal_item");
                    DuxImageView duxImageView2 = new DuxImageView(activity2, null, 6, 0);
                    int i9 = c1213890haK3.LJIIIIZZ;
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = new ViewGroup.MarginLayoutParams(i9, i9);
                    marginLayoutParams4.rightMargin = c1213890haK3.LIZJ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, marginLayoutParams4);
                    duxImageView2.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3);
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, new ViewGroup.LayoutParams(-2, c1213890haK3.LJIIJJI));
                    duxTextView2.setTextSize(1, 14.0f);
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
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS16S0200000_2(linearLayout2, screenshotPopupItemModelLIZ, 1317));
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

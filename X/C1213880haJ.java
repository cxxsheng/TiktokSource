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
import com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0haJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213880haJ extends AbstractC1213790haA {
    public static final C1213880haJ LJIILJJIL = new C1213880haJ();
    public static boolean LJIILL;

    public final View LIZ(C1213760ha7 sContext, List<ScreenshotPanelConfig.ItemConfig> items) throws Throwable {
        Pair pair;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(items, "items");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(sContext.LIZ), R.layout.__res_0x7f0d09b4, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        FrameLayout frameLayout = new FrameLayout(sContext.LIZ);
        int i = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        C1213880haJ c1213880haJ = LJIILJJIL;
        marginLayoutParams.setMargins(0, 0, 0, c1213880haJ.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
        int i2 = c1213880haJ.LIZLLL;
        frameLayout.setPadding(i2, i2, i2, 0);
        DuxRadiusImageView duxRadiusImageView = new DuxRadiusImageView(sContext.LIZ, null, 6, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadiusImageView, new ViewGroup.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        duxRadiusImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        float f = 8;
        duxRadiusImageView.setRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(sContext.LIZ, sContext.LIZIZ, sContext.LIZJ, new AConsumerS92S0100000_4(duxRadiusImageView, 56));
        frameLayout.addView(duxRadiusImageView);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ogr);
        float fApplyDimension = TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        viewGroup.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#82FFFFFF")), null, TuplesKt.to(1, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"))), Float.valueOf(fApplyDimension), null, null));
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ogs);
        for (ScreenshotPanelConfig.ItemConfig itemConfig : items) {
            ScreenshotPopupItemModel screenshotPopupItemModelLIZ = C1213910haM.LIZ(itemConfig, sContext);
            if (screenshotPopupItemModelLIZ != null) {
                screenshotPopupItemModelLIZ.LIZJ = itemConfig;
                C1213880haJ c1213880haJ2 = LJIILJJIL;
                int iLIZ = itemConfig.LIZ();
                c1213880haJ2.getClass();
                Activity activity = screenshotPopupItemModelLIZ.LIZ.LIZ;
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
                if (iLIZ == 0) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C9FFFFFF");
                    pair = null;
                } else {
                    pair = TuplesKt.to(1, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1AFFFFFF")));
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF");
                }
                LinearLayout linearLayout = new LinearLayout(activity);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, i);
                if (iLIZ == 0) {
                    int i3 = c1213880haJ2.LIZLLL;
                    layoutParams.setMargins(i3, 0, i3, i3);
                } else {
                    layoutParams.setMargins(0, 0, 0, 0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                int i4 = c1213880haJ2.LJI;
                int i5 = c1213880haJ2.LJ;
                linearLayout.setPadding(i4, i5, i4, i5);
                linearLayout.setBackground(C299240BhP.LIZLLL(0, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), null, pair, Float.valueOf(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
                linearLayout.setOrientation(0);
                linearLayout.setGravity(17);
                linearLayout.setTag("normal_item");
                DuxImageView duxImageView = new DuxImageView(activity, null, 6, 0);
                int i6 = c1213880haJ2.LJIIIIZZ;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(i6, i6);
                marginLayoutParams2.rightMargin = c1213880haJ2.LIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, marginLayoutParams2);
                duxImageView.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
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
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, new ViewGroup.LayoutParams(-2, c1213880haJ2.LJIIJJI));
                duxTextView.setTextSize(1, 14.0f);
                duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                duxTextView.setTypeface(Typeface.defaultFromStyle(1));
                ScreenshotPanelConfig.ItemConfig itemConfig2 = screenshotPopupItemModelLIZ.LIZJ;
                if (itemConfig2 != null) {
                    strLIZJ = itemConfig2.LIZJ();
                } else {
                    strLIZJ = null;
                }
                duxTextView.setText(strLIZJ);
                linearLayout.addView(duxImageView);
                linearLayout.addView(duxTextView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(linearLayout, screenshotPopupItemModelLIZ, 1316));
                if (itemConfig.LIZ() == 0) {
                    viewGroup.addView(linearLayout);
                } else {
                    viewGroup2.addView(linearLayout);
                }
            }
            i = -2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS16S0200000_2(frameLayout, viewGroup, 1318));
        if (viewGroup2.getChildCount() > 0) {
            viewGroup2.setVisibility(0);
        }
        viewGroup.addView(frameLayout, 0);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

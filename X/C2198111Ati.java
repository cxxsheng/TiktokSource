package X;

import android.animation.ArgbEvaluator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.util.ColorUtil;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ati, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198111Ati {
    public static final String LIZ(int i) {
        if (i >= 0) {
            if (i < 10001) {
                return String.valueOf(i);
            }
            if (i > 10000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i / 10000);
                sb.append('.');
                sb.append((i % 10000) / 1000);
                sb.append((char) 19975);
                return StringBuilderCache.release(sb);
            }
        }
        return String.valueOf(i);
    }

    public static final void LIZIZ(C2197541Asn config, View view, View view2, SmartImageView smartImageView, SmartImageView smartImageView2) {
        String str;
        C1348590l5a c1348590l5a;
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            C2196351Aqs c2196351Aqs = config.LIZ;
            if (c2196351Aqs != null && (c1348590l5a = c2196351Aqs.LIZIZ) != null) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1348590l5a.LIZ);
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1348590l5a.LIZIZ);
                Object objEvaluate = new ArgbEvaluator().evaluate(0.6f, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2), Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor));
                if ((objEvaluate instanceof Integer) && (num = (Integer) objEvaluate) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                }
                int colorWithAlpha = ColorUtil.getColorWithAlpha(0.88f, iIntValue);
                int colorWithAlpha2 = ColorUtil.getColorWithAlpha(0.4f, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                if (view != null) {
                    Drawable background = view.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    GradientDrawable gradientDrawable = (GradientDrawable) background;
                    gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                    gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor});
                    view.setBackground(gradientDrawable);
                }
                if (view2 != null) {
                    Drawable background2 = view2.getBackground();
                    Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                    GradientDrawable gradientDrawable2 = (GradientDrawable) background2;
                    gradientDrawable2.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                    if (Build.VERSION.SDK_INT >= 29) {
                        gradientDrawable2.setColors(new int[]{colorWithAlpha2, colorWithAlpha, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor}, new float[]{0.0f, 0.6f, 1.0f});
                    } else {
                        gradientDrawable2.setColors(new int[]{colorWithAlpha2, colorWithAlpha, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor});
                        gradientDrawable2.setGradientCenter(0.0f, 0.6f);
                    }
                    view2.setBackground(gradientDrawable2);
                }
                if (smartImageView != null && Build.VERSION.SDK_INT >= 28) {
                    smartImageView.setOutlineSpotShadowColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            }
            C2196351Aqs c2196351Aqs2 = config.LIZ;
            if (c2196351Aqs2 != null && (str = c2196351Aqs2.LIZ) != null && smartImageView2 != null) {
                C2293851Ejk c2293851Ejk = new C2293851Ejk();
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
                FrescoHelper.LIZLLL(smartImageView2, urlModel, -1, -1, c2293851Ejk);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.gui16", "inbacgro", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("background init error");
        }
    }
}

package X;

import O.O;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantExtendRemindIcon;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1040503vM {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final float LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(android.view.View r3, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4) {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            r1 = 0
            if (r4 == 0) goto L33
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble r0 = r4.getBubble()
            if (r0 == 0) goto L33
            java.lang.Integer r0 = r0.getTitleSubSpace()
            if (r0 == 0) goto L33
            int r2 = r0.intValue()
            if (r2 <= 0) goto L34
            com.bytedance.common.utility.UIUtils.setViewVisibility(r3, r1)
        L1b:
            android.content.Context r1 = r3.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            float r0 = (float) r2
            float r0 = LIZ(r1, r0)
            int r1 = (int) r0
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            if (r0 == 0) goto L32
            r0.height = r1
        L32:
            return
        L33:
            r2 = 0
        L34:
            r0 = 8
            com.bytedance.common.utility.UIUtils.setViewVisibility(r3, r0)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1040503vM.LJI(android.view.View, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):void");
    }

    public static void LIZJ(CoinPendantConfCenterText coinPendantConfCenterText, DuxTextView duxTextView) {
        float fIntValue;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String text = coinPendantConfCenterText.getText();
        String str = "";
        if (text == null) {
            text = "";
        }
        duxTextView.setText(text);
        String text2 = coinPendantConfCenterText.getText();
        if (text2 == null) {
            text2 = "";
        }
        duxTextView.setContentDescription(text2);
        Integer textSize = coinPendantConfCenterText.getTextSize();
        if (textSize != null) {
            fIntValue = textSize.intValue();
        } else {
            fIntValue = 0.0f;
        }
        duxTextView.setTextSize(fIntValue);
        String textColor = coinPendantConfCenterText.getTextColor();
        if (textColor != null) {
            str = textColor;
        }
        if (TextUtils.isEmpty(str)) {
            str = "#FFFFFF";
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.api.coi.h.con39", "suitCenterText", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("ConfTextUtils", O.C("suitText textColorStr:", str, " stack:", Log.getStackTraceString(e), '}'));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0027 A[Catch: IllegalArgumentException -> 0x0046, TryCatch #0 {IllegalArgumentException -> 0x0046, blocks: (B:15:0x0021, B:17:0x0027), top: B:22:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012 A[PHI: r1
      0x0012: PHI (r1v6 int) = (r1v0 int), (r1v7 int) binds: [B:13:0x001e, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText r5, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView r6) {
        /*
            if (r5 == 0) goto L1d
            java.lang.Integer r0 = r5.getTextSize()
            if (r0 == 0) goto L1d
            int r1 = r0.intValue()
        Lc:
            java.lang.String r5 = r5.getTextColor()
            if (r5 != 0) goto L14
        L12:
            java.lang.String r5 = ""
        L14:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L21
            java.lang.String r5 = "#FFFFFF"
            goto L21
        L1d:
            r1 = 0
            if (r5 == 0) goto L12
            goto Lc
        L21:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r5)     // Catch: java.lang.IllegalArgumentException -> L46
            if (r6 == 0) goto L7a
            X.047h r3 = new X.047h     // Catch: java.lang.IllegalArgumentException -> L46
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.IllegalArgumentException -> L46
            float r0 = X.C085A.LIZIZ(r1)     // Catch: java.lang.IllegalArgumentException -> L46
            java.lang.Float r1 = java.lang.Float.valueOf(r0)     // Catch: java.lang.IllegalArgumentException -> L46
            com.ss.android.ugc.aweme.ui.FontType r0 = com.ss.android.ugc.aweme.ui.FontType.DOUYIN_NUMBER_EXTRA_BOLD     // Catch: java.lang.IllegalArgumentException -> L46
            java.lang.String r0 = r0.getFontName()     // Catch: java.lang.IllegalArgumentException -> L46
            android.graphics.Typeface r0 = com.ss.android.ugc.aweme.ui.UIExtKt.LIZLLL(r0)     // Catch: java.lang.IllegalArgumentException -> L46
            r3.<init>(r2, r1, r0)     // Catch: java.lang.IllegalArgumentException -> L46
            r6.setTextAttr(r3)     // Catch: java.lang.IllegalArgumentException -> L46
            return
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.cam.api.coi.h.con39"
            java.lang.String r2 = "suitFlipViewText"
            java.lang.String r1 = "java/lang/IllegalArgumentException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "suitText textColorStr:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " stack:"
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r4)
            r1.append(r0)
            r0 = 125(0x7d, float:1.75E-43)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ConfTextUtils"
            r2.i(r0, r1)
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1040503vM.LIZLLL(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText, com.ss.android.ugc.aweme.ug_common.flip.FlipNumberNormalView):void");
    }

    public static void LJ(CoinPendantConfText coinPendantConfText, ImageView view) {
        String textColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(view, "view");
        if (coinPendantConfText == null || (textColor = coinPendantConfText.getTextColor()) == null) {
            textColor = "";
        }
        if (TextUtils.isEmpty(textColor)) {
            textColor = "#FFFFFF";
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.api.coi.h.con39", "suiimvcol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("ConfTextUtils", O.C("suitImageViewColor textColorStr:", textColor, " stack:", Log.getStackTraceString(e), '}'));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f082aec);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            view.setImageDrawable(drawableMutate);
        }
    }

    public static void LJFF(CoinPendantExtendRemindIcon coinPendantExtendRemindIcon, TextView textView) {
        float fIntValue;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        CharSequence content = coinPendantExtendRemindIcon.getContent();
        String str = "";
        if (content == null) {
            content = "";
        }
        textView.setText(content);
        CharSequence content2 = coinPendantExtendRemindIcon.getContent();
        if (content2 == null) {
            content2 = "";
        }
        textView.setContentDescription(content2);
        Integer textSize = coinPendantExtendRemindIcon.getTextSize();
        if (textSize != null) {
            fIntValue = textSize.intValue();
        } else {
            fIntValue = 0.0f;
        }
        textView.setTextSize(fIntValue);
        String textColor = coinPendantExtendRemindIcon.getTextColor();
        if (textColor == null) {
            textColor = "";
        }
        String str2 = "#FFFFFF";
        if (TextUtils.isEmpty(textColor)) {
            textColor = "#FFFFFF";
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.api.coi.h.con39", "suitRemindIcon", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("ConfTextUtils", O.C("suitText textColorStr:", textColor, " stack:", Log.getStackTraceString(e), '}'));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        String bgColor = coinPendantExtendRemindIcon.getBgColor();
        if (bgColor != null) {
            str = bgColor;
        }
        if (!TextUtils.isEmpty(str)) {
            str2 = str;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.api.coi.h.con39", "suitRemindIcon", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("ConfTextUtils", O.C("suitText bgColorStr:", str2, " stack:", Log.getStackTraceString(e2), '}'));
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C085A.LIZIZ(14));
        textView.setBackground(gradientDrawable);
    }

    public static void LJII(CoinPendantConfText coinPendantConfText, TextView textView) {
        JsonElement contentTpl;
        Typeface typeface;
        String content;
        String content2;
        Typeface typeface2;
        String textColor;
        Integer textSize;
        if (coinPendantConfText != null) {
            contentTpl = coinPendantConfText.getContentTpl();
        } else {
            contentTpl = null;
        }
        String str = "#FFFFFF";
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        float fIntValue = 0.0f;
        String str2 = "";
        if (contentTpl == null) {
            if (coinPendantConfText == null || (content = coinPendantConfText.getContent()) == null) {
                content = "";
            }
            textView.setText(content);
            if (coinPendantConfText == null || (content2 = coinPendantConfText.getContent()) == null) {
                content2 = "";
            }
            textView.setContentDescription(content2);
            if (coinPendantConfText != null && (textSize = coinPendantConfText.getTextSize()) != null) {
                fIntValue = textSize.intValue();
            }
            textView.setTextSize(fIntValue);
            if (coinPendantConfText != null && (textColor = coinPendantConfText.getTextColor()) != null) {
                str2 = textColor;
            }
            if (!TextUtils.isEmpty(str2)) {
                str = str2;
            }
            try {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.api.coi.h.con39", "suite", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("suitText textColorStr:");
                sb.append(str);
                sb.append(" stack:");
                sb.append(Log.getStackTraceString(e));
                sb.append('}');
                campaignLogger.i("ConfTextUtils", StringBuilderCache.release(sb));
            }
            if (coinPendantConfText != null && Intrinsics.areEqual(coinPendantConfText.getNeedBold(), Boolean.TRUE)) {
                typeface2 = Typeface.DEFAULT_BOLD;
            } else {
                typeface2 = Typeface.DEFAULT;
            }
            textView.setTypeface(typeface2);
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            return;
        }
        if (coinPendantConfText != null) {
            Integer textSize2 = coinPendantConfText.getTextSize();
            if (textSize2 != null) {
                fIntValue = textSize2.intValue();
            }
            String textColor2 = coinPendantConfText.getTextColor();
            if (textColor2 != null) {
                str2 = textColor2;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.api.coi.h.con39", "suite", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("suitText textColorStr:");
            sb2.append(str);
            sb2.append(" stack:");
            sb2.append(Log.getStackTraceString(e2));
            sb2.append('}');
            campaignLogger2.i("ConfTextUtils", StringBuilderCache.release(sb2));
        }
        if (coinPendantConfText != null && Intrinsics.areEqual(coinPendantConfText.getNeedBold(), Boolean.TRUE)) {
            typeface = Typeface.DEFAULT_BOLD;
        } else {
            typeface = Typeface.DEFAULT;
        }
        Intrinsics.checkNotNull(typeface);
        textView.setText(LIZIZ(coinPendantConfText, fIntValue, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, typeface));
        textView.setContentDescription(textView.getText());
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.CharSequence LIZIZ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText r18, float r19, int r20, android.graphics.Typeface r21) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1040503vM.LIZIZ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText, float, int, android.graphics.Typeface):java.lang.CharSequence");
    }
}

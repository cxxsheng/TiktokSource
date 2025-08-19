package X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment;
import com.ss.android.ugc.aweme.exp.RevenueVipVideoWeakenTagExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.util.TagType;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0u2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692740u2f {
    public static final /* synthetic */ int LIZ = 0;

    public static TextView LIZIZ(TextView textView) {
        if (textView == null) {
            return null;
        }
        textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f08153a));
        textView.setText(textView.getContext().getString(R.string.__res_0x7f111b8b));
        synchronized (C1692760u2h.LIZ()) {
        }
        textView.setTypeface(null);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0608e7));
        ViewExtensionsKt.LJIIIIZZ(textView);
        return textView;
    }

    public static void LIZJ(TextView textView) {
        if (textView != null) {
            textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f08153d));
            textView.setText(textView.getContext().getString(R.string.__res_0x7f111b8d));
            synchronized (C1692760u2h.LIZ()) {
            }
            textView.setTypeface(null);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0608e7));
            ViewExtensionsKt.LJIIIIZZ(textView);
        }
    }

    public static TextView LJFF(TextView textView) {
        if (textView == null) {
            return null;
        }
        textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f081540));
        textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f111b95));
        synchronized (C1692760u2h.LIZ()) {
        }
        textView.setTypeface(null);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0608e6));
        ViewExtensionsKt.LJIIIIZZ(textView);
        return textView;
    }

    public static TextView LJI(TextView textView) {
        if (textView == null) {
            return null;
        }
        textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f08153d));
        textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f111b96));
        synchronized (C1692760u2h.LIZ()) {
        }
        textView.setTypeface(null);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0608e7));
        ViewExtensionsKt.LJIIIIZZ(textView);
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJII(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils r3 = com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils.INSTANCE
            r3.getClass()
            boolean r0 = X.C1693080u3D.LIZLLL(r4)
            r2 = 0
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = r0.userService()
            if (r4 == 0) goto L40
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getUid()
        L20:
            boolean r0 = r1.isMe(r0)
            if (r0 == 0) goto L42
        L26:
            if (r4 == 0) goto L30
            boolean r0 = X.C1693080u3D.LJIJ(r4)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L30:
            boolean r0 = X.C0G0D.LIZLLL(r2)
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.VIP
        L38:
            int r0 = r0.getValue()
            return r0
        L3d:
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.UNPAID
            goto L38
        L40:
            r0 = r2
            goto L20
        L42:
            boolean r0 = r3.isChargeAwemeAndNotLimitedFree(r4)
            if (r0 == 0) goto L4f
            boolean r0 = r3.hasAwemePaid(r4)
            if (r0 != 0) goto L4f
            goto L26
        L4f:
            boolean r0 = r3.isChargeAwemeAndNotLimitedFree(r4)
            if (r0 == 0) goto L62
            boolean r0 = r3.hasAwemePaid(r4)
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.PAID
            int r0 = r0.getValue()
            return r0
        L62:
            boolean r0 = X.C1693080u3D.LJIILL(r4)
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            if (r4 == 0) goto L7f
            java.lang.String r0 = r4.getAuthorUid()
        L72:
            boolean r0 = r1.isMe(r0)
            if (r0 != 0) goto L81
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.SERIES_VIP
            int r0 = r0.getValue()
            return r0
        L7f:
            r0 = r2
            goto L72
        L81:
            boolean r0 = r3.isAwemeChargeContent(r4)
            if (r0 == 0) goto L94
            boolean r0 = r3.isAwemeInLimitedFree(r4)
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.LIMITED_FREE
            int r0 = r0.getValue()
            return r0
        L94:
            boolean r0 = X.C1693090u3E.LJFF(r4)
            if (r0 != 0) goto La0
            boolean r0 = X.C1693090u3E.LIZLLL(r4)
            if (r0 == 0) goto Lb9
        La0:
            com.ss.android.ugc.aweme.account.service.IAccountUserService r1 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            if (r4 == 0) goto Lb7
            java.lang.String r0 = r4.getAuthorUid()
        Laa:
            boolean r0 = r1.isMe(r0)
            if (r0 != 0) goto Lb9
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.AD_CHARGED
            int r0 = r0.getValue()
            return r0
        Lb7:
            r0 = r2
            goto Laa
        Lb9:
            boolean r0 = X.C1693080u3D.LJIILJJIL(r4)
            if (r0 == 0) goto Le3
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            if (r4 == 0) goto Lc9
            java.lang.String r2 = r4.getAuthorUid()
        Lc9:
            boolean r0 = r0.isMe(r2)
            if (r0 != 0) goto Le3
            boolean r0 = X.C1693090u3E.LJIJJLI(r4)
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.SERIES_PLAY_AHEAD_UNLOCKED
            int r0 = r0.getValue()
            return r0
        Ldc:
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.SERIES_PLAY_AHEAD_NOT_UNLOCKED
            int r0 = r0.getValue()
            return r0
        Le3:
            boolean r0 = X.C1693080u3D.LJIILIIL(r4)
            if (r0 == 0) goto Lf0
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.LONG_VIDEO_VIP
            int r0 = r0.getValue()
            return r0
        Lf0:
            com.ss.android.ugc.aweme.payment.util.TagType r0 = com.ss.android.ugc.aweme.payment.util.TagType.NONE
            int r0 = r0.getValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692740u2f.LJII(com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }

    public static TextView LIZ(TextView textView, EntertainmentItemLabel entertainmentItemLabel) {
        if (textView == null) {
            return null;
        }
        if (entertainmentItemLabel != null) {
            if (TextUtils.isEmpty(entertainmentItemLabel.text)) {
                ViewExtensionsKt.makeGone(textView);
                return textView;
            }
            try {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(entertainmentItemLabel.backgroudColor));
                gradientDrawable.setCornerRadius(C1102804Cx.LIZIZ(textView.getContext(), 2));
                textView.setBackground(gradientDrawable);
                textView.setText(entertainmentItemLabel.text);
                synchronized (C1692760u2h.LIZ()) {
                }
                textView.setTypeface(null);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(entertainmentItemLabel.textColor));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.uti.PaymentTagUtils", "bindGenerateTag", "java/lang/Exception", ProfileManager.VERSION);
            }
            ViewExtensionsKt.LJIIIIZZ(textView);
            return textView;
        }
        ViewExtensionsKt.makeGone(textView);
        return textView;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.widget.TextView LJ(com.bytedance.dux.text.DuxTextView r6, com.ss.ugc.aweme.EntertainmentItemLabel r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692740u2f.LJ(com.bytedance.dux.text.DuxTextView, com.ss.ugc.aweme.EntertainmentItemLabel, boolean):android.widget.TextView");
    }

    public static TextView LIZLLL(TextView textView, Aweme aweme, boolean z, Function1 function1) {
        boolean z2;
        AdChargeConfig adChargeConfig;
        String str;
        ContentChargeStruct contentChargeStruct;
        String str2;
        EntertainmentUIConfig entertainmentUIConfig;
        int iLJII = LJII(aweme);
        if (aweme != null && C1693080u3D.LJFF(aweme)) {
            z2 = true;
        } else {
            z2 = false;
        }
        EntertainmentItemLabel entertainmentItemLabel = null;
        if ((z2 && iLJII != TagType.VIP.getValue()) || (C1693080u3D.LJIIJJI(aweme) && iLJII == TagType.UNPAID.getValue())) {
            if (aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null) {
                entertainmentItemLabel = entertainmentUIConfig.universalCoverLabel;
            }
            return LIZ(textView, entertainmentItemLabel);
        }
        TagType tagType = TagType.UNPAID;
        if (iLJII == tagType.getValue()) {
            if (function1 != null) {
                function1.invoke(Integer.valueOf(tagType.getValue()));
            }
            if (aweme != null && !aweme.isSeriesAweme() && PaymentUnPaid2BuyOptExperiment.LIZ()) {
                return LJI(textView);
            }
            return LJFF(textView);
        }
        TagType tagType2 = TagType.VIP;
        if (iLJII == tagType2.getValue()) {
            if (function1 != null) {
                function1.invoke(Integer.valueOf(tagType2.getValue()));
            }
            if (((Boolean) RevenueVipVideoWeakenTagExp.LIZIZ.getValue()).booleanValue()) {
                if (textView != null) {
                    ViewExtensionsKt.LJII(textView);
                    return textView;
                }
            } else if (((Boolean) RevenueVipVideoWeakenTagExp.LIZJ.getValue()).booleanValue()) {
                if (textView != null) {
                    textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f08153d));
                    textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f111b97));
                    C1692760u2h.LIZ().LIZIZ();
                    textView.setTypeface(null);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0608e7));
                    ViewExtensionsKt.LJIIIIZZ(textView);
                    return textView;
                }
            } else if (textView != null) {
                textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f081601));
                textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f111b97));
                synchronized (C1692760u2h.LIZ()) {
                }
                textView.setTypeface(null);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f0608e6));
                ViewExtensionsKt.LJIIIIZZ(textView);
                return textView;
            }
        } else {
            TagType tagType3 = TagType.PAID;
            if (iLJII == tagType3.getValue()) {
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(tagType3.getValue()));
                }
                LIZJ(textView);
                if (textView != null) {
                    if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null && (str2 = contentChargeStruct.hasRightText) != null && str2.length() != 0) {
                        textView.setText(str2);
                        return textView;
                    }
                    ViewExtensionsKt.makeGone(textView);
                    return textView;
                }
            } else {
                TagType tagType4 = TagType.LIMITED_FREE;
                if (iLJII == tagType4.getValue()) {
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(tagType4.getValue()));
                    }
                    return LIZIZ(textView);
                }
                TagType tagType5 = TagType.AD_CHARGED;
                if (iLJII == tagType5.getValue()) {
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(tagType5.getValue()));
                    }
                    LIZJ(textView);
                    if (textView != null) {
                        if (aweme != null && (adChargeConfig = aweme.adChargeConfig) != null && (str = adChargeConfig.hasRightText) != null && str.length() > 0) {
                            textView.setText(str);
                            return textView;
                        }
                        textView.setText(R.string.__res_0x7f111b7e);
                        return textView;
                    }
                } else {
                    TagType tagType6 = TagType.SERIES_PLAY_AHEAD_UNLOCKED;
                    if (iLJII == tagType6.getValue()) {
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(tagType6.getValue()));
                        }
                        LIZJ(textView);
                        if (textView != null) {
                            textView.setText(R.string.__res_0x7f111b91);
                            return textView;
                        }
                    } else {
                        TagType tagType7 = TagType.SERIES_PLAY_AHEAD_NOT_UNLOCKED;
                        if (iLJII == tagType7.getValue()) {
                            if (function1 != null) {
                                function1.invoke(Integer.valueOf(tagType7.getValue()));
                            }
                            LIZIZ(textView);
                            if (textView != null) {
                                textView.setText(R.string.__res_0x7f111b90);
                                return textView;
                            }
                        } else {
                            if (function1 != null) {
                                function1.invoke(Integer.valueOf(TagType.NONE.getValue()));
                            }
                            if (z) {
                                LIZJ(textView);
                                if (textView != null) {
                                    textView.setText(R.string.__res_0x7f111b8a);
                                    return textView;
                                }
                            } else if (textView != null) {
                                ViewExtensionsKt.makeGone(textView);
                                return textView;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}

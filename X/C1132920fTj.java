package X;

import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ui.CustomTypefaceSpan;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132920fTj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1132940fTl c1132940fTl, TextView textView) {
        String strLIZJ;
        if (textView != null) {
            if (c1132940fTl != null && (strLIZJ = c1132940fTl.LIZJ()) != null && strLIZJ.length() != 0 && c1132940fTl.LJ() != 0.0f) {
                textView.setVisibility(0);
                textView.setIncludeFontPadding(true);
                textView.setText(c1132940fTl.LIZJ());
                ViewExtensionFunctionsKt.setBold(textView, c1132940fTl.LIZIZ(), false);
                try {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1132940fTl.LIZLLL()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tex10", "utevfteatt3", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parseColor");
                    sb.append(e.getMessage());
                    ALog.i("GiftTextAttrUtils", StringBuilderCache.release(sb));
                }
                textView.setTextSize(1, c1132940fTl.LJ());
                return;
            }
            textView.setVisibility(8);
        }
    }

    public static void LIZ(TextView textView, C1132930fTk c1132930fTk) {
        String strLJII;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        int iIntValue;
        String strLIZIZ;
        int i;
        Typeface typefaceLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindTextTemplate ");
        if (c1132930fTk != null) {
            strLJII = c1132930fTk.LJII();
        } else {
            strLJII = null;
        }
        sb.append(strLJII);
        ALog.i("GiftTextAttrUtils", StringBuilderCache.release(sb));
        if (c1132930fTk != null) {
            if (textView != null) {
                String strLJII2 = c1132930fTk.LJII();
                if (strLJII2 == null) {
                    strLJII2 = "";
                }
                textView.setText(strLJII2);
                String strLIZ = c1132930fTk.LIZ();
                if (strLIZ == null) {
                    strLIZ = "#FFFFFF";
                }
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.tex10", "bitetem", "java/lang/Throwable", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
                }
                textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                textView.setVisibility(0);
                Integer numLIZLLL = c1132930fTk.LIZLLL();
                if (numLIZLLL != null) {
                    iIntValue = numLIZLLL.intValue();
                } else {
                    iIntValue = 11;
                }
                ViewExtensionFunctionsKt.setBold(textView, c1132930fTk.LJ(), false);
                float f = iIntValue;
                textView.setTextSize(1, f);
                String strLIZJ = c1132930fTk.LIZJ();
                if (StringExtKt.isNotNullOrEmpty(strLIZJ)) {
                    Intrinsics.checkNotNull(strLIZJ);
                    if (UIExtKt.LIZLLL(strLIZJ) != null) {
                        textView.setTypeface(UIExtKt.LIZLLL(strLIZJ));
                    }
                }
                if (StringsKt__StringsKt.contains$default((CharSequence) strLJII2, (CharSequence) "/", false, 2, (Object) null) && (strLIZIZ = c1132930fTk.LIZIZ()) != null && strLIZIZ.length() > 0) {
                    try {
                        C1132930fTk c1132930fTk2 = (C1132930fTk) GsonUtil.fromJson(c1132930fTk.LIZIZ(), C1132930fTk.class);
                        if (c1132930fTk2 != null) {
                            Integer numLIZLLL2 = c1132930fTk2.LIZLLL();
                            if (numLIZLLL2 != null && numLIZLLL2.intValue() == 0) {
                                return;
                            }
                            String strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJII2, "/", "", false, 4, (Object) null);
                            SpannableString spannableString = new SpannableString(strReplace$default);
                            String strLIZ2 = c1132930fTk2.LIZ();
                            if (strLIZ2 != null && strLIZ2.length() != 0) {
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1132930fTk2.LIZ());
                            }
                            RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(1.0f);
                            Integer numLIZLLL3 = c1132930fTk2.LIZLLL();
                            if (numLIZLLL3 != null) {
                                iIntValue = numLIZLLL3.intValue();
                            }
                            RelativeSizeSpan relativeSizeSpan2 = new RelativeSizeSpan(iIntValue / f);
                            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, relativeSizeSpan, 0, strReplace$default.length(), 33);
                            try {
                                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLJII2, "/", 0, false, 6, (Object) null);
                                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strLJII2, "/", iIndexOf$default + 1, false, 4, (Object) null);
                                if (iIndexOf$default != -1 && iIndexOf$default2 > 0) {
                                    int i2 = iIndexOf$default2 - 1;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, relativeSizeSpan2, iIndexOf$default, i2, 33);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIndexOf$default, i2, 33);
                                    String strLIZJ2 = c1132930fTk2.LIZJ();
                                    if (strLIZJ2 != null && strLIZJ2.length() != 0 && (typefaceLIZLLL = UIExtKt.LIZLLL(strLIZJ2)) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CustomTypefaceSpan(typefaceLIZLLL), iIndexOf$default, i2, 33);
                                    }
                                    if (c1132930fTk2.LJ()) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(i), iIndexOf$default, i2, 33);
                                }
                                textView.setText(spannableString);
                            } catch (Throwable th2) {
                                th = th2;
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.tex10", "bitetem", "java/lang/Throwable", ProfileManager.VERSION);
                                ALog.i("GiftTextAttrUtils", "bindTextTemplate error");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("bindTextTemplate finish ");
                                sb2.append((Object) textView.getText());
                                sb2.append(' ');
                                sb2.append(textView.getVisibility());
                                ALog.i("GiftTextAttrUtils", StringBuilderCache.release(sb2));
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("bindTextTemplate finish ");
                sb22.append((Object) textView.getText());
                sb22.append(' ');
                sb22.append(textView.getVisibility());
                ALog.i("GiftTextAttrUtils", StringBuilderCache.release(sb22));
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
    }
}

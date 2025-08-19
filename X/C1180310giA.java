package X;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.behavior.shadow.text.FontFamilySpan;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.GradientStruct;
import com.ss.android.ugc.aweme.discover.model.GsCountdown;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0giA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180310giA {
    public final ViewGroup LIZ;
    public GsCountdown LIZIZ;
    public final LinearLayout LIZJ;
    public final DmtTextView LIZLLL;
    public final DmtTextView LJ;
    public final DmtTextView LJFF;
    public final DmtTextView LJI;
    public final CardView LJII;
    public final CardView LJIIIIZZ;
    public final CardView LJIIIZ;
    public final DmtTextView LJIIJ;
    public final DmtTextView LJIIJJI;
    public final DmtTextView LJIIL;
    public final HandlerC1180320giB LJIILIIL;
    public final int LJIILJJIL;

    public final void LIZIZ() {
        if (this.LIZIZ == null) {
            return;
        }
        QmiHandler.removeMessages2(this.LJIILIIL, this.LJIILJJIL);
        LinearLayout linearLayout = this.LIZJ;
        if (linearLayout != null) {
            ViewExtensionsKt.LJIIJJI(linearLayout, false);
        }
        DmtTextView dmtTextView = this.LJIIL;
        if (dmtTextView != null) {
            ViewExtensionsKt.LJIIJJI(dmtTextView, true);
        }
        DmtTextView dmtTextView2 = this.LJIIL;
        if (dmtTextView2 != null) {
            dmtTextView2.setText("活动结束了");
        }
    }

    public static void LIZJ(SpannableStringBuilder spannableStringBuilder) {
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("¥[\\d.]+").matcher(string);
        if (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            if (iStart != 0) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(9, true), 0, iStart, 18);
            }
            spannableStringBuilder.setSpan(new FontFamilySpan(C1189850gxY.LIZ(UGFileUtilsKt.getContext(), 400)), iStart, iEnd, 18);
            if (iEnd != string.length()) {
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(9, true), iEnd, string.length(), 18);
            }
        }
        matcher.find();
    }

    public C1180310giA(ConstraintLayout constraintLayout) {
        LinearLayout linearLayout;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        DmtTextView dmtTextView4;
        CardView cardView;
        CardView cardView2;
        CardView cardView3;
        DmtTextView dmtTextView5;
        DmtTextView dmtTextView6;
        this.LIZ = constraintLayout;
        if (constraintLayout != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.e96);
        } else {
            linearLayout = null;
        }
        this.LIZJ = linearLayout;
        if (constraintLayout != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.e9_);
        } else {
            dmtTextView = null;
        }
        this.LIZLLL = dmtTextView;
        if (constraintLayout != null) {
            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.e_a_res_0x7f0a261f);
        } else {
            dmtTextView2 = null;
        }
        this.LJ = dmtTextView2;
        if (constraintLayout != null) {
            dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.e_e_res_0x7f0a2623);
        } else {
            dmtTextView3 = null;
        }
        this.LJFF = dmtTextView3;
        if (constraintLayout != null) {
            dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.e97);
        } else {
            dmtTextView4 = null;
        }
        this.LJI = dmtTextView4;
        if (constraintLayout != null) {
            cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.km4);
        } else {
            cardView = null;
        }
        this.LJII = cardView;
        if (constraintLayout != null) {
            cardView2 = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.rgl);
        } else {
            cardView2 = null;
        }
        this.LJIIIIZZ = cardView2;
        if (constraintLayout != null) {
            cardView3 = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.ywq);
        } else {
            cardView3 = null;
        }
        this.LJIIIZ = cardView3;
        if (constraintLayout != null) {
            dmtTextView5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.e_c_res_0x7f0a2621);
        } else {
            dmtTextView5 = null;
        }
        this.LJIIJ = dmtTextView5;
        if (constraintLayout != null) {
            dmtTextView6 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.e_d_res_0x7f0a2622);
        } else {
            dmtTextView6 = null;
        }
        this.LJIIJJI = dmtTextView6;
        this.LJIIL = constraintLayout != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.jkf) : null;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0giB
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Long endTime;
                String strValueOf;
                String strValueOf2;
                String strValueOf3;
                CharSequence text;
                CharSequence text2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                GsCountdown gsCountdown = this.r.LIZIZ;
                CharSequence text3 = null;
                if (gsCountdown != null && (endTime = gsCountdown.getEndTime()) != null) {
                    if (jCurrentTimeMillis >= endTime.longValue()) {
                        this.r.LIZIZ();
                        return;
                    }
                    long jLongValue = endTime.longValue() - jCurrentTimeMillis;
                    long j = jLongValue / 3600;
                    long j2 = 60;
                    long j3 = jLongValue - ((j * j2) * j2);
                    long j4 = j3 / j2;
                    long j5 = j3 - (j2 * j4);
                    if (String.valueOf(j).length() < 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('0');
                        sb.append(j);
                        strValueOf = StringBuilderCache.release(sb);
                    } else {
                        strValueOf = String.valueOf(j);
                    }
                    if (String.valueOf(j4).length() < 2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('0');
                        sb2.append(j4);
                        strValueOf2 = StringBuilderCache.release(sb2);
                    } else {
                        strValueOf2 = String.valueOf(j4);
                    }
                    if (String.valueOf(j5).length() < 2) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('0');
                        sb3.append(j5);
                        strValueOf3 = StringBuilderCache.release(sb3);
                    } else {
                        strValueOf3 = String.valueOf(j5);
                    }
                    DmtTextView dmtTextView7 = this.r.LIZLLL;
                    if (dmtTextView7 != null) {
                        text = dmtTextView7.getText();
                    } else {
                        text = null;
                    }
                    if (!TextUtils.equals(text, strValueOf)) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) strValueOf);
                        this.r.getClass();
                        C1180310giA.LIZJ(spannableStringBuilder);
                        DmtTextView dmtTextView8 = this.r.LIZLLL;
                        if (dmtTextView8 != null) {
                            dmtTextView8.setText(spannableStringBuilder);
                        }
                    }
                    DmtTextView dmtTextView9 = this.r.LJ;
                    if (dmtTextView9 != null) {
                        text2 = dmtTextView9.getText();
                    } else {
                        text2 = null;
                    }
                    if (!TextUtils.equals(text2, strValueOf2)) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) strValueOf2);
                        this.r.getClass();
                        C1180310giA.LIZJ(spannableStringBuilder2);
                        DmtTextView dmtTextView10 = this.r.LJ;
                        if (dmtTextView10 != null) {
                            dmtTextView10.setText(spannableStringBuilder2);
                        }
                    }
                    DmtTextView dmtTextView11 = this.r.LJFF;
                    if (dmtTextView11 != null) {
                        text3 = dmtTextView11.getText();
                    }
                    if (!TextUtils.equals(text3, strValueOf3)) {
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) strValueOf3);
                        this.r.getClass();
                        C1180310giA.LIZJ(spannableStringBuilder3);
                        DmtTextView dmtTextView12 = this.r.LJFF;
                        if (dmtTextView12 != null) {
                            dmtTextView12.setText(spannableStringBuilder3);
                        }
                    }
                    QmiHandler.removeMessages2(this, this.r.LJIILJJIL);
                    sendEmptyMessageDelayed(this.r.LJIILJJIL, 500L);
                    return;
                }
                this.r.LIZIZ();
            }
        };
        QmiHandler.setName2(transmitHandler, "SearchCommodityFreeOrder2_<init>_countdownHandler");
        this.LJIILIIL = (HandlerC1180320giB) transmitHandler;
        this.LJIILJJIL = 789;
    }

    public final void LIZ(GsCountdown gsCountdown) {
        String startColor;
        String endColor;
        Long endTime;
        Long endTime2;
        this.LIZIZ = gsCountdown;
        if (gsCountdown == null) {
            ViewGroup viewGroup = this.LIZ;
            if (viewGroup != null) {
                ViewExtensionsKt.LJIIJJI(viewGroup, false);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 != null) {
            ViewExtensionsKt.LJIIJJI(viewGroup2, true);
        }
        System.currentTimeMillis();
        long j = 1000;
        GsCountdown gsCountdown2 = this.LIZIZ;
        if (gsCountdown2 != null && (endTime2 = gsCountdown2.getEndTime()) != null) {
            endTime2.longValue();
        }
        GradientStruct backgroundGradientColor = gsCountdown.getBackgroundGradientColor();
        if (backgroundGradientColor == null || (startColor = backgroundGradientColor.getStartColor()) == null || startColor.length() == 0) {
            startColor = "#66FFFFFF";
        }
        GradientStruct backgroundGradientColor2 = gsCountdown.getBackgroundGradientColor();
        if (backgroundGradientColor2 == null || (endColor = backgroundGradientColor2.getEndColor()) == null || endColor.length() == 0) {
            endColor = "#3DFFFFFF";
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(endColor)});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(2.0f));
        CardView cardView = this.LJII;
        if (cardView != null) {
            cardView.setBackground(gradientDrawable);
        }
        CardView cardView2 = this.LJIIIIZZ;
        if (cardView2 != null) {
            cardView2.setBackground(gradientDrawable);
        }
        CardView cardView3 = this.LJIIIZ;
        if (cardView3 != null) {
            cardView3.setBackground(gradientDrawable);
        }
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, UnitUtils.dp2px(19.0d));
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.topToTop = 0;
        DmtTextView dmtTextView = this.LIZLLL;
        if (dmtTextView != null) {
            dmtTextView.setTextSize(1, 12.0f);
        }
        DmtTextView dmtTextView2 = this.LJ;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextSize(1, 12.0f);
        }
        DmtTextView dmtTextView3 = this.LJFF;
        if (dmtTextView3 != null) {
            dmtTextView3.setTextSize(1, 12.0f);
        }
        DmtTextView dmtTextView4 = this.LJI;
        if (dmtTextView4 != null) {
            dmtTextView4.setTextSize(1, 12.0f);
        }
        DmtTextView dmtTextView5 = this.LJIIJ;
        if (dmtTextView5 != null) {
            dmtTextView5.setTextSize(1, 12.0f);
        }
        DmtTextView dmtTextView6 = this.LJIIJJI;
        if (dmtTextView6 != null) {
            dmtTextView6.setTextSize(1, 12.0f);
        }
        DmtTextView dmtTextView7 = this.LJIIL;
        if (dmtTextView7 != null) {
            dmtTextView7.setTextSize(1, 12.0f);
        }
        String textColor = gsCountdown.getTextColor();
        if (textColor == null || textColor.length() == 0) {
            gsCountdown.setTextColor("#FFFFFF");
        }
        String textColor2 = gsCountdown.getTextColor();
        if (textColor2 != null) {
            DmtTextView dmtTextView8 = this.LIZLLL;
            if (dmtTextView8 != null) {
                dmtTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2));
            }
            DmtTextView dmtTextView9 = this.LJ;
            if (dmtTextView9 != null) {
                dmtTextView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2));
            }
            DmtTextView dmtTextView10 = this.LJFF;
            if (dmtTextView10 != null) {
                dmtTextView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2));
            }
            DmtTextView dmtTextView11 = this.LJI;
            if (dmtTextView11 != null) {
                dmtTextView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2));
            }
            int iArgb = Color.argb((int) (Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2)) * 0.8d), Color.red(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2)), Color.green(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2)), Color.blue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2)));
            DmtTextView dmtTextView12 = this.LJIIJ;
            if (dmtTextView12 != null) {
                dmtTextView12.setTextColor(iArgb);
            }
            DmtTextView dmtTextView13 = this.LJIIJJI;
            if (dmtTextView13 != null) {
                dmtTextView13.setTextColor(iArgb);
            }
        }
        DmtTextView dmtTextView14 = this.LJIIL;
        if (dmtTextView14 != null) {
            ViewExtensionsKt.LJIIJJI(dmtTextView14, false);
        }
        LinearLayout linearLayout = this.LIZJ;
        if (linearLayout != null) {
            ViewExtensionsKt.LJIIJJI(linearLayout, true);
        }
        DmtTextView dmtTextView15 = this.LJI;
        if (dmtTextView15 != null) {
            String prefixText = gsCountdown.getPrefixText();
            if (prefixText == null) {
                prefixText = "";
            }
            dmtTextView15.setText(prefixText);
        }
        if (this.LIZIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() / j;
            GsCountdown gsCountdown3 = this.LIZIZ;
            if (gsCountdown3 != null && (endTime = gsCountdown3.getEndTime()) != null && jCurrentTimeMillis < endTime.longValue()) {
                DmtTextView dmtTextView16 = this.LJIIL;
                if (dmtTextView16 != null) {
                    ViewExtensionsKt.LJIIJJI(dmtTextView16, false);
                }
                LinearLayout linearLayout2 = this.LIZJ;
                if (linearLayout2 != null) {
                    ViewExtensionsKt.LJIIJJI(linearLayout2, true);
                }
                QmiHandler.removeMessages2(this.LJIILIIL, this.LJIILJJIL);
                sendEmptyMessage(this.LJIILJJIL);
                return;
            }
            LIZIZ();
        }
    }
}

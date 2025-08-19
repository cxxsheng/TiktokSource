package X;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.dto.base.FontStyle;
import com.bytedance.android.shopping.anchorv4.dto.base.Highlight;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0CgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324190CgY {
    public static final SpannableString LIZ(TextElement textElement) {
        String textColor;
        int fontWeight;
        boolean z;
        Object objCreateFailure;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        String str = "";
        if (textElement == null) {
            return new SpannableString("");
        }
        String text = textElement.getText();
        if (text != null) {
            str = text;
        }
        SpannableString spannableString = new SpannableString(str);
        FontStyle fontStyle = textElement.getFontStyle();
        Integer numValueOf = null;
        if (fontStyle != null) {
            textColor = fontStyle.getTextColor();
        } else {
            textColor = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C04WG.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"), textColor)), 0, spannableString.length(), 33);
        FontStyle fontStyle2 = textElement.getFontStyle();
        if (fontStyle2 != null) {
            numValueOf = Integer.valueOf(C357840Dtj.LIZIZ(Float.valueOf(fontStyle2.getFontSize())));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(C337620D5h.LJFF(C357840Dtj.LIZIZ(13), numValueOf)), 0, spannableString.length(), 33);
        FontStyle fontStyle3 = textElement.getFontStyle();
        if (fontStyle3 != null) {
            fontWeight = fontStyle3.getFontWeight();
        } else {
            fontWeight = 0;
        }
        if (fontWeight > 500) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 33);
        }
        List<Highlight> highlights = textElement.getHighlights();
        if (highlights != null && !highlights.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                for (Highlight highlight : textElement.getHighlights()) {
                    FontStyle highlightStyle = highlight.getHighlightStyle();
                    if (highlightStyle != null) {
                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(C04WG.LIZ(0, highlightStyle.getTextColor()));
                        Integer start = highlight.getStart();
                        if (start != null) {
                            iIntValue = start.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer end = highlight.getEnd();
                        if (end != null) {
                            iIntValue2 = end.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, iIntValue, iIntValue2 + 1, 18);
                        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(C357840Dtj.LIZIZ(Float.valueOf(highlightStyle.getFontSize())));
                        Integer start2 = highlight.getStart();
                        if (start2 != null) {
                            iIntValue3 = start2.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        Integer end2 = highlight.getEnd();
                        if (end2 != null) {
                            iIntValue4 = end2.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, absoluteSizeSpan, iIntValue3, iIntValue4 + 1, 18);
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.bas45.inl3", "tspastr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
        return spannableString;
    }
}

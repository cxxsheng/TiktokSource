package X;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XWV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XWV {
    public boolean LIZ;

    public static SpannableString LIZ(SpannableString spannableString, int i, int i2) {
        int i3;
        boolean zMatches;
        String string = spannableString.subSequence(i - i2, i).toString();
        if (TextUtils.isEmpty(string)) {
            i3 = 0;
        } else {
            i3 = 0;
            for (int i4 = 0; i4 < string.length(); i4++) {
                try {
                    String strValueOf = String.valueOf(string.charAt(i4));
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[一-龥]");
                    Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                    Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(strValueOf);
                    Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                    zMatches = matcher.matches();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.dis.h.tee67", "chcha7cn", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("checkCharCN", e);
                    zMatches = false;
                }
                if (zMatches) {
                    i3++;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) spannableString.subSequence(0, i - ((i2 + i2) - i3)));
        sb.append("...");
        return new SpannableString(StringBuilderCache.release(sb));
    }

    public static int LIZIZ(int i, TextView textView, CharSequence charSequence) {
        TextView textView2 = new TextView(textView.getContext());
        textView2.setTextSize(0, textView.getTextSize());
        textView2.setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier());
        textView2.setTypeface(textView.getTypeface());
        textView2.setIncludeFontPadding(textView.getIncludeFontPadding());
        textView2.setText(charSequence);
        textView2.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), textView.getPaddingBottom());
        textView2.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView2.getMeasuredHeight();
    }
}

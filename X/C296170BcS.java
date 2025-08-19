package X;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.discover.model.Position;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0BcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296170BcS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Spannable spannable, int i, int i2) {
        int iMax = Math.max(0, i);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannable;
        if (spannableStringBuilder.length() != 0 && iMax < i2 && iMax < spannableStringBuilder.length() && i2 <= spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(new StyleSpan(1), iMax, i2, 18);
        }
    }

    public static Spannable LIZJ(int i, int i2, String str, List list) {
        try {
            return LIZIZ(i, i2, str, list);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sug1.SearchSugStringBoldUtils", "searchMatchSpanWithBold", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            if (str == null) {
                str = "";
            }
            return new SpannableStringBuilder(str);
        }
    }

    public static Spannable LIZIZ(int i, int i2, String str, List list) {
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (str.length() != 0 && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            int i3 = i;
            while (it.hasNext()) {
                Position position = (Position) it.next();
                if (position != null) {
                    int begin = position.getBegin() + i;
                    int end = position.getEnd() + 1 + i;
                    int iMax = Math.max(0, begin);
                    if (spannableStringBuilder.length() != 0 && iMax <= end && iMax < spannableStringBuilder.length() && end <= spannableStringBuilder.length()) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i2), iMax, end, 17);
                    }
                    LIZ(spannableStringBuilder, i3, begin);
                    i3 = end;
                }
            }
            LIZ(spannableStringBuilder, i3, spannableStringBuilder.length());
            return spannableStringBuilder;
        }
        LIZ(spannableStringBuilder, i, spannableStringBuilder.length());
        return spannableStringBuilder;
    }
}

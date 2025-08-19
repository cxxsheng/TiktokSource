package X;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.0JM6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JM6 {
    public static CharSequence LIZ(CharSequence charSequence, Regex regex, Object span) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(regex, "regex");
        Intrinsics.checkNotNullParameter(span, "span");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        for (MatchResult matchResult : regex.findAll(charSequence, 0)) {
            MatchGroup matchGroup = matchResult.getGroups().get(1);
            Intrinsics.checkNotNull(matchGroup);
            int first = matchGroup.getRange().getFirst();
            MatchGroup matchGroup2 = matchResult.getGroups().get(1);
            Intrinsics.checkNotNull(matchGroup2);
            spannableStringBuilder.setSpan(span, first, matchGroup2.getRange().getLast() + 1, 33);
        }
        return spannableStringBuilder;
    }
}

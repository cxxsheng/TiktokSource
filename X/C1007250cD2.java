package X;

import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.0cD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007250cD2 {
    public static int LIZ(String str, String str2) {
        if (str == null) {
            return -1;
        }
        Sequence sequenceFindAll$default = Regex.findAll$default(new Regex(str2), str, 0, 2, null);
        if (!sequenceFindAll$default.iterator().hasNext()) {
            return -1;
        }
        return ((MatchResult) SequencesKt___SequencesKt.last(sequenceFindAll$default)).getRange().getFirst();
    }
}

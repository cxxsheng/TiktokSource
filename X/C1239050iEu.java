package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239050iEu {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(String source, String regex) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(regex, "regex");
        return SequencesKt___SequencesKt.toList(StringsKt__StringsKt.splitToSequence$default((CharSequence) source, new String[]{regex}, false, 0, 6, (Object) null));
    }
}

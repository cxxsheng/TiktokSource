package X;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f81, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119460f81 {
    public static final String LIZ(Word word) {
        Intrinsics.checkNotNullParameter(word, "<this>");
        if (word.isLocalWord()) {
            return BuiltinFetcher.BUILTIN_DIR;
        }
        return "online";
    }
}

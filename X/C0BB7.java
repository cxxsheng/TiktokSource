package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BB7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BB7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String keyword, String source) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap();
        map.put("words_content", keyword);
        map.put("word_position", "0");
        map.put("search_position", "live_square");
        map.put("word_source", source);
        map.put("group_id", "");
        map.put("impr_id", "");
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("trending_words_show", false, map, new Object[0]);
    }
}

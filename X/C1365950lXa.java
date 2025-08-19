package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.experiment.ChapterListFilterExperiment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0lXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365950lXa {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("from_chat");

    public static final boolean LIZ(String str) {
        boolean z;
        if (ChapterListFilterExperiment.LIZ() && !CollectionsKt___CollectionsKt.contains(LIZ, str)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filterChapterIntroductionIfNeed >>> confirmFilter = ");
        sb.append(z);
        sb.append(", from: ");
        sb.append(str);
        sb.append(", chapterFullDisplayScene.contains(enterMethod):");
        sb.append(CollectionsKt___CollectionsKt.contains(LIZ, str));
        C19UF.LIZ(StringBuilderCache.release(sb));
        return z;
    }
}

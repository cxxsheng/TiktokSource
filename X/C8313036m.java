package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.036m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8313036m {
    public static final List<String> LIZ;
    public static final Map<String, String> LIZIZ;
    public static final LogSceneSelectorConfig LIZJ;

    static {
        C886203Rp c886203Rp = C886203Rp.LIZ;
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"global", "single-feed", "tab", "group_id"});
        LIZ = listListOf;
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("tab", "enter_from"), TuplesKt.to("group_id", "group_id"));
        LIZIZ = mapMapOf;
        LIZJ = new LogSceneSelectorConfig(listListOf, mapMapOf);
    }
}

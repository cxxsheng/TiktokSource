package X;

import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201791Aze implements QModel {
    public final List<SearchMusicAladdinPlayList> a;
    public final a0 b;
    public final ScrollStateObserver c;
    public final ItemMobParam d;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C2201791Aze(List playLists, a0 a0Var, C2201781Azd c2201781Azd, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(playLists, "playLists");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.a = playLists;
        this.b = a0Var;
        this.c = c2201781Azd;
        this.d = itemMobParam;
    }
}

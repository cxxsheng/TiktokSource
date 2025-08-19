package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchVideoGuideEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xlz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862640Xlz {
    public final Aweme LIZ;
    public final ItemMobParam LIZIZ;

    public final void LIZ(SearchVideoGuideEvent searchVideoGuideEvent) {
        String aid;
        searchVideoGuideEvent.LJJLIIIJL(this.LIZIZ.LJIILLIIL);
        searchVideoGuideEvent.LJJLIIIJ(this.LIZIZ.LJIILJJIL);
        searchVideoGuideEvent.LJJLL(this.LIZIZ.LJIIL);
        searchVideoGuideEvent.LJJIJIIJI(this.LIZIZ.LJII);
        searchVideoGuideEvent.LJJZ(this.LIZIZ.LJFF);
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchVideoGuideEvent.LJLI(aid);
    }

    public C862640Xlz(Aweme aweme, ItemMobParam itemMobParam) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.LIZ = aweme;
        this.LIZIZ = itemMobParam;
    }
}

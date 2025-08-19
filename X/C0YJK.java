package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJK, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YJK extends C0YJP {
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f2577m;

    @Override // X.C0YJP
    public final boolean LJII() {
        return this.l;
    }

    @Override // X.C0YJP
    public final int LIZJ() {
        Integer num = this.f2577m;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.C0YJP
    public final SearchResultShowMobEvent LIZIZ() {
        SearchResultShowMobEvent searchResultShowMobEventLIZIZ = super.LIZIZ();
        Map<String, String> mapLIZ = C1211470hWQ.LIZ(new View(this.a), C0YNF.LIZLLL(this.a));
        if (mapLIZ != null) {
            searchResultShowMobEventLIZIZ.appendExtraParams(mapLIZ);
        }
        return searchResultShowMobEventLIZIZ;
    }

    @Override // X.C0YJP
    public final boolean LJFF() {
        Aweme aweme;
        Aweme aweme2;
        SearchAggregateCommodity searchAggregateCommodity = this.d;
        if (searchAggregateCommodity != null && (aweme2 = searchAggregateCommodity.getAweme()) != null && aweme2.getAwemeType() == 0) {
            return true;
        }
        SearchAggregateCommodity searchAggregateCommodity2 = this.d;
        if (searchAggregateCommodity2 != null && (aweme = searchAggregateCommodity2.getAweme()) != null && aweme.getAwemeType() == 53) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ(BaseSearchResultMobEvent<?> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.LJI(event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YJK(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = false;
        this.f2577m = 0;
    }

    @Override // X.C0YJP
    public final SearchResultClickMobEvent LIZ(String buttonType, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEventLIZ = super.LIZ(buttonType, str, map);
        Map<String, String> mapLIZ = C1211470hWQ.LIZ(new View(this.a), C0YNF.LIZLLL(this.a));
        if (mapLIZ != null) {
            searchResultClickMobEventLIZ.appendExtraParams(mapLIZ);
        }
        return searchResultClickMobEventLIZ;
    }
}

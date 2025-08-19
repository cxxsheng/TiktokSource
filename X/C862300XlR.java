package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862300XlR extends SearchBasePresenter {
    public View i;

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        View view = this.i;
        Intrinsics.checkNotNull(view);
        C1184410gom.LIZJ(view);
        C878160YQh.LIZ.LIZ(null);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        ItemMobParam itemMobParamLIZJ;
        String aid;
        View view = this.i;
        Intrinsics.checkNotNull(view);
        SearchCardParams searchCardParams = this.h;
        ItemMobParam itemMobParamLIZJ2 = null;
        if (searchCardParams != null) {
            itemMobParamLIZJ = searchCardParams.LIZJ();
        } else {
            itemMobParamLIZJ = null;
        }
        Intrinsics.checkNotNull(itemMobParamLIZJ);
        C1184410gom.LIZIZ(view, itemMobParamLIZJ);
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        Aweme aweme = getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        SearchCardParams searchCardParams2 = this.h;
        if (searchCardParams2 != null) {
            itemMobParamLIZJ2 = searchCardParams2.LIZJ();
        }
        Intrinsics.checkNotNull(itemMobParamLIZJ2);
        concurrentHashMap.put(aid, new WeakReference<>(itemMobParamLIZJ2));
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        String aid;
        Intrinsics.checkNotNullParameter(model, "model");
        this.i = getQContext().getUiManager().rootView();
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        Aweme aweme = getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        ItemMobParam itemMobParamLIZJ = model.LIZJ();
        Intrinsics.checkNotNull(itemMobParamLIZJ);
        concurrentHashMap.put(aid, new WeakReference<>(itemMobParamLIZJ));
    }
}

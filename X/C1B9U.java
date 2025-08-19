package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;

/* renamed from: X.1B9U, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B9U extends AbstractC2204171B8i {
    public final boolean a;
    public final Aweme b;

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        String aid;
        String strLIZ;
        String aid2;
        super.onCardClick();
        Aweme aweme = getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            SearchEntranceService searchEntranceService = SearchEntranceService.INSTANCE;
            C1B9S searchC2VariableCollector = searchEntranceService.getSearchC2VariableCollector();
            if (this.a) {
                C1B9S searchC2VariableCollector2 = searchEntranceService.getSearchC2VariableCollector();
                String strLIZ2 = C569080MDn.LIZ(getPageContext());
                Aweme aweme2 = this.b;
                if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
                    aid2 = "";
                }
                strLIZ = searchC2VariableCollector2.LIZ(strLIZ2, aid2);
            } else {
                strLIZ = C569080MDn.LIZ(getPageContext());
            }
            searchC2VariableCollector.LJ(strLIZ, aid, true);
        }
    }

    public C1B9U(Aweme aweme, boolean z) {
        this.a = z;
        this.b = aweme;
    }
}

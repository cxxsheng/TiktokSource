package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YZ9, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZ9 extends C0YEH {
    public final int LJ;
    public final AbstractC888220Ym9<?> LJFF;
    public final C0YZA LJI;
    public int LJII;

    @Override // X.C0YEH
    public final void LIZ() {
        C0Z4H<FeedModel> c0z4h;
        List<Aweme> listLIZLLL = LIZLLL();
        if (listLIZLLL != null) {
            LIZIZ(listLIZLLL);
            return;
        }
        AbstractC888220Ym9<?> abstractC888220Ym9 = this.LJFF;
        if (abstractC888220Ym9 != null) {
            abstractC888220Ym9.addNotifyListener(this.LJI);
        }
        AbstractC888220Ym9<?> abstractC888220Ym92 = this.LJFF;
        if (abstractC888220Ym92 != null && (c0z4h = abstractC888220Ym92.b) != null) {
            c0z4h.LLLLZLLIL(new C1172030gUo(SearchRequestTrigger.INNER_LOAD_MORE).LIZIZ(), new HashMap());
        }
    }

    public final List<Aweme> LIZLLL() {
        List<?> listEmptyList;
        AbstractC888220Ym9<?> abstractC888220Ym9 = this.LJFF;
        if (abstractC888220Ym9 != null) {
            listEmptyList = abstractC888220Ym9.LJIIJJI();
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (this.LJII >= listEmptyList.size()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = listEmptyList.size();
        for (int i = this.LJII; i < size; i++) {
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i);
            if (orNull != null) {
                arrayList.clear();
                arrayList.add(orNull);
                List<Aweme> listLJJZZIII = C0YOB.LJJZZIII(arrayList, true);
                Intrinsics.checkNotNullExpressionValue(listLJJZZIII, "getAwemesInCachalot(...)");
                Iterator it = ((ArrayList) listLJJZZIII).iterator();
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (aweme != null) {
                        aweme.setSearchPosition(i);
                        arrayList2.add(aweme);
                    }
                }
            }
        }
        this.LJII = listEmptyList.size();
        LIZJ(arrayList2);
        return arrayList2;
    }

    public static void LIZJ(List list) {
        Object objLIZJ;
        String string;
        C0YQW c0yqw = new C0YQW();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (aweme.getSearchLogData() == null) {
                aweme.setSearchLogData(new SearchMergedLogData());
            }
            HashMap map = new HashMap();
            SearchMergedLogData searchLogData = aweme.getSearchLogData();
            String string2 = null;
            if ((searchLogData == null || (objLIZJ = searchLogData.LIZJ("parse_norm")) == null || (string = objLIZJ.toString()) == null || string.length() == 0 || Intrinsics.areEqual("0", string)) && !aweme.getSearchLogData().LIZ()) {
                Object objLIZ = c0yqw.LIZ(aweme);
                if (objLIZ != null) {
                    string2 = objLIZ.toString();
                }
                map.put("search_result_id", string2);
            }
            SearchMergedLogData searchLogData2 = aweme.getSearchLogData();
            if (searchLogData2 != null) {
                searchLogData2.LJFF(map);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YZA] */
    public C0YZ9(JSONObject jSONObject, AbstractC1023460cdB<?, ?> abstractC1023460cdB, int i) {
        AbstractC888220Ym9<?> abstractC888220Ym9;
        super(jSONObject);
        this.LJ = i;
        if (abstractC1023460cdB instanceof AbstractC888220Ym9) {
            abstractC888220Ym9 = (AbstractC888220Ym9) abstractC1023460cdB;
        } else {
            abstractC888220Ym9 = null;
        }
        this.LJFF = abstractC888220Ym9;
        this.LJI = new InterfaceC410620Fwf() { // from class: X.0YZA
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                LIZ();
            }

            public final void LIZ() {
                boolean zIsHasMore;
                C0YZ9 c0yz9 = this.a;
                AbstractC888220Ym9<?> abstractC888220Ym92 = c0yz9.LJFF;
                if (abstractC888220Ym92 != null) {
                    abstractC888220Ym92.clearNotifyListener(c0yz9.LJI);
                }
                C0YZ9 c0yz92 = this.a;
                AbstractC888220Ym9<?> abstractC888220Ym93 = c0yz92.LJFF;
                if (abstractC888220Ym93 != null) {
                    zIsHasMore = abstractC888220Ym93.isHasMore();
                } else {
                    zIsHasMore = false;
                }
                c0yz92.LIZJ = zIsHasMore;
                C0YZ9 c0yz93 = this.a;
                List<Aweme> listLIZLLL = c0yz93.LIZLLL();
                if (listLIZLLL == null) {
                    listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
                }
                c0yz93.LIZIZ(listLIZLLL);
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                LIZ();
            }
        };
        this.LJII = i + 1;
        this.LIZJ = abstractC888220Ym9 != null;
    }
}

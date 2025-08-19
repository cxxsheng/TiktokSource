package X;

import Y.ACallableS408S0100000_21;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.model.SearchBaseAwemeList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.detail.SearchFixOwnStreamBackAnchorExperiment;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881140Yaj extends C0YEH {
    public final List<Aweme> LJ;
    public final C895780YyL LJFF;
    public final BaseListPresenter<C895780YyL> LJI;
    public final C881130Yai LJII;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0YEH
    public final void LIZ() {
        String strOptString;
        SearchBaseAwemeList searchBaseAwemeList;
        BaseListPresenter<C895780YyL> baseListPresenter = this.LJI;
        Object[] objArr = new Object[2];
        int size = 0;
        objArr[0] = 4;
        C881150Yak c881150Yak = new C881150Yak();
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null || (strOptString = jSONObject.optString("load_more_url")) == null) {
            strOptString = "";
        }
        c881150Yak.LIZ = URLDecoder.decode(strOptString, "utf-8");
        if (getData() == 0 || ((searchBaseAwemeList = (SearchBaseAwemeList) getData()) != null && searchBaseAwemeList.getOffset() == 0)) {
            List<Aweme> list = this.LJ;
            if (list != null) {
                size = list.size();
            }
        } else {
            SearchBaseAwemeList searchBaseAwemeList2 = (SearchBaseAwemeList) getData();
            if (searchBaseAwemeList2 != null) {
                size = searchBaseAwemeList2.getOffset();
            }
        }
        c881150Yak.LIZJ = size;
        objArr[1] = c881150Yak;
        baseListPresenter.sendRequest(objArr);
        addNotifyListener(this.LJII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Yai] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0G80, X.0YyL] */
    public C881140Yaj(List<? extends Aweme> list, JSONObject jSONObject) {
        super(jSONObject);
        this.LJ = list;
        final List<Aweme> list2 = this.LJ;
        ?? r2 = new AbstractC897200Z1n<Aweme, SearchBaseAwemeList>(list2) { // from class: X.0YyL
            public final List<Aweme> a;

            @Override // X.AbstractC897200Z1n
            public final int LJJJJJ() {
                return 12;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final boolean isHasMore() {
                T t2 = this.mData;
                if (t2 != 0 && ((SearchBaseAwemeList) t2).hasMore()) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = list2;
                ArrayList arrayList = new ArrayList();
                if (list2 != 0) {
                    arrayList.addAll(list2);
                }
                LJJLIIIJ(null, arrayList);
            }

            @Override // X.AbstractC897200Z1n, X.C0G80
            public final boolean checkParams(Object... param) {
                Intrinsics.checkNotNullParameter(param, "param");
                if (param.length > 1 && (param[1] instanceof C881150Yak)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC897200Z1n, X.C0G80
            /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
            public final void handleData(SearchBaseAwemeList searchBaseAwemeList) {
                List<Aweme> awemeList;
                super.handleData(searchBaseAwemeList);
                boolean z = true;
                if (searchBaseAwemeList != 0 && (((awemeList = searchBaseAwemeList.getAwemeList()) != null && !awemeList.isEmpty()) || searchBaseAwemeList.getHasMore())) {
                    z = false;
                }
                this.mIsNewDataEmpty = z;
                if (z) {
                    SearchBaseAwemeList searchBaseAwemeList2 = (SearchBaseAwemeList) this.mData;
                    if (searchBaseAwemeList2 != null) {
                        searchBaseAwemeList2.setHasMore(false);
                        return;
                    }
                    return;
                }
                this.mData = searchBaseAwemeList;
            }

            @Override // X.AbstractC1023460cdB
            public final void loadMoreList(Object... params) {
                C881150Yak c881150Yak;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params[1];
                if ((obj instanceof C881150Yak) && (c881150Yak = (C881150Yak) obj) != null) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS408S0100000_21(c881150Yak, 9), 0);
                }
            }

            @Override // X.AbstractC1023460cdB
            public final void refreshList(Object... params) {
                C881150Yak c881150Yak;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params[1];
                if ((obj instanceof C881150Yak) && (c881150Yak = (C881150Yak) obj) != null) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS408S0100000_21(c881150Yak, 9), 0);
                }
            }
        };
        this.LJFF = r2;
        BaseListPresenter<C895780YyL> baseListPresenter = new BaseListPresenter<>();
        this.LJI = baseListPresenter;
        this.LJII = new InterfaceC410620Fwf() { // from class: X.0Yai
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                LIZ();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void LIZ() {
                List<Aweme> awemeList;
                C881140Yaj c881140Yaj = this.a;
                c881140Yaj.LJFF.clearNotifyListener(c881140Yaj.LJII);
                C881140Yaj c881140Yaj2 = this.a;
                c881140Yaj2.LIZJ = c881140Yaj2.LJFF.isHasMore();
                SearchBaseAwemeList searchBaseAwemeList = (SearchBaseAwemeList) getData();
                if (searchBaseAwemeList != null && (awemeList = searchBaseAwemeList.getAwemeList()) != null) {
                    C881140Yaj c881140Yaj3 = this.a;
                    for (Aweme aweme : awemeList) {
                        if (((Boolean) SearchFixOwnStreamBackAnchorExperiment.LIZ.getValue()).booleanValue() && aweme != null) {
                            aweme.putOtherParams("from_search_own_stream", 1);
                        }
                    }
                    c881140Yaj3.LIZIZ(awemeList);
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                LIZ();
            }
        };
        baseListPresenter.bindModel(r2);
        this.LIZJ = true;
    }
}

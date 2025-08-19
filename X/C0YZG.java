package X;

import Y.ACallableS413S0100000_26;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YZG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZG extends C0YEH {
    public final List<Aweme> LJ;
    public final C895790YyM LJFF;
    public final BaseListPresenter<C895790YyM> LJI;
    public final C0YZF LJII;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0YEH
    public final void LIZ() throws UnsupportedEncodingException {
        String strOptString;
        int iOptInt;
        int iOptInt2;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        SearchCommodityAggregateResponse searchCommodityAggregateResponse;
        BaseListPresenter<C895790YyM> baseListPresenter = this.LJI;
        Object[] objArr = new Object[2];
        int size = 0;
        objArr[0] = 4;
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null || (strOptString = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)) == null) {
            strOptString = "";
        }
        String strDecode = URLDecoder.decode(strOptString, "utf-8");
        if (getData() == 0 || ((searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) getData()) != null && searchCommodityAggregateResponse.getCursor() == 0)) {
            JSONObject jSONObject2 = this.LIZ;
            if (jSONObject2 != null) {
                size = jSONObject2.optInt("cursor");
            } else {
                List<Aweme> list = this.LJ;
                if (list != null) {
                    size = list.size();
                }
            }
        } else {
            SearchCommodityAggregateResponse searchCommodityAggregateResponse2 = (SearchCommodityAggregateResponse) getData();
            if (searchCommodityAggregateResponse2 != null) {
                size = searchCommodityAggregateResponse2.getCursor();
            }
        }
        JSONObject jSONObject3 = this.LIZ;
        if (jSONObject3 != null) {
            iOptInt = jSONObject3.optInt("count");
        } else {
            iOptInt = 12;
        }
        JSONObject jSONObject4 = this.LIZ;
        if (jSONObject4 != null) {
            iOptInt2 = jSONObject4.optInt("need_personal_recommend");
        } else {
            iOptInt2 = 1;
        }
        JSONObject jSONObject5 = this.LIZ;
        String strOptString7 = null;
        if (jSONObject5 != null) {
            strOptString2 = jSONObject5.optString("query");
        } else {
            strOptString2 = null;
        }
        JSONObject jSONObject6 = this.LIZ;
        if (jSONObject6 != null) {
            strOptString3 = jSONObject6.optString("search_id");
        } else {
            strOptString3 = null;
        }
        JSONObject jSONObject7 = this.LIZ;
        if (jSONObject7 != null) {
            strOptString4 = jSONObject7.optString("ecom_theme");
        } else {
            strOptString4 = null;
        }
        JSONObject jSONObject8 = this.LIZ;
        if (jSONObject8 != null) {
            strOptString5 = jSONObject8.optString("search_channel");
        } else {
            strOptString5 = null;
        }
        JSONObject jSONObject9 = this.LIZ;
        if (jSONObject9 != null) {
            strOptString6 = jSONObject9.optString("enter_from");
        } else {
            strOptString6 = null;
        }
        JSONObject jSONObject10 = this.LIZ;
        if (jSONObject10 != null) {
            strOptString7 = jSONObject10.optString(MiPushMessage.KEY_EXTRA);
        }
        objArr[1] = new C1200870hFK(iOptInt, strDecode, strOptString2, strOptString3, size, strOptString4, iOptInt2, strOptString5, strOptString6, strOptString7);
        baseListPresenter.sendRequest(objArr);
        addNotifyListener(this.LJII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0YZF] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0G80, X.0YyM] */
    public C0YZG(List<? extends Aweme> list, JSONObject jSONObject) {
        super(jSONObject);
        this.LJ = list;
        final List<Aweme> list2 = this.LJ;
        ?? r2 = new AbstractC897200Z1n<Aweme, SearchCommodityAggregateResponse>(list2) { // from class: X.0YyM
            public final List<Aweme> a;

            @Override // X.AbstractC897200Z1n
            public final int LJJJJJ() {
                return 12;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1023460cdB
            public final boolean isHasMore() {
                T t2 = this.mData;
                if (t2 != 0 && ((SearchCommodityAggregateResponse) t2).hasMore()) {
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
                if (param.length > 1 && (param[1] instanceof C1200870hFK)) {
                    return true;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC897200Z1n, X.C0G80
            /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
            public final void handleData(SearchCommodityAggregateResponse searchCommodityAggregateResponse) {
                List<SearchAggregateCommodity> items;
                super.handleData(searchCommodityAggregateResponse);
                boolean z = true;
                if (searchCommodityAggregateResponse != 0 && (((items = searchCommodityAggregateResponse.getItems()) != null && !items.isEmpty()) || searchCommodityAggregateResponse.getHasMore())) {
                    z = false;
                }
                this.mIsNewDataEmpty = z;
                if (z) {
                    SearchCommodityAggregateResponse searchCommodityAggregateResponse2 = (SearchCommodityAggregateResponse) this.mData;
                    if (searchCommodityAggregateResponse2 != null) {
                        searchCommodityAggregateResponse2.setHasMore(false);
                        return;
                    }
                    return;
                }
                this.mData = searchCommodityAggregateResponse;
            }

            @Override // X.AbstractC1023460cdB
            public final void loadMoreList(Object... params) {
                C1200870hFK c1200870hFK;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params[1];
                if ((obj instanceof C1200870hFK) && (c1200870hFK = (C1200870hFK) obj) != null) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS413S0100000_26(c1200870hFK, 5), 0);
                }
            }

            @Override // X.AbstractC1023460cdB
            public final void refreshList(Object... params) {
                C1200870hFK c1200870hFK;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params[1];
                if ((obj instanceof C1200870hFK) && (c1200870hFK = (C1200870hFK) obj) != null) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS413S0100000_26(c1200870hFK, 5), 0);
                }
            }
        };
        this.LJFF = r2;
        BaseListPresenter<C895790YyM> baseListPresenter = new BaseListPresenter<>();
        this.LJI = baseListPresenter;
        this.LJII = new InterfaceC410620Fwf() { // from class: X.0YZF
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                LIZ();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void LIZ() {
                List<SearchAggregateCommodity> items;
                Aweme aweme;
                C0YZG c0yzg = this.a;
                c0yzg.LJFF.clearNotifyListener(c0yzg.LJII);
                C0YZG c0yzg2 = this.a;
                c0yzg2.LIZJ = c0yzg2.LJFF.isHasMore();
                SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) getData();
                if (searchCommodityAggregateResponse != null && (items = searchCommodityAggregateResponse.getItems()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (SearchAggregateCommodity searchAggregateCommodity : items) {
                        if (searchAggregateCommodity != null && (aweme = searchAggregateCommodity.getAweme()) != null) {
                            arrayList.add(aweme);
                        }
                    }
                    this.a.LIZIZ(arrayList);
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

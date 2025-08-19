package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveList;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.model.request.SearchLiveListRequest;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel;
import com.ss.android.ugc.aweme.discover.ui.live.SearchMivLiveSearchIdFix;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* renamed from: X.0YyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895820YyP extends SearchLiveModel {
    public final List<Aweme> d;
    public final String e;
    public final Set<String> f;
    public boolean h;
    public String i;
    public String j = "";
    public boolean g = true;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel, X.AbstractC897200Z1n, X.AbstractC1023460cdB
    public final List<SearchLiveStruct> getItems() {
        T t2 = this.mData;
        if (t2 == 0) {
            return null;
        }
        return ((SearchLiveList) t2).LJJLL();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel, X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (this.g) {
            return true;
        }
        return super.isHasMore();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        List<Aweme> list = this.d;
        if ((list == null || ((ArrayList) list).isEmpty()) && super.isDataEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel, X.C0LMX
    public final List<Aweme> getAwemeList() {
        ArrayList arrayList = new ArrayList();
        if (((ArrayList) this.d).size() > 0) {
            arrayList.addAll(this.d);
        }
        if (getItems() != null) {
            for (SearchLiveStruct searchLiveStruct : ((SearchLiveList) this.mData).LJJLL()) {
                if (searchLiveStruct != null && searchLiveStruct.getLiveAweme() != null) {
                    arrayList.add(searchLiveStruct.getLiveAweme());
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel, X.AbstractC897200Z1n
    /* renamed from: LJJJJJL */
    public final /* bridge */ /* synthetic */ void handleData(ISearchBusinessModel iSearchBusinessModel) throws JSONException {
        handleData((SearchLiveList) iSearchBusinessModel);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel, X.AbstractC897200Z1n, X.C0G80
    public final /* bridge */ /* synthetic */ void handleData(Object obj) throws JSONException {
        handleData((SearchLiveList) obj);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel, X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        this.g = false;
        this.h = true;
        LJL(LJJII(objArr), 0L, LJJJIL(), "", objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel, X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        long cursor;
        String strLJJJJ;
        if (this.g) {
            refreshList(objArr);
            return;
        }
        T t2 = this.mData;
        if (t2 != 0) {
            cursor = ((SearchLiveList) t2).getCursor();
        } else {
            cursor = 0;
        }
        if (((Boolean) SearchMivLiveSearchIdFix.LIZ.getValue()).booleanValue()) {
            strLJJJJ = this.i;
        } else {
            strLJJJJ = LJJJJ();
        }
        String strLJJII = LJJII(objArr);
        if (isDataEmpty()) {
            cursor = 0;
        }
        LJL(strLJJII, cursor, LJJJIL(), strLJJJJ, objArr);
    }

    public C895820YyP(List<Aweme> list) {
        StringBuilder sb = new StringBuilder();
        this.d = new ArrayList();
        this.f = new HashSet();
        if (list != null) {
            for (Aweme aweme : list) {
                if (aweme != null) {
                    this.d.add(aweme);
                    this.f.add(aweme.getAid());
                    sb.append(aweme.getAid());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        this.e = sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel
    /* renamed from: LJJZZI */
    public final void handleData(SearchLiveList searchLiveList) {
        LJJJJZI(null);
        int i = this.mListQueryType;
        boolean z = true;
        if (i == 1 || i == 4) {
            if (this.h) {
                if (searchLiveList != 0) {
                    C897220Z1p.LIZ(searchLiveList);
                    if (((Boolean) SearchMivLiveSearchIdFix.LIZ.getValue()).booleanValue() && searchLiveList.getLogPb() != null) {
                        this.i = searchLiveList.getLogPb().getImprId();
                    }
                    LJJLIIIJLJLI(searchLiveList.getRequestId());
                }
                this.mData = searchLiveList;
                if (searchLiveList != 0 && !CollectionUtils.isEmpty(searchLiveList.LJJLL())) {
                    C895930Yya.LIZIZ();
                } else {
                    C895930Yya.LIZ();
                }
                T t2 = this.mData;
                if (t2 != 0 && ((SearchLiveList) t2).LJJLL() != null) {
                    int size = ((SearchLiveList) this.mData).LJJLL().size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        SearchLiveStruct searchLiveStruct = ((SearchLiveList) this.mData).LJJLL().get(size);
                        if (searchLiveStruct != null) {
                            if (!searchLiveStruct.isSearchLiveCrad()) {
                                ((SearchLiveList) this.mData).LJJLL().remove(size);
                            } else if (searchLiveStruct.getLiveAweme() != null) {
                                if (((HashSet) this.f).contains(searchLiveStruct.getLiveAweme().getAid())) {
                                    ((SearchLiveList) this.mData).LJJLL().remove(size);
                                } else {
                                    searchLiveStruct.getLiveAweme().setRequestId(LJJJ());
                                }
                            }
                        }
                    }
                }
            } else {
                if (searchLiveList != 0 && !CollectionUtils.isEmpty(searchLiveList.LJJLL())) {
                    z = false;
                }
                this.mIsNewDataEmpty = z;
                if (z) {
                    ((SearchLiveList) this.mData).setHasMore(false);
                    C895930Yya.LIZ();
                } else {
                    C895930Yya.LIZIZ();
                    ArrayList arrayList = new ArrayList();
                    if (searchLiveList != 0 && searchLiveList.LJJLL() != null) {
                        for (SearchLiveStruct searchLiveStruct2 : searchLiveList.LJJLL()) {
                            if (searchLiveStruct2 != null) {
                                if (searchLiveStruct2.isSearchLiveCrad()) {
                                    if (searchLiveStruct2.getLiveAweme() != null) {
                                        if (!((HashSet) this.f).contains(searchLiveStruct2.getLiveAweme().getAid())) {
                                            searchLiveStruct2.getLiveAweme().setRequestId(LJJJ());
                                        }
                                    }
                                }
                            }
                            arrayList.add(searchLiveStruct2);
                        }
                    }
                    ((SearchLiveList) this.mData).LJJLL().addAll(arrayList);
                    ((SearchLiveList) this.mData).setHasMore(searchLiveList.hasMore());
                    ((SearchLiveList) this.mData).setCursor(searchLiveList.getCursor());
                }
            }
        }
        this.h = false;
    }

    public final void LJL(final String str, final long j, final String str2, final String str3, final Object... objArr) {
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: X.0YyS
            public final /* synthetic */ int d = 20;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                C895820YyP c895820YyP = this.a;
                String str4 = str;
                long j2 = j;
                int i = this.d;
                String str5 = str2;
                String str6 = str3;
                Object[] objArr2 = objArr;
                c895820YyP.getClass();
                SearchLiveListRequest searchLiveListRequest = new SearchLiveListRequest(str4);
                searchLiveListRequest.LJJIL(j2);
                searchLiveListRequest.LJIILL(i);
                searchLiveListRequest.LJJIJIIJI(c895820YyP.LJJJJIZL());
                searchLiveListRequest.LJJIIZ(c895820YyP.j);
                searchLiveListRequest.LJIJ(str5);
                searchLiveListRequest.LJJIIZI(str6);
                searchLiveListRequest.LJJIZ(c895820YyP.e);
                if (objArr2.length > 2) {
                    Object obj = objArr2[2];
                    if ((obj instanceof Map) && !((Map) obj).isEmpty()) {
                        searchLiveListRequest.LIZIZ = (Map) objArr2[2];
                    }
                }
                return c895820YyP.LJJJJL(searchLiveListRequest);
            }
        }, 0);
    }
}

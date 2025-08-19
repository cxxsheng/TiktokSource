package X;

import Y.AObjectS98S0200000_49;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.VisionSearchAwemeModel;
import com.ss.android.ugc.aweme.visionsearch.model.data.Data;
import com.ss.android.ugc.aweme.visionsearch.model.data.Extra;
import com.ss.android.ugc.aweme.visionsearch.model.data.PageModel;
import com.ss.android.ugc.aweme.visionsearch.model.data.Room;
import com.ss.android.ugc.aweme.visionsearch.model.data.Status;
import com.ss.android.ugc.aweme.visionsearch.model.data.VisionSearchRsp;
import com.ss.android.ugc.aweme.visionsearch.model.repo.VisionSearchApi;
import com.ss.android.ugc.aweme.visionsearch.model.viewmodel.VisionSearchSharedViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271561Dot implements InterfaceC411160FxX {
    public final PageModel LIZ;
    public Observer<C2271621Doz<AnonymousClass1032>> LIZIZ;
    public final List<Room> LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    @Override // X.InterfaceC411160FxX
    public final String getSearchId() {
        return this.LIZ.getSearchId();
    }

    public C2271561Dot(PageModel pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.LIZ = pageData;
        this.LIZJ = new ArrayList();
        this.LIZLLL = "";
        this.LJ = "";
    }

    @Override // X.InterfaceC411160FxX
    public final void LIZ(VisionSearchAwemeModel.C2430811 onFetchDataListener) {
        Intrinsics.checkNotNullParameter(onFetchDataListener, "onFetchDataListener");
        LIZLLL(new C318920CVj(0), true).observeForever(new AObjectS98S0200000_49(this, onFetchDataListener, 1));
    }

    @Override // X.InterfaceC411160FxX
    public final void LIZJ(VisionSearchAwemeModel.AnonymousClass1 onFetchDataListener) {
        int i;
        Intrinsics.checkNotNullParameter(onFetchDataListener, "onFetchDataListener");
        if (C2271431Dog.LIZJ().size() == 0) {
            onFetchDataListener.onFail();
            return;
        }
        int i2 = this.LJIIIIZZ;
        boolean z = false;
        if (i2 == 0) {
            onFetchDataListener.LIZ(new ArrayList(), false);
            return;
        }
        if (i2 < 10) {
            i = 0;
        } else {
            i = i2 - 10;
        }
        List<String> listSubList = C2271431Dog.LIZJ().subList(i, i2 - 1);
        if (i > 0) {
            z = true;
        }
        onFetchDataListener.LIZ(listSubList, z);
        this.LJIIIIZZ = i;
    }

    @Override // X.InterfaceC411160FxX
    public final void LIZIZ(VisionSearchAwemeModel.C2430801 onFetchDataListener) {
        Intrinsics.checkNotNullParameter(onFetchDataListener, "onFetchDataListener");
        if (C2271431Dog.LIZJ().size() == 0) {
            onFetchDataListener.onFail();
            return;
        }
        if (this.LJIIIZ < C2271431Dog.LIZJ().size()) {
            onFetchDataListener.LIZ(C2271431Dog.LIZJ().subList(this.LJIIIZ, C2271431Dog.LIZJ().size()), this.LJI);
            this.LJIIIZ = C2271431Dog.LIZJ().size();
        } else if (!this.LJI) {
            onFetchDataListener.LIZ(new ArrayList(), this.LJI);
        } else {
            LIZLLL(new C318920CVj(0), false).observeForever(new AObjectS98S0200000_49(this, onFetchDataListener, 0));
        }
    }

    public final List<AbstractC2271651Dp2> LJ(List<Room> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return null;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Room room = (Room) obj;
            if (C554901zE.LIZ(room) != null) {
                ((ArrayList) this.LIZJ).add(room);
                int i3 = this.LJII;
                arrayList.add(new C2271641Dp1(room, i3, i3, this.LJ, this.LIZLLL, this.LIZ.getSessionId()));
                this.LJII++;
            }
            i = i2;
        }
        return arrayList;
    }

    public final MutableLiveData LIZLLL(C318920CVj req, final boolean z) {
        int size;
        Intrinsics.checkNotNullParameter(req, "req");
        final MutableLiveData mutableLiveData = new MutableLiveData();
        String str = req.LIZ;
        if (str != null && str.length() != 0) {
            String str2 = req.LIZ;
            Intrinsics.checkNotNull(str2);
            this.LJ = str2;
        } else if (this.LIZ.getQueryId() != null) {
            String queryId = this.LIZ.getQueryId();
            Intrinsics.checkNotNull(queryId);
            this.LJ = queryId;
        }
        List<Room> searchDataList = this.LIZ.getSearchDataList();
        if (searchDataList != null && this.LJFF == 0 && (!searchDataList.isEmpty())) {
            this.LIZLLL = this.LIZ.getSearchId();
            AnonymousClass1032 anonymousClass1032 = new AnonymousClass1032(LJ(searchDataList), 30);
            anonymousClass1032.LJ = Boolean.valueOf(this.LIZ.getHasMore());
            mutableLiveData.setValue(new C2271621Doz(anonymousClass1032, Status.Success));
            Integer cursor = this.LIZ.getCursor();
            if (cursor != null) {
                size = cursor.intValue();
            } else {
                size = searchDataList.size();
            }
            this.LJFF = size;
            return mutableLiveData;
        }
        VisionSearchApi visionSearchApi = C2271401Dod.LIZ;
        C2271401Dod.LIZ(this.LIZ.getAwemeId(), this.LIZ.getSessionId(), this.LJFF, new InterfaceC2271371Doa<VisionSearchRsp>() { // from class: X.1Dop
            @Override // X.InterfaceC2271371Doa
            public final void onException(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                mutableLiveData.setValue(new C2271621Doz<>(null, Status.Failed));
            }

            @Override // X.InterfaceC2271371Doa
            public final void LIZ(VisionSearchRsp result) {
                String prompts;
                List<Room> searchData;
                List<Room> searchData2;
                Boolean hasMore;
                boolean zBooleanValue;
                List<Room> searchData3;
                List<Room> searchData4;
                Integer offset;
                Boolean hasMore2;
                List list;
                Intrinsics.checkNotNullParameter(result, "result");
                C2271561Dot c2271561Dot = this.LIZ;
                String queryId2 = c2271561Dot.LJ;
                MutableLiveData<C2271621Doz<AnonymousClass1032>> liveData = mutableLiveData;
                boolean z2 = z;
                Intrinsics.checkNotNullParameter(queryId2, "queryId");
                Intrinsics.checkNotNullParameter(liveData, "liveData");
                Integer statusCode = result.getStatusCode();
                if (statusCode != null && statusCode.intValue() == 0) {
                    if (TextUtils.isEmpty(c2271561Dot.LIZLLL)) {
                        c2271561Dot.LIZLLL = "";
                        c2271561Dot.LIZ.setSearchId("");
                    }
                    Data response = result.getResponse();
                    if (response != null) {
                        searchData = response.getSearchData();
                    } else {
                        searchData = null;
                    }
                    if (z2) {
                        C2268161DjP c2268161DjP = (C2268161DjP) ((LinkedHashMap) C2271431Dog.LIZ).get(Integer.valueOf(VisionSearchSharedViewModel.g));
                        if (c2268161DjP != null && (list = (List) ((LinkedHashMap) c2268161DjP.LIZIZ).get(queryId2)) != null) {
                            list.clear();
                        }
                    }
                    C2271431Dog.LIZ(queryId2, searchData);
                    Data response2 = result.getResponse();
                    if (response2 != null) {
                        searchData2 = response2.getSearchData();
                    } else {
                        searchData2 = null;
                    }
                    List<AbstractC2271651Dp2> listLJ = c2271561Dot.LJ(searchData2);
                    List listLIZJ = C2271431Dog.LIZJ();
                    Extra extra = result.getExtra();
                    Data response3 = result.getResponse();
                    if (response3 != null) {
                        hasMore = response3.getHasMore();
                    } else {
                        hasMore = null;
                    }
                    AnonymousClass1032 anonymousClass10322 = new AnonymousClass1032(listLJ, listLIZJ, extra, null, hasMore);
                    Data response4 = result.getResponse();
                    int size2 = 0;
                    if (response4 != null && (hasMore2 = response4.getHasMore()) != null) {
                        zBooleanValue = hasMore2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    c2271561Dot.LJI = zBooleanValue;
                    Data response5 = result.getResponse();
                    if (response5 != null && (offset = response5.getOffset()) != null) {
                        c2271561Dot.LJFF = offset.intValue();
                    } else {
                        Data response6 = result.getResponse();
                        if (response6 != null && (searchData3 = response6.getSearchData()) != null && (!searchData3.isEmpty())) {
                            int i = c2271561Dot.LJFF;
                            Data response7 = result.getResponse();
                            if (response7 != null && (searchData4 = response7.getSearchData()) != null) {
                                size2 = searchData4.size();
                            }
                            c2271561Dot.LJFF = i + size2;
                        }
                    }
                    liveData.setValue(new C2271621Doz<>(anonymousClass10322, Status.Success));
                    return;
                }
                Data response8 = result.getResponse();
                if (response8 != null) {
                    prompts = response8.getPrompts();
                } else {
                    prompts = null;
                }
                new Throwable(prompts);
                liveData.setValue(new C2271621Doz<>(null, Status.Failed));
            }
        }, 8);
        mutableLiveData.setValue(new C2271621Doz(null, Status.Loading));
        return mutableLiveData;
    }
}

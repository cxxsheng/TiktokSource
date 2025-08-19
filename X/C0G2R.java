package X;

import bolts.Task;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.api.PoiMapListApi;
import com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2R, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2R extends C0Z3G<Aweme, PoiAroundHotAwemeResponse> {
    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        PoiAroundHotAwemeResponse poiAroundHotAwemeResponse = (PoiAroundHotAwemeResponse) this.mData;
        if (poiAroundHotAwemeResponse == null || poiAroundHotAwemeResponse.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        T t2 = this.mData;
        if (t2 != 0) {
            return ((PoiAroundHotAwemeResponse) t2).getAwemeList();
        }
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        int iLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 2) {
            return;
        }
        T t2 = this.mData;
        if (t2 == 0) {
            iLJJLIIIJLJLI = 0;
        } else {
            iLJJLIIIJLJLI = ((PoiAroundHotAwemeResponse) t2).LJJLIIIJLJLI() + 1;
        }
        PoiMapListApi.PoiNewsRetrofitApi poiNewsRetrofitApi = PoiMapListApi.LIZ;
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiMapListApi.LIZ.getPoiAroundHotAwemeList(zIsLocationEnabled ? 1 : 0, (String) obj, iLJJLIIIJLJLI, 18, 0).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 2) {
            return;
        }
        PoiMapListApi.PoiNewsRetrofitApi poiNewsRetrofitApi = PoiMapListApi.LIZ;
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        PoiMapListApi.LIZ.getPoiAroundHotAwemeList(zIsLocationEnabled ? 1 : 0, (String) obj, 1, 18, 0).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<Aweme> arrayList;
        ?? r3 = (PoiAroundHotAwemeResponse) obj;
        if (r3 != 0) {
            int i = this.mListQueryType;
            if (i != 1) {
                if (i != 4) {
                    this.mData = r3;
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                PoiAroundHotAwemeResponse poiAroundHotAwemeResponse = (PoiAroundHotAwemeResponse) this.mData;
                if (poiAroundHotAwemeResponse == null || (arrayList = poiAroundHotAwemeResponse.getAwemeList()) == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList2.addAll(arrayList);
                arrayList2.addAll(r3.getAwemeList());
                PoiAroundHotAwemeResponse poiAroundHotAwemeResponse2 = (PoiAroundHotAwemeResponse) this.mData;
                if (poiAroundHotAwemeResponse2 != null) {
                    poiAroundHotAwemeResponse2.setAwemeList(arrayList2);
                }
                ((PoiAroundHotAwemeResponse) this.mData).LJJLIIIJLLLLLLLZ(r3.LJJLIIIJLJLI());
                ((PoiAroundHotAwemeResponse) this.mData).setHasMore(r3.getHasMore());
                return;
            }
            this.mData = r3;
        }
    }
}

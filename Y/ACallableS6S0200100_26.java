package Y;

import X.C1182980gmT;
import X.C1189180gwT;
import X.C1190220gy9;
import X.C1197550h9y;
import X.C1197710hAE;
import X.C1199820hDd;
import X.C1218180hhF;
import X.C877210YMq;
import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ACallableS6S0200100_26 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS6S0200100_26 aCallableS6S0200100_26) {
        byte[] bArrLIZJ = C1218180hhF.LIZJ(((C1190220gy9) aCallableS6S0200100_26.l1).LIZ, (Bitmap) aCallableS6S0200100_26.l0);
        ((C1190220gy9) aCallableS6S0200100_26.l1).LIZJ = System.currentTimeMillis() - aCallableS6S0200100_26.j2;
        return bArrLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$0(ACallableS6S0200100_26 aCallableS6S0200100_26) {
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData;
        C1197710hAE<C1197550h9y> value;
        String enterFrom;
        String enterMethod;
        String searchType;
        String searchChannel;
        String typeDetail;
        String enterMethod2;
        String enterFromSecond;
        String clientEngineExtra;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        SearchEnterParam searchEnterParamLJJJZ;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        PhotoEnterModel photoEnterModel7;
        PhotoEnterModel photoEnterModel8;
        if (((Ref.ObjectRef) aCallableS6S0200100_26.l0).element != 0) {
            C1199820hDd.LJ = System.currentTimeMillis();
            C1189180gwT c1189180gwT = ((PhotoSearchFragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT != null && (photoEnterModel8 = c1189180gwT.a) != null) {
                enterFrom = photoEnterModel8.getEnterFrom();
            } else {
                enterFrom = null;
            }
            C1199820hDd.LJJIIJZLJL = enterFrom;
            C1189180gwT c1189180gwT2 = ((PhotoSearchFragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT2 != null && (photoEnterModel7 = c1189180gwT2.a) != null) {
                enterMethod = photoEnterModel7.getEnterMethod();
            } else {
                enterMethod = null;
            }
            C1199820hDd.LJJIIZ = enterMethod;
            C1189180gwT c1189180gwT3 = ((PhotoSearchFragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT3 != null && (photoEnterModel6 = c1189180gwT3.a) != null) {
                searchType = photoEnterModel6.getSearchType();
            } else {
                searchType = null;
            }
            C1199820hDd.LJJIIZI = searchType;
            C1189180gwT c1189180gwT4 = ((PhotoSearchFragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT4 != null && (photoEnterModel5 = c1189180gwT4.a) != null) {
                searchChannel = photoEnterModel5.getSearchChannel();
            } else {
                searchChannel = null;
            }
            C1199820hDd.LJJIJ = searchChannel;
            C1189180gwT c1189180gwT5 = ((PhotoSearchFragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT5 != null && (photoEnterModel4 = c1189180gwT5.a) != null) {
                typeDetail = photoEnterModel4.getTypeDetail();
            } else {
                typeDetail = null;
            }
            C1199820hDd.LJJIJIIJI = typeDetail;
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(((PhotoSearchFragment) aCallableS6S0200100_26.l1).d);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("image_bitmap_second_switch_thread_cost", Long.valueOf(System.currentTimeMillis() - aCallableS6S0200100_26.j2));
            searchResultShowEventLJIIIZ.LJJIFFI(linkedHashMap);
            PhotoSearchFragment photoSearchFragment = (PhotoSearchFragment) aCallableS6S0200100_26.l1;
            SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS6S0200100_26.l0;
            PhotoSearchFragment photoSearchFragment2 = (PhotoSearchFragment) aCallableS6S0200100_26.l1;
            searchPhotoRequest.LIZ = (byte[]) objectRef.element;
            searchPhotoRequest.LIZIZ = null;
            searchPhotoRequest.LIZLLL = null;
            searchPhotoRequest.LJ = null;
            C1189180gwT c1189180gwT6 = photoSearchFragment2.o;
            if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null) {
                enterMethod2 = photoEnterModel3.getEnterMethod();
            } else {
                enterMethod2 = null;
            }
            searchPhotoRequest.LJI = enterMethod2;
            searchPhotoRequest.LJFF = null;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(photoSearchFragment2.getContext())) != null) {
                enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchPhotoRequest.LJIIIZ = enterFromSecond;
            C1189180gwT c1189180gwT7 = photoSearchFragment2.o;
            if (c1189180gwT7 != null && (photoEnterModel2 = c1189180gwT7.a) != null) {
                clientEngineExtra = photoEnterModel2.getClientEngineExtra();
            } else {
                clientEngineExtra = null;
            }
            searchPhotoRequest.LJIILIIL = clientEngineExtra;
            photoSearchFragment.EV(searchPhotoRequest);
            if (Utils.LJIILLIIL(((PhotoSearchFragment) aCallableS6S0200100_26.l1).o)) {
                ((PhotoSearchFragment) aCallableS6S0200100_26.l1).HV();
                return null;
            }
            C1189180gwT c1189180gwT8 = ((PhotoSearchFragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT8 != null && (photoEnterModel = c1189180gwT8.a) != null && photoEnterModel.getForbidBackgroundAnim()) {
                ((PhotoSearchFragment) aCallableS6S0200100_26.l1).AV();
                return null;
            }
            ((PhotoSearchFragment) aCallableS6S0200100_26.l1).BV();
            return null;
        }
        PhotoSearchModel photoSearchModel = ((PhotoSearchFragment) aCallableS6S0200100_26.l1).n;
        if (photoSearchModel != null && (mutableLiveData = photoSearchModel.k) != null && (value = mutableLiveData.getValue()) != null) {
            value.LIZ(Status.Failed);
        }
        ((PhotoSearchFragment) aCallableS6S0200100_26.l1).GV(true);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$1(ACallableS6S0200100_26 aCallableS6S0200100_26) {
        MutableLiveData<C1197710hAE<ECSearchCommodityResponse>> mutableLiveData;
        C1197710hAE<ECSearchCommodityResponse> value;
        String enterFrom;
        String enterMethod;
        String searchType;
        String searchChannel;
        String typeDetail;
        String enterMethod2;
        String enterFromSecond;
        String clientEngineExtra;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        SearchEnterParam searchEnterParamLJJJZ;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        PhotoEnterModel photoEnterModel7;
        PhotoEnterModel photoEnterModel8;
        if (((Ref.ObjectRef) aCallableS6S0200100_26.l0).element != 0) {
            C1199820hDd.LJ = System.currentTimeMillis();
            C1189180gwT c1189180gwT = ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT != null && (photoEnterModel8 = c1189180gwT.a) != null) {
                enterFrom = photoEnterModel8.getEnterFrom();
            } else {
                enterFrom = null;
            }
            C1199820hDd.LJJIIJZLJL = enterFrom;
            C1189180gwT c1189180gwT2 = ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT2 != null && (photoEnterModel7 = c1189180gwT2.a) != null) {
                enterMethod = photoEnterModel7.getEnterMethod();
            } else {
                enterMethod = null;
            }
            C1199820hDd.LJJIIZ = enterMethod;
            C1189180gwT c1189180gwT3 = ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT3 != null && (photoEnterModel6 = c1189180gwT3.a) != null) {
                searchType = photoEnterModel6.getSearchType();
            } else {
                searchType = null;
            }
            C1199820hDd.LJJIIZI = searchType;
            C1189180gwT c1189180gwT4 = ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT4 != null && (photoEnterModel5 = c1189180gwT4.a) != null) {
                searchChannel = photoEnterModel5.getSearchChannel();
            } else {
                searchChannel = null;
            }
            C1199820hDd.LJJIJ = searchChannel;
            C1189180gwT c1189180gwT5 = ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT5 != null && (photoEnterModel4 = c1189180gwT5.a) != null) {
                typeDetail = photoEnterModel4.getTypeDetail();
            } else {
                typeDetail = null;
            }
            C1199820hDd.LJJIJIIJI = typeDetail;
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).d);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("image_bitmap_second_switch_thread_cost", Long.valueOf(System.currentTimeMillis() - aCallableS6S0200100_26.j2));
            searchResultShowEventLJIIIZ.LJJIFFI(linkedHashMap);
            PhotoSearchV1Fragment photoSearchV1Fragment = (PhotoSearchV1Fragment) aCallableS6S0200100_26.l1;
            SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS6S0200100_26.l0;
            PhotoSearchV1Fragment photoSearchV1Fragment2 = (PhotoSearchV1Fragment) aCallableS6S0200100_26.l1;
            searchPhotoRequest.LIZ = (byte[]) objectRef.element;
            searchPhotoRequest.LIZIZ = null;
            searchPhotoRequest.LIZLLL = null;
            searchPhotoRequest.LJ = null;
            C1189180gwT c1189180gwT6 = photoSearchV1Fragment2.o;
            if (c1189180gwT6 != null && (photoEnterModel3 = c1189180gwT6.a) != null) {
                enterMethod2 = photoEnterModel3.getEnterMethod();
            } else {
                enterMethod2 = null;
            }
            searchPhotoRequest.LJI = enterMethod2;
            searchPhotoRequest.LJFF = null;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(photoSearchV1Fragment2.getContext())) != null) {
                enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            searchPhotoRequest.LJIIIZ = enterFromSecond;
            C1189180gwT c1189180gwT7 = photoSearchV1Fragment2.o;
            if (c1189180gwT7 != null && (photoEnterModel2 = c1189180gwT7.a) != null) {
                clientEngineExtra = photoEnterModel2.getClientEngineExtra();
            } else {
                clientEngineExtra = null;
            }
            searchPhotoRequest.LJIILIIL = clientEngineExtra;
            photoSearchV1Fragment.EV(searchPhotoRequest);
            if (Utils.LJIILLIIL(((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).o)) {
                ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).HV();
                return null;
            }
            C1189180gwT c1189180gwT8 = ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).o;
            if (c1189180gwT8 != null && (photoEnterModel = c1189180gwT8.a) != null && photoEnterModel.getForbidBackgroundAnim()) {
                ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).AV();
                return null;
            }
            ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).BV();
            return null;
        }
        PhotoSearchModelV1 photoSearchModelV1 = ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).n;
        if (photoSearchModelV1 != null && (mutableLiveData = photoSearchModelV1.l) != null && (value = mutableLiveData.getValue()) != null) {
            value.LIZ(Status.Failed);
        }
        ((PhotoSearchV1Fragment) aCallableS6S0200100_26.l1).GV(true);
        return null;
    }

    public ACallableS6S0200100_26(Object obj, Object obj2, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.j2 = j;
    }
}

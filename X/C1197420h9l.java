package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BannerData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.VideoQueryData;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.videosearch.model.VideoSearchModel$setSortParams$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0h9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197420h9l extends AbstractC1197570hA0 {
    public static final /* synthetic */ int y = 0;
    public PhotoEnterModel d;
    public C1183050gma e;
    public C1197550h9y g;
    public String j;
    public C1198100hAr l;
    public CommodityResultParam n;
    public final MutableLiveData<SearchAggregateCommodity> o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableSharedFlow<Unit> r;
    public final SharedFlow<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Integer> f3051t;
    public final C1197430h9m u;
    public String v;
    public final ItemMobParam w;
    public String x;
    public final SearchResultParam f = new SearchResultParam();
    public final SearchPhotoRequest h = new SearchPhotoRequest();
    public C1197730hAG i = new C1197730hAG();
    public final MutableLiveData<C1197710hAE<C1197550h9y>> k = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public long f3050m = -1;

    @Override // X.InterfaceC1195610h6q
    public final MutableLiveData<C1195050h5w> HM0() {
        return null;
    }

    @Override // X.InterfaceC1195610h6q
    public final void cj(String str) {
    }

    @Override // X.InterfaceC1195610h6q
    public final void nV0(SearchPhotoRequest request, CommodityResultParam commodityResultParam) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC1195610h6q
    public final SearchPhotoRequest Du0() {
        return this.h;
    }

    @Override // X.InterfaceC1195610h6q
    public final MutableLiveData<C1197710hAE<?>> qx() {
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData = this.k;
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.search.vision.model.data.Resources<*>>");
        return mutableLiveData;
    }

    @Override // X.InterfaceC1195610h6q
    public final boolean isHasMore() {
        C1197550h9y c1197550h9y = this.g;
        if (c1197550h9y != null) {
            Intrinsics.checkNotNull(c1197550h9y);
            if (c1197550h9y.hasMore()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1197420h9l() {
        MutableLiveData<SearchAggregateCommodity> mutableLiveData = new MutableLiveData<>();
        this.o = mutableLiveData;
        this.p = mutableLiveData;
        this.q = new MutableLiveData();
        MutableSharedFlow<Unit> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.r = mutableSharedFlowMutableSharedFlow$default;
        this.s = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.f3051t = new MutableLiveData<>();
        this.u = new C1197430h9m();
        this.v = UGCMonitor.TYPE_PHOTO;
        ItemMobParam.LJLIL.getClass();
        this.w = new ItemMobParam();
        this.x = "";
    }

    @Override // X.InterfaceC1195610h6q
    public final void bS(String str) {
        this.j = str;
    }

    @Override // X.InterfaceC1195610h6q
    public final void N4(PhotoEnterModel photoEnterModel) {
        Intrinsics.checkNotNullParameter(photoEnterModel, "photoEnterModel");
        this.d = photoEnterModel;
    }

    @Override // X.InterfaceC1195610h6q
    public final void Ca0(int i) {
        this.e = new C1183050gma(i);
        this.f.fragmentCode = i;
    }

    public final void el1(C1197550h9y c1197550h9y) {
        SearchAggregateCommodity originCommodity;
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LogPbBean logPb = c1197550h9y.getLogPb();
        String imprId = null;
        if (logPb != null) {
            imprId = logPb.getImprId();
        }
        c882420Ycn.LJII(c1197550h9y.getLogPb(), imprId);
        Iterator it = ((ArrayList) ExtensionKt.LIZIZ(c1197550h9y)).iterator();
        while (it.hasNext()) {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) it.next();
            Commodity commodity = searchAggregateCommodity.getCommodity();
            if (commodity != null) {
                commodity.setLogPb(c1197550h9y.getLogPb());
            }
            String str = this.v;
            if (Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
                searchAggregateCommodity.setRawPic(this.j);
                searchAggregateCommodity.setSearchCoord(this.h.LIZLLL);
            } else if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                searchAggregateCommodity.setRawPic(this.i.LIZLLL);
                searchAggregateCommodity.setSearchCoord(this.i.LJ);
                searchAggregateCommodity.setGroupId(this.i.LIZ);
                searchAggregateCommodity.setKeyId(this.i.LIZIZ);
            }
            searchAggregateCommodity.setLogPbBean(c1197550h9y.getLogPb());
        }
        BannerData bannerDataLJIILLIIL = c1197550h9y.LJIILLIIL();
        if (bannerDataLJIILLIIL != null && (originCommodity = bannerDataLJIILLIIL.getOriginCommodity()) != null) {
            Commodity commodity2 = originCommodity.getCommodity();
            if (commodity2 != null) {
                commodity2.setLogPb(c1197550h9y.getLogPb());
            }
            if (Intrinsics.areEqual(this.v, UGCMonitor.TYPE_PHOTO)) {
                originCommodity.setRawPic(this.j);
                originCommodity.setSearchCoord(this.h.LIZLLL);
            }
            originCommodity.setLogPbBean(c1197550h9y.getLogPb());
        }
        PhotoEnterModel photoEnterModel = this.d;
        String str2 = this.x;
        C1197730hAG c1197730hAG = this.i;
        C1193800h3v.LIZIZ(c1197550h9y, photoEnterModel, str2, c1197730hAG.LJIIIIZZ, c1197730hAG.LJ);
    }

    public final void fl1(C1197730hAG request, final CommodityResultParam commodityResultParam) {
        Intrinsics.checkNotNullParameter(request, "request");
        String sortParams = null;
        this.a = null;
        Zk1(request);
        if (commodityResultParam == null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new VideoSearchModel$setSortParams$1(this, null), 3, null);
        }
        this.n = commodityResultParam;
        this.v = UGCMonitor.TYPE_VIDEO;
        this.g = null;
        request.LJIIJ = 0;
        this.i = request;
        this.k.setValue(new C1197710hAE<>(null, null, Status.Loading, null));
        C1197430h9m c1197430h9m = this.u;
        if (commodityResultParam != null) {
            sortParams = commodityResultParam.getSortParams();
        }
        c1197430h9m.LIZ(request, sortParams, new InterfaceC1198660hBl<C1197550h9y>() { // from class: X.0h9s
            @Override // X.InterfaceC1198660hBl
            public final void onComplete(C1197550h9y finalResult) {
                Intrinsics.checkNotNullParameter(finalResult, "finalResult");
            }

            @Override // X.InterfaceC1198660hBl
            public final void onException(Throwable th) {
                Exception exc;
                MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData = this.LIZ.k;
                if (th instanceof Exception) {
                    exc = (Exception) th;
                } else {
                    exc = null;
                }
                mutableLiveData.setValue(new C1197710hAE<>(null, exc, Status.Failed, commodityResultParam));
            }

            @Override // X.InterfaceC1198660hBl
            public final void onSuccess(C1197550h9y c1197550h9y) {
                String imprId;
                List<VideoQueryData> videoQueryDataList;
                C1197550h9y result = c1197550h9y;
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.dl1(result);
                this.LIZ.bl1(result);
                C1197420h9l c1197420h9l = this.LIZ;
                c1197420h9l.g = result;
                C1197730hAG c1197730hAG = c1197420h9l.i;
                LogPbBean logPb = result.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                c1197730hAG.LJIIIIZZ = imprId;
                PhotoSearchBusinessConfig photoSearchBusinessConfig = result.D;
                if (photoSearchBusinessConfig != null && (videoQueryDataList = photoSearchBusinessConfig.getVideoQueryDataList()) != null && (!videoQueryDataList.isEmpty()) && c1197730hAG.LIZIZ == null) {
                    c1197730hAG.LJ = videoQueryDataList.get(0).getDetection();
                    c1197730hAG.LIZLLL = videoQueryDataList.get(0).getImageUri();
                    c1197730hAG.LIZIZ = videoQueryDataList.get(0).getQueryId();
                    c1197730hAG.LIZJ = videoQueryDataList.get(0).getTosId();
                }
                ItemMobParam itemMobParam = c1197420h9l.w;
                String str = c1197730hAG.LJIIIIZZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                itemMobParam.getClass();
                itemMobParam.LJIIL = str;
                ItemMobParam itemMobParam2 = c1197420h9l.w;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("image_search_");
                String str3 = c1197730hAG.LIZLLL;
                if (str3 != null) {
                    str2 = str3;
                }
                sb.append(str2);
                itemMobParam2.LJIJ(StringBuilderCache.release(sb));
                c1197420h9l.el1(result);
                if (commodityResultParam == null) {
                    this.LIZ.o.setValue(C1197810hAO.LIZ(result));
                }
                this.LIZ.k.setValue(new C1197710hAE<>(result, null, Status.Success, commodityResultParam));
            }
        });
    }
}

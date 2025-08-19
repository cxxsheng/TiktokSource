package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiNearbyRecommendStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiMapDetailModel;
import com.ss.android.ugc.aweme.poi.model.helper.PoiMapNearbyRecommendModel;
import com.ss.android.ugc.aweme.poi.nearby.bean.PoiAroundHotAwemeResponse;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$DistanceType;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$RouteInfoType;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt__RangesKt;

/* renamed from: X.160F, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160F extends ViewModel {
    public LocationResult d;
    public PoiBundle g;
    public final PoiMapDetailModel a = new PoiMapDetailModel();
    public final PoiMapNearbyRecommendModel b = new PoiMapNearbyRecommendModel();
    public PoiMapParams c = new PoiMapParams();
    public final MutableLiveData<Integer> e = new MutableLiveData<>();
    public final MutableLiveData<PoiDetail> f = new MutableLiveData<>();
    public final C0G2R h = new C0G2R();
    public final C207485160y i = new C2244551CmQ<C0G2R, InterfaceC207486160z>() { // from class: X.160y
        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onSuccess() {
            Integer numValueOf;
            InterfaceC207486160z interfaceC207486160z;
            AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
            PoiAroundHotAwemeResponse poiAroundHotAwemeResponse = null;
            if (abstractC1023460cdB != null && (numValueOf = Integer.valueOf(abstractC1023460cdB.getListQueryType())) != null) {
                if (numValueOf.intValue() == 1) {
                    InterfaceC207486160z interfaceC207486160z2 = (InterfaceC207486160z) this.mView;
                    if (interfaceC207486160z2 != null) {
                        T t2 = this.mModel;
                        if (t2 != 0) {
                            poiAroundHotAwemeResponse = (PoiAroundHotAwemeResponse) t2.getData();
                        }
                        interfaceC207486160z2.G21(poiAroundHotAwemeResponse);
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() != 4 || (interfaceC207486160z = (InterfaceC207486160z) this.mView) == null) {
                    return;
                }
                T t3 = this.mModel;
                if (t3 != 0) {
                    poiAroundHotAwemeResponse = (PoiAroundHotAwemeResponse) t3.getData();
                }
                interfaceC207486160z.Ji0(poiAroundHotAwemeResponse);
            }
        }

        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            Integer numValueOf;
            InterfaceC207486160z interfaceC207486160z;
            AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
            if (abstractC1023460cdB != null && (numValueOf = Integer.valueOf(abstractC1023460cdB.getListQueryType())) != null) {
                if (numValueOf.intValue() == 1) {
                    InterfaceC207486160z interfaceC207486160z2 = (InterfaceC207486160z) this.mView;
                    if (interfaceC207486160z2 != null) {
                        interfaceC207486160z2.I21();
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() != 4 || (interfaceC207486160z = (InterfaceC207486160z) this.mView) == null) {
                    return;
                }
                interfaceC207486160z.eZ0();
            }
        }
    };
    public final MutableLiveData<Integer> j = new MutableLiveData<>();
    public final MutableLiveData<PoiNearbyRecommendStruct> k = new MutableLiveData<>();
    public double l = -2.0d;

    /* renamed from: m, reason: collision with root package name */
    public PoiMapConstants$DistanceType f4221m = PoiMapConstants$DistanceType.NULL;
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<PoiMapConstants$RouteInfoType> p = new MutableLiveData<>();
    public final MutableLiveData<C160D> q = new MutableLiveData<>();
    public final MutableLiveData<RoutePlan> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public RoutePlan f4222t = RoutePlan.NULL;
    public final MutableLiveData<Integer> u = new MutableLiveData<>();

    public static boolean Zk1(PoiDetail poiDetail) {
        Intrinsics.checkNotNullParameter(poiDetail, "poiDetail");
        return Intrinsics.areEqual(poiDetail.getBackendType(), "130206");
    }

    public static boolean Yk1(PoiDetail poiDetail) {
        Intrinsics.checkNotNullParameter(poiDetail, "poiDetail");
        return ArraysKt___ArraysKt.contains(new String[]{"130204", "130205"}, poiDetail.getBackendType());
    }

    public final void al1(PoiDetail poiDetail, Double d, C160D c160d) {
        PoiMapConstants$DistanceType poiMapConstants$DistanceType;
        if (poiDetail != null && d != null) {
            if (SimpleLocationHelper.Companion.isLocationEnabled() && AnonymousClass1607.LIZJ(c160d)) {
                boolean zLIZJ = C160M.LIZJ(poiDetail.getCityCode());
                boolean zLIZLLL = C160M.LIZLLL(this.d, poiDetail.poiStruct);
                boolean zContains = RangesKt__RangesKt.rangeTo(0.0d, 300.0d).contains(d);
                if ((Yk1(poiDetail) && zLIZJ) || (Zk1(poiDetail) && zLIZLLL)) {
                    poiMapConstants$DistanceType = PoiMapConstants$DistanceType.NO_TRANS;
                } else if (zLIZJ) {
                    poiMapConstants$DistanceType = PoiMapConstants$DistanceType.LOCAL;
                } else if (zContains) {
                    poiMapConstants$DistanceType = PoiMapConstants$DistanceType.NEARBY;
                } else {
                    poiMapConstants$DistanceType = PoiMapConstants$DistanceType.NO_TRANS;
                }
            } else {
                poiMapConstants$DistanceType = PoiMapConstants$DistanceType.NO_TRANS;
            }
            this.f4221m = poiMapConstants$DistanceType;
        }
    }

    public final void bl1(PoiDetail poiDetail, Double d, C160D c160d) {
        PoiMapConstants$RouteInfoType poiMapConstants$RouteInfoType;
        Integer numValueOf;
        MutableLiveData<PoiMapConstants$RouteInfoType> mutableLiveData = this.p;
        if (poiDetail == null || d == null || !AnonymousClass1607.LIZJ(c160d) || !SimpleLocationHelper.Companion.isLocationEnabled()) {
            poiMapConstants$RouteInfoType = PoiMapConstants$RouteInfoType.NULL;
        } else {
            boolean zLIZJ = C160M.LIZJ(poiDetail.getCityCode());
            boolean zLIZLLL = C160M.LIZLLL(this.d, poiDetail.poiStruct);
            if ((Yk1(poiDetail) && zLIZJ) || (Zk1(poiDetail) && zLIZLLL)) {
                poiMapConstants$RouteInfoType = PoiMapConstants$RouteInfoType.NULL;
            } else if (!zLIZJ && !RangesKt__RangesKt.rangeTo(0.0d, 50.0d).contains(d)) {
                if (c160d != null) {
                    numValueOf = Integer.valueOf(c160d.LIZLLL);
                } else {
                    numValueOf = null;
                }
                if (AnonymousClass1607.LIZLLL(numValueOf) && d.doubleValue() > 50.0d) {
                    poiMapConstants$RouteInfoType = PoiMapConstants$RouteInfoType.DRIVE_INFO;
                } else {
                    poiMapConstants$RouteInfoType = PoiMapConstants$RouteInfoType.NULL;
                }
            } else {
                poiMapConstants$RouteInfoType = PoiMapConstants$RouteInfoType.MULTI_TAB;
            }
        }
        mutableLiveData.setValue(poiMapConstants$RouteInfoType);
    }
}

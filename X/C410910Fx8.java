package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS65S0210000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410910Fx8 extends AbstractC1023460cdB<Aweme, PoiRateAwemeResponse> {
    public static final /* synthetic */ int c = 0;
    public final PoiSpuRateListViewModel a;
    public final List<C411310Fxm> b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((PoiRateAwemeResponse) t2).getHasMore() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            C411310Fxm c411310Fxm = (C411310Fxm) it.next();
            Aweme awemeLIZ = c411310Fxm.LIZ();
            if (awemeLIZ != null) {
                AwemeService.LJIJI().LLIIIZ(awemeLIZ.m838clone());
                awemeLIZ.setRateScore(c411310Fxm.LIZLLL());
                arrayList.add(awemeLIZ);
            }
        }
        return arrayList;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(true);
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(false);
    }

    public final void LJIIJJI(boolean z) {
        PoiSpuRateListViewModel poiSpuRateListViewModel = this.a;
        InterfaceC411010FxI interfaceC411010FxI = new InterfaceC411010FxI() { // from class: X.0Fx6
            @Override // X.InterfaceC411010FxI
            public final void LIZ(final PoiRateAwemeResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                final C410910Fx8 c410910Fx8 = this.LIZ;
                c410910Fx8.mHandler.post(new Runnable() { // from class: X.0Fx5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C410910Fx8 c410910Fx82 = c410910Fx8;
                        c410910Fx82.mIsLoading = false;
                        c410910Fx82.handleData(data);
                        List<InterfaceC410620Fwf> list = c410910Fx8.mNotifyListeners;
                        if (list != null) {
                            for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                                if (interfaceC410620Fwf != null) {
                                    interfaceC410620Fwf.onSuccess();
                                }
                            }
                        }
                    }
                });
            }

            @Override // X.InterfaceC411010FxI
            public final void onError(Throwable throwable) {
                Exception exc;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C410910Fx8 c410910Fx8 = this.LIZ;
                c410910Fx8.mIsLoading = false;
                List<InterfaceC410620Fwf> list = c410910Fx8.mNotifyListeners;
                if (list != null) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                        if (interfaceC410620Fwf != null) {
                            if (throwable instanceof Exception) {
                                exc = (Exception) throwable;
                            } else {
                                exc = null;
                            }
                            interfaceC410620Fwf.onFailed(exc);
                        }
                    }
                }
            }
        };
        poiSpuRateListViewModel.getClass();
        poiSpuRateListViewModel.withState(new ALambdaS65S0210000_42(z, poiSpuRateListViewModel, interfaceC411010FxI, 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    /* renamed from: LJIILIIL, reason: merged with bridge method [inline-methods] */
    public final void handleData(PoiRateAwemeResponse poiRateAwemeResponse) {
        boolean z;
        List<C411310Fxm> listEmptyList;
        if (poiRateAwemeResponse != 0 && !CollectionUtils.isEmpty(poiRateAwemeResponse.LJJLIIJ())) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            if (this.mListQueryType == 1) {
                ((ArrayList) this.b).clear();
            }
            List<C411310Fxm> list = this.b;
            if (poiRateAwemeResponse == 0 || (listEmptyList = poiRateAwemeResponse.LJJLIIJ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ArrayList) list).addAll(listEmptyList);
            this.mData = poiRateAwemeResponse;
            return;
        }
        T t2 = this.mData;
        if (t2 == 0) {
            return;
        }
        ((PoiRateAwemeResponse) t2).setHasMore(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C410910Fx8(PoiSpuRateListViewModel poiSpuRateListViewModel, PoiRateAwemeResponse poiRateAwemeResponse) {
        this.a = poiSpuRateListViewModel;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.mData = poiRateAwemeResponse;
        arrayList.addAll(poiRateAwemeResponse.LJJLIIJ());
    }
}

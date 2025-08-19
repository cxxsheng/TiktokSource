package X;

import X.C1306190jzC;
import Y.AActionS589S0100000_28;
import Y.AConsumerS115S0100000_28;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.commonfeed.model.DetailHotSpotModel;
import com.ss.android.ugc.aweme.teen.detailfeed.hotspot.api.TeenHotSpotApi;
import com.ss.android.ugc.aweme.teen.detailfeed.ui.fragment.TeenHotSpotDetailFeedFragment;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS22S1101000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0jzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306190jzC {
    public Disposable LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public final C1306120jz5 LIZIZ() {
        return (C1306120jz5) this.LIZJ.getValue();
    }

    public C1306190jzC(TeenHotSpotDetailFeedFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28((AbstractC1306010jyu) fragment, 754));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28((AbstractC1306010jyu) fragment, 753));
    }

    public final void LIZLLL(String str) {
        List<TeenHotSpot> value = LIZIZ().a.getValue();
        ArrayList arrayList = new ArrayList();
        if (value != null) {
            for (TeenHotSpot teenHotSpot : value) {
                if (!StringsKt__StringsJVMKt.equals$default(teenHotSpot.getHotId(), str, false, 2, null)) {
                    arrayList.add(teenHotSpot);
                }
            }
        }
        LIZIZ().a.setValue(arrayList);
    }

    public final void LIZ(int i, final String hotId) {
        final boolean z;
        Intrinsics.checkNotNullParameter(hotId, "hotId");
        if (hotId.length() == 0) {
            return;
        }
        List<TeenHotSpot> value = LIZIZ().a.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        TeenHotSpotApi.API api = TeenHotSpotApi.LIZ;
        this.LIZ = TeenHotSpotApi.LIZ.fetchHotSpotFeed(hotId, 0, TeenHotSpotApi.LIZIZ, "", z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS589S0100000_28(this, 4)).subscribe(new AConsumerS115S0100000_28((Function1) new Function1<DetailHotSpotModel, Unit>() { // from class: com.ss.android.ugc.aweme.teen.detailfeed.hotspot.presenter.TeenHotSpotPresenter$firstLoadHotSpotFeed$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DetailHotSpotModel detailHotSpotModel) {
                List<TeenHotSpot> hotspotList;
                String title;
                DetailHotSpotModel detailHotSpotModel2 = detailHotSpotModel;
                if (detailHotSpotModel2 != null) {
                    detailHotSpotModel2.setAwemeListRequestId();
                }
                this.this$0.LJ(hotId, detailHotSpotModel2, z);
                if (detailHotSpotModel2 != null && (hotspotList = detailHotSpotModel2.getHotspotList()) != null) {
                    String str = hotId;
                    C1306190jzC c1306190jzC = this.this$0;
                    for (TeenHotSpot teenHotSpot : hotspotList) {
                        if (Intrinsics.areEqual(teenHotSpot.getHotId(), str)) {
                            TeenHotSpot value2 = c1306190jzC.LIZIZ().c.getValue();
                            if (value2 != null) {
                                title = value2.getTitle();
                            } else {
                                title = null;
                            }
                            if (Intrinsics.areEqual(title, "")) {
                                c1306190jzC.LIZIZ().c.setValue(teenHotSpot);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 109), new AConsumerS115S0100000_28((Function1) new ALambdaS22S1101000_28(this, hotId, i, 1), 109));
    }

    public final void LIZJ(int i, String str, Throwable th) {
        ApiException apiException;
        if (th instanceof ApiServerException) {
            apiException = (ApiException) th;
        } else {
            apiException = null;
        }
        if (apiException != null && apiException.getErrorCode() == 3022005) {
            List<TeenHotSpot> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            MutableLiveData<List<TeenHotSpot>> mutableLiveData = LIZIZ().a;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableLiveData.setValue(listEmptyList);
            LIZLLL(str);
            return;
        }
        if (i == 1) {
            LIZIZ().g.setValue(-2);
        } else {
            if (i != 2) {
                return;
            }
            ((C1304650jwi) this.LIZIZ.getValue()).e.setValue(-2);
        }
    }

    public final void LJFF(int i, String hotId, String version) {
        Intrinsics.checkNotNullParameter(hotId, "hotId");
        Intrinsics.checkNotNullParameter(version, "version");
        if (hotId.length() != 0 && version.length() != 0) {
            TeenHotSpotApi.API api = TeenHotSpotApi.LIZ;
            this.LIZ = TeenHotSpotApi.LIZ.fetchHotSpotFeed(hotId, i, TeenHotSpotApi.LIZIZ, version, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS589S0100000_28(this, 5)).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS153S1100000_28(this, hotId, 16), 109), new AConsumerS115S0100000_28((Function1) new ALambdaS153S1100000_28(this, hotId, 17), 109));
        }
    }

    public final void LJ(String str, DetailHotSpotModel detailHotSpotModel, boolean z) {
        List<Aweme> awemeList;
        if (detailHotSpotModel != null && detailHotSpotModel.status_code == 0) {
            if (z) {
                List<TeenHotSpot> hotspotList = detailHotSpotModel.getHotspotList();
                MutableLiveData<List<TeenHotSpot>> mutableLiveData = LIZIZ().a;
                if (hotspotList == null) {
                    hotspotList = CollectionsKt__CollectionsKt.emptyList();
                }
                mutableLiveData.setValue(hotspotList);
            }
            List<Aweme> listLIZ = C01NW.LIZ(detailHotSpotModel.getAwemeList(), false);
            HashMap<String, DetailHotSpotModel> value = LIZIZ().e.getValue();
            if (value == null) {
                value = new HashMap<>();
            }
            DetailHotSpotModel detailHotSpotModel2 = value.get(str);
            if (detailHotSpotModel2 != null) {
                awemeList = detailHotSpotModel2.getAwemeList();
            } else {
                awemeList = null;
            }
            if (listLIZ != null && !listLIZ.isEmpty()) {
                C821360W3v.LIZ("hot_spot_feed", listLIZ);
                if (detailHotSpotModel2 == null) {
                    value.put(str, detailHotSpotModel);
                    LIZIZ().e.setValue(value);
                    return;
                }
                if (awemeList != null && !awemeList.isEmpty()) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
                    Iterator<T> it = awemeList.iterator();
                    while (it.hasNext()) {
                        String aid = ((Aweme) it.next()).getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        arrayList.add(aid);
                    }
                    HashSet hashSet = new HashSet(arrayList);
                    if (listLIZ != null) {
                        for (Aweme aweme : listLIZ) {
                            if (!CollectionsKt___CollectionsKt.contains(hashSet, aweme.getAid())) {
                                awemeList.add(aweme);
                            }
                        }
                    }
                    listLIZ = awemeList;
                }
                value.put(str, new DetailHotSpotModel(CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ), detailHotSpotModel.getHasMore(), detailHotSpotModel.getVersion(), detailHotSpotModel.getCursor(), null, null));
                LIZIZ().e.setValue(value);
                return;
            }
            detailHotSpotModel.setHasMore(0);
            if (awemeList != null && !awemeList.isEmpty()) {
                detailHotSpotModel2.setHasMore(0);
                detailHotSpotModel2.setVersion(detailHotSpotModel.getVersion());
                value.put(str, detailHotSpotModel2);
            } else {
                LIZLLL(str);
            }
            LIZIZ().e.setValue(value);
        }
    }
}

package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.viewmodel;

import X.AbstractC1443570nYm;
import X.C09V4;
import X.C09VA;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469280oEF;
import X.C1469600oEl;
import X.C1470590oGM;
import X.C1471520oHr;
import X.C1471680oI7;
import X.C1471720oIB;
import X.C1471740oID;
import X.C1621630sBy;
import X.C260910A4g;
import X.C470430IQc;
import X.InterfaceC1162704Zy;
import X.InterfaceC1469380oEP;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.coupon.AnchorCouponContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincard.AnchorExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.LiveAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel;
import com.bytedance.android.livesdk.message.model.ShelfCardTradeData;
import com.bytedance.android.livesdk.message.model.ShelfTradeData;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseAnchorShelfDisplayViewModel extends CommonShelfDisplayViewModel<C1471720oIB> {
    public InterfaceC1469380oEP f;
    public final MutableLiveData<C260910A4g> g = new MutableLiveData<>();

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final String al1() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a858);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public final InterfaceC1469380oEP hl1() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.f;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final void cl1() {
        OpenPlatformContext openPlatformContextLIZ = hl1().LIZ();
        if (openPlatformContextLIZ != null) {
            ((LiveAnchorLaunchContextService) openPlatformContextLIZ.LIZIZ(LiveAnchorLaunchContextService.class)).openLiveCastingMiniApp();
        }
    }

    public final boolean el1() {
        if (C1470590oGM.LIZ.getValue().LJIJJ() != 1 || hl1().getMemoryStatus().c != 1) {
            return false;
        }
        return true;
    }

    public BaseAnchorShelfDisplayViewModel() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.f = interfaceC1469380oEP;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final void initData() {
        InterfaceC1162704Zy<ShelfTradeData> interfaceC1162704ZyDl1;
        Observable<AbstractC1443570nYm<ShelfTradeData>> observableOnValueChanged;
        Observable<R> map;
        Disposable disposableSubscribe;
        Disposable disposableLJI;
        super.initData();
        OpenPlatformContext openPlatformContextLIZ = hl1().LIZ();
        if (openPlatformContextLIZ != null && (disposableLJI = AnchorCouponContextService.LJI((AnchorCouponContextService) openPlatformContextLIZ.LIZIZ(AnchorCouponContextService.class), 1, new ALambdaS914S0100000_30(this, 911))) != null) {
            Yk1(disposableLJI);
        }
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyDl1 = c1462200o2pLIZ.dl1()) != null && (observableOnValueChanged = interfaceC1162704ZyDl1.onValueChanged()) != null) {
            final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(209);
            Observable<AbstractC1443570nYm<ShelfTradeData>> observableFilter = observableOnValueChanged.filter(new Predicate(aFLambdaS388S0000000_30) { // from class: X.0oIE
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_30, "function");
                    this.a = aFLambdaS388S0000000_30;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (map = observableFilter.map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(210), 32))) != 0 && (disposableSubscribe = map.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 912), 407))) != null) {
                Yk1(disposableSubscribe);
            }
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1471520oHr.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 913), 407));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        Yk1(disposableSubscribe2);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel.CommonShelfDisplayViewModel
    public final void bl1(ShelfInfo shelfInfo) {
        List<ShelfCardInfo> listEmptyList;
        super.bl1(shelfInfo);
        if (shelfInfo == null || (listEmptyList = shelfInfo.b) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        kl1(this, listEmptyList, null, 2);
    }

    public final void fl1(long j) {
        OpenPlatformContext openPlatformContextLIZ = hl1().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorExplainCardContextService anchorExplainCardContextService = (AnchorExplainCardContextService) openPlatformContextLIZ.LIZIZ(AnchorExplainCardContextService.class);
            AFLambdaS328S0000000_30 onSuccess = AFLambdaS328S0000000_30.get$arr$(344);
            AFLambdaS383S0000000_25 onFail = AFLambdaS383S0000000_25.get$arr$(89);
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFail, "onFail");
            anchorExplainCardContextService.LJII(j, 0L, onSuccess, onFail);
        }
    }

    public final void jl1(long j) {
        OpenPlatformContext openPlatformContextLIZ = hl1().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorExplainCardContextService anchorExplainCardContextService = (AnchorExplainCardContextService) openPlatformContextLIZ.LIZIZ(AnchorExplainCardContextService.class);
            AFLambdaS328S0000000_30 onSuccess = AFLambdaS328S0000000_30.get$arr$(345);
            AFLambdaS383S0000000_25 onFail = AFLambdaS383S0000000_25.get$arr$(90);
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFail, "onFail");
            anchorExplainCardContextService.LJII(j, 1L, onSuccess, onFail);
        }
    }

    public final void il1(String schema, boolean z) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        hl1().openMiniApp(schema, new C1469600oEl(LaunchParamConstant$Scene.LIZ, "live", "preview", "solid_entrance", "live_take_page", "shelf_show_page", null, null, null, true, z, null, 10176));
    }

    public final C470430IQc dl1(List<ShelfCardInfo> cardInfoList, ShelfTradeData shelfTradeData) {
        List<C09VA> list;
        List<C09VA> list2;
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        if (!el1() || cardInfoList.isEmpty() || shelfTradeData == null || (list = shelfTradeData.d) == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (shelfTradeData != null && (list2 = shelfTradeData.d) != null) {
            for (C09VA c09va : list2) {
                String str = c09va.b;
                if (str == null) {
                    str = "";
                }
                String str2 = c09va.c;
                if (str2 == null) {
                    str2 = "0";
                }
                arrayList.add(new C1471740oID(str, str2));
            }
        }
        if (!(!arrayList.isEmpty())) {
            return null;
        }
        return new C470430IQc(1, arrayList);
    }

    public final C1471680oI7 gl1(ShelfCardInfo cardInfo, ShelfTradeData shelfTradeData) {
        ShelfCardTradeData shelfCardTradeData;
        List<C09V4> list;
        List<C09V4> list2;
        Map<Long, ShelfCardTradeData> map;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        if (shelfTradeData != null && (map = shelfTradeData.e) != null) {
            shelfCardTradeData = map.get(Long.valueOf(cardInfo.getCardId()));
        } else {
            shelfCardTradeData = null;
        }
        if (el1() && shelfCardTradeData != null && (list = shelfCardTradeData.c) != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            if (shelfCardTradeData != null && (list2 = shelfCardTradeData.c) != null) {
                for (C09V4 c09v4 : list2) {
                    String str = c09v4.b;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = c09v4.c;
                    if (str2 == null) {
                        str2 = "0";
                    }
                    arrayList.add(new C1471740oID(str, str2));
                }
            }
            return new C1471680oI7(cardInfo, new C470430IQc(2, arrayList));
        }
        return new C1471680oI7(cardInfo, null);
    }

    public static void kl1(BaseAnchorShelfDisplayViewModel baseAnchorShelfDisplayViewModel, List list, ShelfTradeData shelfTradeData, int i) {
        InterfaceC1162704Zy<ShelfTradeData> interfaceC1162704ZyDl1;
        if ((i & 1) != 0 && (list = (List) baseAnchorShelfDisplayViewModel.c.getValue()) == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ != null && (interfaceC1162704ZyDl1 = c1462200o2pLIZ.dl1()) != null) {
                shelfTradeData = interfaceC1162704ZyDl1.getValue();
            } else {
                shelfTradeData = null;
            }
        }
        baseAnchorShelfDisplayViewModel.getClass();
        if (!list.isEmpty()) {
            baseAnchorShelfDisplayViewModel.d.setValue(baseAnchorShelfDisplayViewModel.Zk1(new C1471720oIB(list, shelfTradeData)));
        }
    }
}

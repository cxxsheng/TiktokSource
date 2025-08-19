package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel;

import X.AbstractC1472480oJP;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1463590o54;
import X.C1469280oEF;
import X.C1470070oFW;
import X.C1470080oFX;
import X.C1471590oHy;
import X.C1471600oHz;
import X.C1472240oJ1;
import X.C1472360oJD;
import X.C1473370oKq;
import X.C639570Ow4;
import X.InterfaceC1162704Zy;
import X.InterfaceC1469380oEP;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingsInfo;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model.BusinessToolType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class ShelfManagementViewModelV2 extends ViewModel {
    public final /* synthetic */ C639570Ow4 a;
    public InterfaceC1469380oEP b;
    public final Lazy c;
    public ShelfInfo d;
    public ShelfMicroAppInfo e;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData<List<C1472240oJ1>> g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Map<BusinessToolType, AbstractC1472480oJP>> i;

    public final InterfaceC1469380oEP cl1() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.b;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    public final boolean fl1() {
        int iEl1 = el1();
        Integer value = this.f.getValue();
        if (value != null && iEl1 == value.intValue()) {
            return true;
        }
        return false;
    }

    public void hl1() {
        OpenPlatformContext openPlatformContextLIZ = cl1().LIZ();
        if (openPlatformContextLIZ != null) {
            ((C1470070oFW) openPlatformContextLIZ.LIZIZ(C1470070oFW.class)).LJIIJ();
        }
    }

    public void initData() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 926));
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        OpenPlatformContext openPlatformContextLIZ = cl1().LIZ();
        if (openPlatformContextLIZ != null) {
            ((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class)).clearShelfInfoTemp();
        }
        this.a.LIZIZ();
    }

    public final int el1() {
        List<C1472240oJ1> value = this.g.getValue();
        int i = 0;
        if (value != null && (!(value instanceof Collection) || !value.isEmpty())) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if (((C1472240oJ1) it.next()).LIZIZ && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public ShelfManagementViewModelV2() {
        InterfaceC1162704Zy<C1472360oJD> interfaceC1162704ZyCl1;
        Disposable disposableLIZIZ;
        C639570Ow4 c639570Ow4 = new C639570Ow4();
        this.a = c639570Ow4;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 614));
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.b = interfaceC1469380oEP;
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1471590oHy.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableLJFF = KtExtensionKt.LJFF(observableLIZIZ, new ALambdaS914S0100000_30(this, 929));
        Intrinsics.checkNotNullParameter(disposableLJFF, "<this>");
        c639570Ow4.LIZ(disposableLJFF);
        Observable observableLIZIZ2 = RxBus.LIZJ().LIZIZ(C1471600oHz.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ2, "register(...)");
        Disposable disposableLJFF2 = KtExtensionKt.LJFF(observableLIZIZ2, new ALambdaS914S0100000_30(this, 928));
        Intrinsics.checkNotNullParameter(disposableLJFF2, "<this>");
        c639570Ow4.LIZ(disposableLJFF2);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyCl1 = c1462200o2pLIZ.cl1()) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704ZyCl1, new ALambdaS914S0100000_30(this, 924))) != null) {
            c639570Ow4.LIZ(disposableLIZIZ);
        }
    }

    public final void Yk1(AbstractC1472480oJP businessToolModel) {
        Intrinsics.checkNotNullParameter(businessToolModel, "businessToolModel");
        MutableLiveData<Map<BusinessToolType, AbstractC1472480oJP>> mutableLiveData = this.i;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<BusinessToolType, AbstractC1472480oJP> value = this.i.getValue();
        if (value == null) {
            value = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(value);
        linkedHashMap.put(businessToolModel.LIZIZ(), businessToolModel);
        mutableLiveData.setValue(linkedHashMap);
    }

    public final void Zk1(Function0<Unit> function0) {
        ArrayList arrayList;
        if (fl1()) {
            OpenPlatformContext openPlatformContextLIZ = cl1().LIZ();
            if (openPlatformContextLIZ != null) {
                ((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class)).offShelf("all_delete", function0);
                return;
            }
            return;
        }
        ShelfInfo shelfInfo = this.d;
        if (shelfInfo == null) {
            return;
        }
        List<C1472240oJ1> value = this.g.getValue();
        if (value != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                if (!((C1472240oJ1) obj).LIZIZ) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1472240oJ1) it.next()).LIZ);
            }
        } else {
            arrayList = null;
        }
        gl1(ShelfInfo.LIZ(shelfInfo, null, arrayList, false, null, null, null, 1048573), new ALambdaS914S0100000_30(function0, (Function0<Unit>) 925), AFLambdaS328S0000000_30.get$arr$(348));
    }

    public final void al1(int i, boolean z) {
        ArrayList arrayList;
        MutableLiveData<List<C1472240oJ1>> mutableLiveData = this.g;
        List<C1472240oJ1> value = mutableLiveData.getValue();
        if (value != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            int i2 = 0;
            for (Object obj : value) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1472240oJ1 c1472240oJ1LIZ = (C1472240oJ1) obj;
                if (i == i2) {
                    c1472240oJ1LIZ = C1472240oJ1.LIZ(c1472240oJ1LIZ, z);
                }
                arrayList.add(c1472240oJ1LIZ);
                i2 = i3;
            }
        } else {
            arrayList = null;
        }
        mutableLiveData.setValue(arrayList);
    }

    public final void bl1(ShelfCardInfo shelfCardInfo, int i) {
        Intrinsics.checkNotNullParameter(shelfCardInfo, "shelfCardInfo");
        C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD_SETTING_DIALOG);
        c1470080oFXLIZIZ.LJIILL();
        C1473370oKq.LIZ(c1470080oFXLIZIZ, "explain_card_setting");
        OpenPlatformContext openPlatformContextLIZ = cl1().LIZ();
        if (openPlatformContextLIZ != null) {
            ((ExplainCardSettingContextService) openPlatformContextLIZ.LIZIZ(ExplainCardSettingContextService.class)).LJIIIIZZ(new ExplainCardSettingsInfo(this.e, shelfCardInfo, null, true, true, ShelfInfo.MountType.UnsetMount.getValue(), null, null, i));
        }
    }

    public final ShelfInfo dl1(ShelfCardInfo shelfCardInfo, int i) {
        ShelfInfo shelfInfo;
        ArrayList arrayList = null;
        if (shelfCardInfo == null || (shelfInfo = this.d) == null) {
            return null;
        }
        List<ShelfCardInfo> list = shelfInfo.b;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (i2 == i) {
                    obj = shelfCardInfo;
                }
                arrayList.add(obj);
                i2 = i3;
            }
        }
        return ShelfInfo.LIZ(shelfInfo, null, arrayList, false, null, null, null, 1048573);
    }

    public static void il1(ShelfManagementViewModelV2 shelfManagementViewModelV2, List cardInfoList, Function0 function0) {
        shelfManagementViewModelV2.getClass();
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        ShelfInfo shelfInfo = shelfManagementViewModelV2.d;
        if (shelfInfo != null) {
            shelfManagementViewModelV2.gl1(ShelfInfo.LIZ(shelfInfo, null, cardInfoList, false, null, null, null, 1048573), new ALambdaS914S0100000_30((Function0) null, (Function0<Unit>) 930), new ALambdaS861S0100000_30(function0, (Function0<Unit>) 615));
        }
    }

    public final void gl1(ShelfInfo shelfInfo, Function1<? super ShelfInfo, Unit> function1, Function0<Unit> function0) {
        OpenPlatformContext openPlatformContextLIZ = cl1().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorShelfContextService.modifyShelf$default((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class), shelfInfo, false, new ALambdaS914S0100000_30(function1, (Function1<? super C1463590o54, Unit>) 927), function0, 2, null);
        }
    }
}

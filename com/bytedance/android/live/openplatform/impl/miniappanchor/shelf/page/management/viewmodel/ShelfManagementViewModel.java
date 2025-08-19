package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.viewmodel;

import X.AbstractC1472480oJP;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469280oEF;
import X.C1471600oHz;
import X.C1472360oJD;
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
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model.BusinessToolType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class ShelfManagementViewModel extends ViewModel {
    public final /* synthetic */ C639570Ow4 a;
    public InterfaceC1469380oEP b;
    public final Lazy c;
    public ShelfInfo d;
    public ShelfMicroAppInfo e;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData<List<ShelfCardInfo>> g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean[]> j;
    public final MutableLiveData<Map<BusinessToolType, AbstractC1472480oJP>> k;

    public void cl1(ShelfInfo shelfInfo) {
    }

    public final InterfaceC1469380oEP al1() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.b;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    public final int bl1() {
        Boolean[] value = this.j.getValue();
        if (value == null) {
            return 0;
        }
        int i = 0;
        for (Boolean bool : value) {
            if (bool.booleanValue()) {
                i++;
            }
        }
        return i;
    }

    public final boolean dl1() {
        int iBl1 = bl1();
        Integer value = this.f.getValue();
        if (value != null && iBl1 == value.intValue()) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        OpenPlatformContext openPlatformContextLIZ = al1().LIZ();
        if (openPlatformContextLIZ != null) {
            ((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class)).clearShelfInfoTemp();
        }
        this.a.LIZIZ();
    }

    public ShelfManagementViewModel() {
        InterfaceC1162704Zy<C1472360oJD> interfaceC1162704ZyCl1;
        Disposable disposableLIZIZ;
        C639570Ow4 c639570Ow4 = new C639570Ow4();
        this.a = c639570Ow4;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 613));
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.b = interfaceC1469380oEP;
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1471600oHz.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        Disposable disposableLJFF = KtExtensionKt.LJFF(observableLIZIZ, new ALambdaS914S0100000_30(this, 922));
        Intrinsics.checkNotNullParameter(disposableLJFF, "<this>");
        c639570Ow4.LIZ(disposableLJFF);
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyCl1 = c1462200o2pLIZ.cl1()) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704ZyCl1, new ALambdaS914S0100000_30(this, 923))) != null) {
            c639570Ow4.LIZ(disposableLIZIZ);
        }
    }

    public final void Yk1(AbstractC1472480oJP businessToolModel) {
        Intrinsics.checkNotNullParameter(businessToolModel, "businessToolModel");
        MutableLiveData<Map<BusinessToolType, AbstractC1472480oJP>> mutableLiveData = this.k;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<BusinessToolType, AbstractC1472480oJP> value = this.k.getValue();
        if (value == null) {
            value = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(value);
        linkedHashMap.put(businessToolModel.LIZIZ(), businessToolModel);
        mutableLiveData.setValue(linkedHashMap);
    }

    public void fl1(List<ShelfCardInfo> cardInfoList, Function0<Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        ShelfInfo shelfInfo = this.d;
        if (shelfInfo != null) {
            el1(ShelfInfo.LIZ(shelfInfo, null, cardInfoList, false, null, null, null, 1048573), onSuccess);
        }
    }

    public final void Zk1(int i, boolean z) {
        Boolean[] value;
        if (i >= 0 && (value = this.j.getValue()) != null && i < value.length) {
            MutableLiveData<Boolean[]> mutableLiveData = this.j;
            Boolean[] value2 = mutableLiveData.getValue();
            if (value2 != null) {
                value2[i] = Boolean.valueOf(z);
            } else {
                value2 = null;
            }
            mutableLiveData.setValue(value2);
        }
    }

    public void el1(ShelfInfo shelfInfo, Function0<Unit> function0) {
        int iValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        this.d = shelfInfo;
        this.e = shelfInfo.a;
        this.g.setValue(shelfInfo.b);
        MutableLiveData<Integer> mutableLiveData = this.f;
        List<ShelfCardInfo> list = shelfInfo.b;
        if (list != null) {
            iValueOf = Integer.valueOf(list.size());
        } else {
            iValueOf = 0;
        }
        mutableLiveData.setValue(iValueOf);
        MutableLiveData<Boolean[]> mutableLiveData2 = this.j;
        Integer value = this.f.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        Boolean[] boolArr = new Boolean[iIntValue];
        for (int i = 0; i < iIntValue; i++) {
            boolArr[i] = Boolean.FALSE;
        }
        mutableLiveData2.setValue(boolArr);
        if (function0 != null) {
            function0.invoke();
        }
    }
}

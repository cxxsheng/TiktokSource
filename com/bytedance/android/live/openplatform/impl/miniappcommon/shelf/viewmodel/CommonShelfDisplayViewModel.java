package com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.viewmodel;

import X.AbstractC1461890o2K;
import X.C13388055r;
import X.C1461940o2P;
import X.C639570Ow4;
import X.InterfaceC1162704Zy;
import X.InterfaceC1471580oHx;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class CommonShelfDisplayViewModel<T extends InterfaceC1471580oHx> extends ViewModel {
    public final /* synthetic */ C639570Ow4 a = new C639570Ow4();
    public final MutableLiveData<ShelfMicroAppInfo> b = new MutableLiveData<>();
    public final MutableLiveData<List<ShelfCardInfo>> c = new MutableLiveData<>();
    public final MutableLiveData<List<Object>> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();

    public final void Yk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.LIZ(disposable);
    }

    public abstract String al1();

    public abstract void cl1();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.LIZIZ();
    }

    public void initData() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        Disposable disposableLIZIZ;
        AbstractC1461890o2K.d.getClass();
        AbstractC1461890o2K abstractC1461890o2KLIZ = C1461940o2P.LIZ();
        if (abstractC1461890o2KLIZ != null && (interfaceC1162704ZyZk1 = abstractC1461890o2KLIZ.Zk1()) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30((CommonShelfDisplayViewModel) this, 960))) != null) {
            Yk1(disposableLIZIZ);
        }
    }

    public void bl1(ShelfInfo shelfInfo) {
        List<ShelfCardInfo> list;
        MutableLiveData<List<ShelfCardInfo>> mutableLiveData = this.c;
        if (shelfInfo != null) {
            list = shelfInfo.b;
        } else {
            list = null;
        }
        mutableLiveData.setValue(list);
    }

    public List<Object> Zk1(T source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            arrayList.add(new C13388055r(al1()));
        }
        return arrayList;
    }
}

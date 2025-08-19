package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.state.StateContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698380RKv implements InterfaceC1391250mCO {
    public final MutableLiveData<List<C1391680mD5>> LIZ;
    public final MutableLiveData LIZIZ;
    public final StateContainer<C701020RUz> LIZJ;
    public final LifecycleOwner LIZLLL;

    @Override // X.InterfaceC1391250mCO
    public final MutableLiveData LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1391250mCO
    public final MutableLiveData LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1391250mCO
    public final StateContainer<C701020RUz> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1391250mCO
    public final LifecycleOwner getLifecycleOwner() {
        return this.LIZLLL;
    }

    public C698380RKv(MutableLiveData _data, MutableLiveData _globalUIState, StateContainer _uiChangeEvent, LogicComponent _lifecycleOwner) {
        Intrinsics.checkNotNullParameter(_data, "_data");
        Intrinsics.checkNotNullParameter(_globalUIState, "_globalUIState");
        Intrinsics.checkNotNullParameter(_uiChangeEvent, "_uiChangeEvent");
        Intrinsics.checkNotNullParameter(_lifecycleOwner, "_lifecycleOwner");
        this.LIZ = _data;
        this.LIZIZ = _globalUIState;
        this.LIZJ = _uiChangeEvent;
        this.LIZLLL = _lifecycleOwner;
    }
}

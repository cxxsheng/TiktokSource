package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686310QpG extends LogicComponent<InterfaceC686420QpR> implements InterfaceC680210QfQ, InterfaceC686420QpR {
    public final ObjectContainer a;
    public final C686310QpG b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C686310QpG(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        new MutableLiveData();
        new MutableLiveData();
        this.b = this;
    }
}

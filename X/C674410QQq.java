package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674410QQq extends LogicComponent<InterfaceC673960QOx> implements InterfaceC673960QOx, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        CreationGlobalConfig.LIZLLL();
    }

    public C674410QQq(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }
}

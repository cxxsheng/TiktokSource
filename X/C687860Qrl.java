package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qrl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687860Qrl extends LogicComponent<InterfaceC686360QpL> implements InterfaceC686360QpL, InterfaceC680210QfQ {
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
        if (RecordMicrophoneOpt.LIZ() && this.a.LIZLLL(InterfaceC690560Qw7.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC690560Qw7.class, new ALambdaS900S0100000_16(this, 234));
        }
    }

    public C687860Qrl(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }
}

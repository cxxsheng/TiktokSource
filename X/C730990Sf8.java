package X;

import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.clientai.ClientAiPredictResult;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730990Sf8 implements C0S9R, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final Lazy b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0S9R
    public final void T6() {
        InterfaceC731000Sf9 interfaceC731000Sf9 = (InterfaceC731000Sf9) this.b.getValue();
        if (interfaceC731000Sf9 != null) {
            interfaceC731000Sf9.T6();
        }
    }

    @Override // X.C0S9R
    public final void le() {
        InterfaceC731000Sf9 interfaceC731000Sf9 = (InterfaceC731000Sf9) this.b.getValue();
        if (interfaceC731000Sf9 != null) {
            interfaceC731000Sf9.le();
        }
    }

    public C730990Sf8(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = GamoraAlsExtKt.LIZIZ(this, InterfaceC731000Sf9.class);
    }

    @Override // X.C0S9R
    public final void Ad(ClientAiPredictResult toolsClientAiPredictResult) {
        Intrinsics.checkNotNullParameter(toolsClientAiPredictResult, "toolsClientAiPredictResult");
        InterfaceC731000Sf9 interfaceC731000Sf9 = (InterfaceC731000Sf9) this.b.getValue();
        if (interfaceC731000Sf9 != null) {
            interfaceC731000Sf9.Ad(toolsClientAiPredictResult);
        }
    }

    @Override // X.C0S9R
    public final void Ha(ClientAiPredictResult toolsClientAiPredictResult) {
        Intrinsics.checkNotNullParameter(toolsClientAiPredictResult, "toolsClientAiPredictResult");
        InterfaceC731000Sf9 interfaceC731000Sf9 = (InterfaceC731000Sf9) this.b.getValue();
        if (interfaceC731000Sf9 != null) {
            interfaceC731000Sf9.Ha(toolsClientAiPredictResult);
        }
    }
}

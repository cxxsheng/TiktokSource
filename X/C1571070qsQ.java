package X;

import Y.ACallableS61S0300000_31;
import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571070qsQ implements InterfaceC1561190qcU {
    public final /* synthetic */ LynxResCallback LIZ;

    @Override // X.InterfaceC1561190qcU
    public final void LIZ(String str) {
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1561190qcU
    public final void LJ() {
    }

    @Override // X.InterfaceC1561190qcU
    public final void onFailGetResultFromGecko(String str) {
    }

    @Override // X.InterfaceC1561190qcU
    public final void onStartGetResultFromGecko() {
    }

    @Override // X.InterfaceC1561190qcU
    public final void onSuccessGetResultFromGecko() {
    }

    public C1571070qsQ(LynxResCallback lynxResCallback) {
        this.LIZ = lynxResCallback;
    }

    @Override // X.InterfaceC1561190qcU
    public final void LJFF(C1561200qcV result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LynxResResponse lynxResResponse = new LynxResResponse();
        if (result.LIZ()) {
            C1561230qcY.LIZ(new ACallableS61S0300000_31(this, result, lynxResResponse, 5));
            return;
        }
        LynxResCallback lynxResCallback = this.LIZ;
        if (lynxResCallback == null) {
            return;
        }
        lynxResCallback.onFailed(lynxResResponse);
    }
}

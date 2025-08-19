package X;

import Y.ACallableS125S0200000_31;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561210qcW implements InterfaceC1561190qcU {
    public final /* synthetic */ LynxResourceCallback LIZ;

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

    public C1561210qcW(LynxResourceCallback lynxResourceCallback) {
        this.LIZ = lynxResourceCallback;
    }

    @Override // X.InterfaceC1561190qcU
    public final void LJFF(C1561200qcV result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ()) {
            C1561230qcY.LIZ(new ACallableS125S0200000_31(this, result, 22));
            return;
        }
        LynxResourceCallback lynxResourceCallback = this.LIZ;
        LynxResourceResponse lynxResourceResponseFailed = LynxResourceResponse.failed(-1, result.LJ);
        if (lynxResourceResponseFailed != null) {
            lynxResourceCallback.onResponse(lynxResourceResponseFailed);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.lynx.tasm.provider.LynxResourceResponse<kotlin.ByteArray>");
    }
}

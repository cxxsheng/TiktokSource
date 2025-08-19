package X;

import com.bytedance.scalpel.protos.PerfDataRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274920jAl implements InterfaceC1274990jAs {
    public final InterfaceC1273300j89 LIZ;
    public final byte[] LIZIZ;

    @Override // X.InterfaceC1274990jAs
    public final C1273200j7z getRequestData() {
        C1273200j7z c1273200j7z = new C1273200j7z();
        c1273200j7z.LIZ = this.LIZIZ;
        return c1273200j7z;
    }

    @Override // X.InterfaceC1274990jAs
    public final void onError(String str) {
        InterfaceC1273300j89 interfaceC1273300j89 = this.LIZ;
        if (interfaceC1273300j89 != null) {
            interfaceC1273300j89.onError(str);
        }
    }

    @Override // X.InterfaceC1274990jAs
    public final void LIZ(C1273200j7z response) {
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC1273300j89 interfaceC1273300j89 = this.LIZ;
        if (interfaceC1273300j89 != null) {
            interfaceC1273300j89.LIZ(response);
        }
    }

    public C1274920jAl(PerfDataRequest perfDataRequest, InterfaceC1273300j89 interfaceC1273300j89) {
        Intrinsics.checkNotNullParameter(perfDataRequest, "perfDataRequest");
        this.LIZ = interfaceC1273300j89;
        byte[] bArrEncode = perfDataRequest.encode();
        Intrinsics.checkNotNullExpressionValue(bArrEncode, "perfDataRequest.encode()");
        this.LIZIZ = bArrEncode;
    }
}

package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18419073e implements InterfaceC18421073g, C07VH {
    public final InterfaceC18421073g a;

    @Override // X.InterfaceC18421073g
    public final void LIZ(StackTraceElement[] traceElements) {
        Intrinsics.checkNotNullParameter(traceElements, "traceElements");
        this.a.LIZ(traceElements);
    }

    @Override // X.InterfaceC18421073g
    public final String LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC18421073g
    public final String LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC18421073g
    public final void LIZLLL(String tag, Map<String, ?> data) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.LIZLLL(tag, data);
    }

    @Override // X.InterfaceC18421073g
    public final void d(String tag, String dataString) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        this.a.d(tag, dataString);
    }

    @Override // X.InterfaceC18421073g
    public final void e(String tag, String dataString) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        this.a.e(tag, dataString);
    }

    @Override // X.InterfaceC18421073g
    public final void i(String tag, String dataString) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataString, "dataString");
        this.a.i(tag, dataString);
    }

    @Override // X.InterfaceC18421073g
    public final void logV3(String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.a.logV3("feed_enter_room", map);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C18419073e(InterfaceC18421073g liveTraceService) {
        Intrinsics.checkNotNullParameter(liveTraceService, "liveTraceService");
        this.a = liveTraceService;
    }
}

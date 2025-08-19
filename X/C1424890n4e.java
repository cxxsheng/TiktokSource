package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424890n4e {
    public final List<InterfaceC1424930n4i> LIZ;
    public final int LIZIZ;
    public final C1424910n4g LIZJ;

    public final C1424900n4f LIZ(C1424910n4g request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.LIZIZ >= this.LIZ.size()) {
            return new C1424900n4f(request);
        }
        return this.LIZ.get(this.LIZIZ).LIZ(new C1424890n4e(this.LIZ, this.LIZIZ + 1, request));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1424890n4e(List<? extends InterfaceC1424930n4i> interceptors, int i, C1424910n4g pluginInfo) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(pluginInfo, "pluginInfo");
        this.LIZ = interceptors;
        this.LIZIZ = i;
        this.LIZJ = pluginInfo;
    }
}

package X;

import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21510218zx {
    public final Map<String, Class<? extends InterfaceC1519340pWz>> LIZ;
    public final MannorContextProviderFactory LIZIZ;
    public final InterfaceC1519330pWy LIZJ;
    public final List<Object> LIZLLL;

    public C21510218zx(Map<String, Class<? extends InterfaceC1519340pWz>> bridges, MannorContextProviderFactory bridgeContextData, InterfaceC1519330pWy interfaceC1519330pWy) {
        Intrinsics.checkNotNullParameter(bridges, "bridges");
        Intrinsics.checkNotNullParameter(bridgeContextData, "bridgeContextData");
        this.LIZ = bridges;
        this.LIZIZ = bridgeContextData;
        this.LIZJ = interfaceC1519330pWy;
        this.LIZLLL = new ArrayList();
    }
}

package X;

import com.ss.android.ugc.aweme.ad.feed.localpromote.RealApi;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0EcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372500EcH {
    public final RealApi LIZ;
    public final MutableStateFlow<C0EYE> LIZIZ;
    public CoroutineScope LIZJ;

    public static CoroutineScope LIZ() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C372520EcJ(CoroutineExceptionHandler.Key)));
    }

    public C372500EcH() {
        RealApi realApi;
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null) {
            realApi = (RealApi) interfaceC1572150quALIZ.LIZ(RealApi.class);
        } else {
            realApi = null;
        }
        this.LIZ = realApi;
        this.LIZIZ = StateFlowKt.MutableStateFlow(new C0EYE() { // from class: X.0EYG
            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof C0EYG);
            }

            public final int hashCode() {
                return -639716563;
            }

            public final String toString() {
                return "Init";
            }
        });
        this.LIZJ = LIZ();
    }
}

package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0eeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101130eeS {
    public final String LIZ;
    public final AbstractC1387470m6I LIZIZ;
    public boolean LIZJ;
    public final CoroutineScope LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1101130eeS) {
            return CheckNpe.checkEqual(((C1101130eeS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoriesDataServiceImpl$ServiceStatus:%s,%s", LIZ());
    }

    public C1101130eeS(String scene, AbstractC1387470m6I dataOfferManager) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(dataOfferManager, "dataOfferManager");
        this.LIZ = scene;
        this.LIZIZ = dataOfferManager;
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
    }
}

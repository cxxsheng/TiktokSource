package X;

import com.bytedance.keva.Keva;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7B, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R7B {
    public final C0R74 LIZ;
    public final C0R74 LIZIZ;
    public final C0R77 LIZJ;
    public final Map<String, String> LIZLLL;
    public final Keva LJ;

    public C0R7B(C718970S2a oldIntensityStore, C0R74 newIntensityStore, C0R77 filterStore) {
        Intrinsics.checkNotNullParameter(oldIntensityStore, "oldIntensityStore");
        Intrinsics.checkNotNullParameter(newIntensityStore, "newIntensityStore");
        Intrinsics.checkNotNullParameter(filterStore, "filterStore");
        this.LIZ = oldIntensityStore;
        this.LIZIZ = newIntensityStore;
        this.LIZJ = filterStore;
        this.LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("filtercomposer", "colorfilternew"), TuplesKt.to("filtercomposerexperiment", "colorfilterexperiment"));
        this.LJ = Keva.getRepo("Filter_Data_Migration");
    }
}

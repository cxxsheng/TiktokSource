package X;

import com.bytedance.android.livesdk.dslservice.util.DSLMonitor;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323651Fqi extends DSLMonitor {
    public static final C2323651Fqi LIZLLL = new C2323651Fqi();
    public static final String LJ = "Live_LynxAir";
    public static boolean LJFF = true;
    public static boolean LJI = true;
    public static final String LJII = "ttlive_dsl_load_component_lynx_air_cost";

    @Override // com.bytedance.android.livesdk.dslservice.util.DSLMonitor
    public final String LIZJ() {
        return LJ;
    }

    public final void LJIIIIZZ(long j, String id, String loadType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        HashMap mapLIZIZ = DSLMonitor.LIZIZ(j, id, "LynxAir", loadType, LJFF);
        LJFF = false;
        LJII(this.LIZ, mapLIZIZ);
    }
}

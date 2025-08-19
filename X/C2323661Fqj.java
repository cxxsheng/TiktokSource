package X;

import com.bytedance.android.livesdk.dslservice.util.DSLMonitor;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323661Fqj extends DSLMonitor {
    public static final C2323661Fqj LIZLLL = new C2323661Fqj();
    public static final String LJ = "Live_Slice";
    public static boolean LJFF = true;

    @Override // com.bytedance.android.livesdk.dslservice.util.DSLMonitor
    public final String LIZJ() {
        return LJ;
    }

    public final void LJIIIIZZ(long j, String id, String loadType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        HashMap mapLIZIZ = DSLMonitor.LIZIZ(j, id, "Slice", loadType, LJFF);
        LJFF = false;
        LJII(this.LIZ, mapLIZIZ);
    }
}

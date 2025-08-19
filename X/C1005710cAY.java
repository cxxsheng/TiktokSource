package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005710cAY implements InterfaceC1005830cAk {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // X.InterfaceC1005830cAk
    public final boolean LIZ(int i) {
        return i == 1;
    }

    @Override // X.InterfaceC1005830cAk
    public final void LIZIZ(int i, NearbySyncData syncData, String str, Map map) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
    }

    @Override // X.InterfaceC1005830cAk
    public final void LIZJ(int i, int i2, NearbySyncData syncData, String str) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        HashMap mapLIZ = C1005620cAP.LIZ(null, syncData, str, Integer.valueOf(i2));
        if (i == 3) {
            mapLIZ.put("sync_init_duration", String.valueOf(System.currentTimeMillis() - syncData.getSyncInitTime()));
            C1005620cAP.LIZLLL(0, 0, "not_register", mapLIZ);
        }
    }
}

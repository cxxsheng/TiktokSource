package X;

import com.bytedance.android.live.recharge.deal.Entrance;
import com.bytedance.android.live.recharge.deal.FetchFrom;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17i1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21144217i1 {
    public final long LIZ;
    public final Entrance LIZIZ;
    public final FetchFrom LIZJ;
    public final Map<String, String> LIZLLL;
    public final Map<String, Object> LJ;

    public C21144217i1(long j, Entrance entrance, FetchFrom fetchFrom) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(fetchFrom, "fetchFrom");
        this.LIZ = j;
        this.LIZIZ = entrance;
        this.LIZJ = fetchFrom;
        this.LIZLLL = new HashMap();
        this.LJ = new HashMap();
    }
}

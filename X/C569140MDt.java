package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.event.monitor.C2CacheAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569140MDt implements InterfaceC534800KrT {
    public final long LIZ;
    public final C2CacheAction LIZIZ;
    public final long LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final String LJI;

    public C569140MDt(long j, C2CacheAction action, Boolean bool, Boolean bool2, Boolean bool3, String str, int i) {
        long jCurrentTimeMillis;
        if ((i & 4) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        bool = (i & 8) != 0 ? null : bool;
        bool2 = (i & 16) != 0 ? null : bool2;
        bool3 = (i & 32) != 0 ? null : bool3;
        str = (i & 64) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = j;
        this.LIZIZ = action;
        this.LIZJ = jCurrentTimeMillis;
        this.LIZLLL = bool;
        this.LJ = bool2;
        this.LJFF = bool3;
        this.LJI = str;
    }
}

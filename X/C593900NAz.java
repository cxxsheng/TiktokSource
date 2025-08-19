package X;

import com.bytedance.android.ec.hybrid.card.impl.ECLynxLoadType;
import com.bytedance.lynx.hybrid.param.LoadSession;

/* renamed from: X.0NAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593900NAz {
    public final long LIZ;
    public int LIZIZ;
    public final LoadSession LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public ECLynxLoadType LJFF;
    public int LJI;

    public C593900NAz() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = jCurrentTimeMillis;
        this.LIZIZ = -1;
        LoadSession loadSession = new LoadSession();
        loadSession.setContainerInitTime(Long.valueOf(jCurrentTimeMillis));
        this.LIZJ = loadSession;
        this.LJI = -1;
    }
}

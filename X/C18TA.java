package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18TA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TA {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;

    public C18TA() {
        this(0);
    }

    public /* synthetic */ C18TA(int i) {
        this(0, 0L, 0L, 0L, GeckoXAdapter.INVALID_BUCKET_ID, false, false);
    }

    public C18TA(int i, long j, long j2, long j3, String awemeId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = i;
    }
}

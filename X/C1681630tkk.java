package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tkk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1681630tkk {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public C1681630tkk() {
        this(false, 7);
    }

    public long LIZIZ() {
        return 2000L;
    }

    public boolean LIZJ(long j, long j2) {
        return j - j2 <= 0;
    }

    public boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ;
    }

    public boolean LIZLLL(long j, long j2) {
        if (j >= this.LIZIZ && j2 >= this.LIZJ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1681630tkk(boolean z, int i) {
        long j;
        long j2;
        boolean z2 = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            j = 180000;
        } else {
            j = 0;
        }
        if ((i & 4) != 0) {
            j2 = 1000;
        } else {
            j2 = 0;
        }
        this(z2, j, j2);
    }

    public String LJ(long j, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上次看到 ");
        sb.append(C792870Uwk.LIZ.LIZ((int) (j / 1000), false));
        return StringBuilderCache.release(sb);
    }

    public C1681630tkk(boolean z, long j, long j2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}

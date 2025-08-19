package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0c8J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004320c8J {
    public final int LIZ;
    public final String LIZIZ = null;
    public final String LIZJ = null;
    public final Aweme LIZLLL;
    public String LJ;
    public boolean LJFF;
    public boolean LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state:");
        sb.append(this.LIZ);
        sb.append("  materialId:");
        sb.append(this.LIZIZ);
        sb.append(" videoPath:");
        sb.append(this.LIZJ);
        sb.append(" isLandingToNearby:");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C1004320c8J(int i, Aweme aweme) {
        this.LIZ = i;
        this.LIZLLL = aweme;
    }
}

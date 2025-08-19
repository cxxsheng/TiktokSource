package X;

import com.ss.android.ugc.aweme.familiar.story.exp.StoryFlowRefreshInterval;
import kotlin.Lazy;

/* renamed from: X.03kJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C972003kJ {
    public static final C972003kJ LIZJ = new C972003kJ();
    public long LIZ;
    public final long LIZIZ;

    public C972003kJ() {
        Lazy lazy = StoryFlowRefreshInterval.LIZ;
        this.LIZIZ = ((Number) StoryFlowRefreshInterval.LIZ.getValue()).longValue();
    }

    public final boolean LIZ() {
        if (System.currentTimeMillis() - this.LIZ > this.LIZIZ) {
            return true;
        }
        return false;
    }
}

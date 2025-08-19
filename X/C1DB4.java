package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1DB4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DB4 {
    public boolean LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public Aweme LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;
    public boolean LJII;
    public C1778170wGS LJIIIIZZ;
    public boolean LJIIIZ;
    public Function0<Unit> LJIIJ;
    public Map<String, Integer> LJIIJJI;

    public final String toString() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{needCloseFriends:");
        sb.append(this.LIZ);
        sb.append(", hidePrivate:");
        sb.append(this.LIZIZ);
        sb.append(", mateNotShareUserCount:");
        sb.append(this.LIZJ);
        sb.append("}, isMoment:");
        sb.append(this.LJII);
        sb.append(", isMomentPublishScene:");
        C1778170wGS c1778170wGS = this.LJIIIIZZ;
        if (c1778170wGS != null) {
            boolValueOf = Boolean.valueOf(c1778170wGS.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        return StringBuilderCache.release(sb);
    }
}

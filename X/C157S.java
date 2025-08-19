package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.Set;

/* renamed from: X.157S, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C157S {
    public int LIZ;
    public int LIZIZ;
    public final ConcurrentHashSet LIZJ;
    public final ConcurrentHashSet LIZLLL;
    public final ConcurrentHashSet LJ;
    public final ConcurrentHashSet LJFF;
    public final ConcurrentHashSet LJI;
    public C205105157k LJII;
    public int LJIIIIZZ;
    public C968820bD3 LJIIIZ;

    public final ConcurrentHashSet LIZ() {
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        concurrentHashSet.addAll(this.LIZLLL);
        return concurrentHashSet;
    }

    public final ConcurrentHashSet LIZIZ() {
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        concurrentHashSet.addAll(this.LJFF);
        return concurrentHashSet;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeConfig{showType=");
        sb.append(this.LIZ);
        sb.append(", interactiveShowType=");
        sb.append(this.LIZIZ);
        sb.append(", originFamiliarTabAwemeIds=");
        sb.append(this.LIZJ);
        sb.append(", unusedFamiliarTabAwemeIds=");
        sb.append(this.LIZLLL);
        sb.append(", originNewMomentFamiliarTabAwemeIds=");
        sb.append(this.LJ);
        sb.append(", unusedNewMomentFamiliarTabAwemeIds=");
        sb.append(this.LJFF);
        sb.append(", unusedFamiliarNewFriendIds=");
        sb.append(this.LJI);
        sb.append(", tabInfoStruct=");
        sb.append(this.LJII);
        sb.append(", friendApplyCount=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        this.LJFF.remove(str);
    }

    public C157S(int i, C205105157k c205105157k, C968820bD3 c968820bD3) {
        ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        this.LIZJ = concurrentHashSet;
        ConcurrentHashSet concurrentHashSet2 = new ConcurrentHashSet();
        this.LIZLLL = concurrentHashSet2;
        ConcurrentHashSet concurrentHashSet3 = new ConcurrentHashSet();
        this.LJ = concurrentHashSet3;
        ConcurrentHashSet concurrentHashSet4 = new ConcurrentHashSet();
        this.LJFF = concurrentHashSet4;
        ConcurrentHashSet concurrentHashSet5 = new ConcurrentHashSet();
        this.LJI = concurrentHashSet5;
        this.LJIIIIZZ = 0;
        this.LIZ = i;
        this.LJII = c205105157k;
        this.LJIIIZ = c968820bD3;
        if (c205105157k != null) {
            Set<String> setLIZ = c205105157k.LIZ();
            if (setLIZ != null) {
                concurrentHashSet.addAll(setLIZ);
                concurrentHashSet2.addAll(setLIZ);
            }
            Set<String> setLJIIJ = c205105157k.LJIIJ();
            concurrentHashSet3.addAll(setLJIIJ);
            concurrentHashSet4.addAll(setLJIIJ);
            Set<String> setLJIIIZ = c205105157k.LJIIIZ();
            if (setLJIIIZ != null) {
                concurrentHashSet5.addAll(setLJIIIZ);
            }
        }
    }
}

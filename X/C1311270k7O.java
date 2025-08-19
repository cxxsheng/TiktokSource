package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k7O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311270k7O {
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public final HashMap<String, C1311280k7P> LJIIJ;
    public int LJIIJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene: ");
        sb.append(this.LIZIZ);
        sb.append(" subScene: ");
        sb.append(this.LIZJ);
        sb.append("startTime: ");
        sb.append(this.LIZLLL);
        sb.append("endTime: ");
        sb.append(this.LJ);
        sb.append("status: ");
        sb.append(this.LJFF);
        sb.append("errorType: ");
        sb.append(this.LJI);
        sb.append("errorInfo: ");
        sb.append(this.LJII);
        sb.append("triggerType: ");
        sb.append(this.LJIIJJI);
        sb.append("cancelTYpe: ");
        sb.append(this.LJIIIIZZ);
        sb.append("cancelMsg: ");
        sb.append(this.LJIIIZ);
        return StringBuilderCache.release(sb);
    }

    public C1311270k7O(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJFF = -1;
        this.LJII = "";
        this.LJIIIIZZ = 10000;
        this.LJIIIZ = "";
        new HashMap();
        this.LJIIJ = new HashMap<>();
        this.LJIIJJI = -1;
    }
}

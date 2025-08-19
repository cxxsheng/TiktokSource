package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.protos.BinderInfo;
import com.bytedance.scalpel.protos.GCRecord;
import com.bytedance.scalpel.protos.IoInfo;
import com.bytedance.scalpel.protos.LockInfo;
import java.util.ArrayList;

/* renamed from: X.0jAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274830jAc {
    public String LJIIIZ;
    public boolean LJIIJ;
    public ArrayList<long[]> LIZ = new ArrayList<>();
    public final ArrayList<BinderInfo> LIZIZ = new ArrayList<>();
    public final ArrayList<GCRecord> LIZJ = new ArrayList<>();
    public final ArrayList<LockInfo> LIZLLL = new ArrayList<>();
    public final ArrayList<IoInfo> LJ = new ArrayList<>();
    public long LJFF = 0;
    public long LJI = 0;
    public long LJII = 0;
    public long LJIIIIZZ = 0;
    public final ArrayList<Long> LJIIJJI = new ArrayList<>();
    public final ArrayList<Long> LJIIL = new ArrayList<>();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigJankInfo{stacks=");
        sb.append(this.LIZ.size());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        if (this.LIZ.size() > 50) {
            this.LIZ = new ArrayList<>();
        } else {
            this.LIZ.clear();
        }
        this.LIZIZ.clear();
        this.LIZJ.clear();
        this.LIZLLL.clear();
        this.LJ.clear();
        this.LJIIJJI.clear();
        this.LJIIL.clear();
    }
}

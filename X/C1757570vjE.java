package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0vjE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757570vjE {
    public final int LIZ;
    public List<C13LZ> LIZIZ;
    public List<C13LZ> LIZJ;
    public Boolean LIZLLL = Boolean.FALSE;
    public int LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DegradeExecutor{flag=");
        sb.append(this.LIZ);
        sb.append(", itemList=");
        sb.append(this.LIZIZ);
        sb.append(", withConditionItemList=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        if (this.LIZLLL.booleanValue() && !((ArrayList) this.LIZJ).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                C13LZ c13lz = (C13LZ) it.next();
                Object objLIZ = c13lz.LIZ();
                if (objLIZ != null) {
                    DegradeManager.LIZLLL().LIZ(c13lz.LIZ, this.LIZ, objLIZ, true);
                } else {
                    DegradeManager.LIZLLL().LIZ(c13lz.LIZ, this.LIZ, Boolean.FALSE, false);
                }
            }
        }
    }

    public final void LIZ(boolean z) {
        Object obj;
        if (this.LIZIZ == null || this.LIZLLL.equals(Boolean.valueOf(z))) {
            return;
        }
        if (!((ArrayList) this.LIZIZ).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (it.hasNext()) {
                C13LZ c13lz = (C13LZ) it.next();
                if (!z) {
                    c13lz.getClass();
                }
                DegradeManager degradeManagerLIZLLL = DegradeManager.LIZLLL();
                int i = c13lz.LIZ;
                int i2 = this.LIZ;
                if (z) {
                    obj = c13lz.LIZJ;
                } else {
                    obj = Boolean.FALSE;
                }
                degradeManagerLIZLLL.LIZ(i, i2, obj, z);
            }
        }
        if (!((ArrayList) this.LIZJ).isEmpty()) {
            Iterator it2 = ((ArrayList) this.LIZJ).iterator();
            while (it2.hasNext()) {
                C13LZ c13lz2 = (C13LZ) it2.next();
                if (z) {
                    Object objLIZ = c13lz2.LIZ();
                    if (objLIZ != null) {
                        DegradeManager.LIZLLL().LIZ(c13lz2.LIZ, this.LIZ, objLIZ, z);
                    }
                } else {
                    DegradeManager.LIZLLL().LIZ(c13lz2.LIZ, this.LIZ, Boolean.FALSE, false);
                }
            }
            if (this.LJ > 0) {
                if (z) {
                    C1757560vjD.LIZ().LIZIZ(this);
                } else {
                    C1757560vjD.LIZ().LIZJ(this);
                }
            }
        }
        this.LIZLLL = Boolean.valueOf(z);
    }

    public C1757570vjE(int i, C822350W7q c822350W7q) {
        List<C13LZ> list;
        this.LJ = 0;
        this.LIZ = i;
        if (c822350W7q != null && (list = c822350W7q.LIZJ) != null && !list.isEmpty()) {
            this.LIZIZ = new ArrayList();
            this.LIZJ = new ArrayList();
            for (C13LZ c13lz : list) {
                if (c13lz.LIZLLL) {
                    ((ArrayList) this.LIZJ).add(c13lz);
                    this.LJ = c13lz.LJ | this.LJ;
                } else {
                    ((ArrayList) this.LIZIZ).add(c13lz);
                }
            }
        }
    }
}

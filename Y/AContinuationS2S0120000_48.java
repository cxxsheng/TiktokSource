package Y;

import X.C1332540kfh;
import X.C2262271DZu;
import X.C2262291DZw;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;

/* loaded from: classes44.dex */
public class AContinuationS2S0120000_48 implements Continuation {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS2S0120000_48 aContinuationS2S0120000_48, Task task) {
        C1332540kfh c1332540kfh;
        C2262271DZu c2262271DZu = (C2262271DZu) aContinuationS2S0120000_48.l0;
        boolean z = aContinuationS2S0120000_48.z1;
        boolean z2 = aContinuationS2S0120000_48.z2;
        int i = C2262271DZu.v1;
        if (ViewUtils.LJII(c2262271DZu.getView()) && (c1332540kfh = c2262271DZu.p1) != null) {
            c1332540kfh.LIZ(z, z2);
            return null;
        }
        return null;
    }

    public static final Object then$1(AContinuationS2S0120000_48 aContinuationS2S0120000_48, Task task) {
        C1332540kfh c1332540kfh;
        C2262291DZw c2262291DZw = (C2262291DZw) aContinuationS2S0120000_48.l0;
        boolean z = aContinuationS2S0120000_48.z1;
        boolean z2 = aContinuationS2S0120000_48.z2;
        int i = C2262291DZw.U;
        if (ViewUtils.LJII(c2262291DZw.getView()) && (c1332540kfh = c2262291DZw.P) != null) {
            c1332540kfh.LIZ(z, z2);
            return null;
        }
        return null;
    }

    public AContinuationS2S0120000_48(Object obj, boolean z, boolean z2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
        this.z2 = z2;
    }
}

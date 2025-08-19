package X;

import com.ss.android.ugc.aweme.search.module.OperationType;
import java.util.List;

/* renamed from: X.0hQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207920hQh {
    public final List<OperationType> LIZ;
    public final List<OperationType> LIZIZ;
    public final boolean LIZJ;

    public C1207920hQh() {
        this(null, null, 7);
    }

    public C1207920hQh(List list, List list2, int i) {
        boolean z;
        list = (i & 1) != 0 ? null : list;
        list2 = (i & 2) != 0 ? null : list2;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = z;
    }
}

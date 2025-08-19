package X;

import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1BB3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BB3 {
    public C15CC LIZ;
    public C15CB LIZJ;
    public C2018607oj LIZIZ = new C2018607oj(null);
    public EntranceTag LIZLLL = EntranceTag.TAG_HOMEPAGE_SQUARE;

    public C1BB3() {
        int i = 0;
        this.LIZ = new C15CC(i);
        this.LIZJ = new C15CB(i);
    }

    public static void LIZ(C1BB3 c1bb3, boolean z, boolean z2, Function2 function2, Function2 function22, int i) {
        boolean z3;
        Function2 function23 = function2;
        boolean z4 = z2;
        boolean z5 = z;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 2) != 0) {
            z5 = true;
        }
        if ((i & 4) != 0) {
            z4 = true;
        }
        Function2 function24 = null;
        if ((i & 8) != 0) {
            function23 = null;
        }
        if ((i & 16) != 0) {
            function22 = null;
        }
        c1bb3.getClass();
        if (function23 == null) {
            function23 = null;
        }
        if (function22 != null) {
            function24 = function22;
        }
        c1bb3.LIZ = new C15CC(z3, z5, z4, function23, function24);
    }
}

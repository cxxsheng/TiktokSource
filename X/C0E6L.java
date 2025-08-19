package X;

import com.bytedance.android.ec.yata.common.patch.BasePatchTestException;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import java.util.Map;

/* renamed from: X.0E6L, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6L {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Throwable LIZLLL;
    public final String LJ;
    public final PatchInfo LJFF;
    public final boolean LJI;

    public C0E6L(boolean z, Map<String, ? extends Object> map, Throwable th, String str, PatchInfo patchInfo, boolean z2) {
        boolean z3;
        this.LIZIZ = z;
        this.LIZJ = map;
        this.LIZLLL = th;
        this.LJ = str;
        this.LJFF = patchInfo;
        this.LJI = z2;
        if (!z && !(th instanceof BasePatchTestException)) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LIZ = z3;
    }
}

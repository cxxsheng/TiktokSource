package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07YY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07YY {
    public final String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;
    public final Map<String, Object> LJFF;

    public final void LIZLLL() {
        if (this.LIZJ < 500) {
            this.LIZJ = 500L;
        }
    }

    public final void LIZIZ(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LJ = errorMsg;
    }

    public final void LIZ(Object obj) {
        String string;
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        this.LIZIZ = string;
    }

    public C07YY(String nodeName) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        this.LIZ = nodeName;
        this.LIZJ = 100L;
        this.LJFF = new LinkedHashMap();
    }

    public final void LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJFF.put(key, obj);
    }
}

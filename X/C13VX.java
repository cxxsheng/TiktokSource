package X;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.13VX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13VX {
    public final Map<String, Integer> LIZ = new HashMap();
    public final Map<String, String> LIZIZ = new HashMap();
    public final /* synthetic */ C13VU LIZJ;

    public C13VX(C13VU c13vu) {
        this.LIZJ = c13vu;
    }

    public final synchronized boolean LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            return ((HashMap) this.LIZ).containsKey(str);
        }
        return false;
    }
}

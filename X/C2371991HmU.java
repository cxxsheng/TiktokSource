package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.1HmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371991HmU {
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1Hmh, X.1Hmj] */
    public static Object LIZ(C2371981HmT c2371981HmT) {
        ?? r0;
        Object objLIZIZ = null;
        if (C2372041HmZ.LIZLLL().LIZ(c2371981HmT)) {
            if (!c2371981HmT.j) {
                C2372091Hme c2372091HmeLIZJ = C2372041HmZ.LIZLLL().LIZJ(c2371981HmT);
                if (c2372091HmeLIZJ != null && (r0 = c2372091HmeLIZJ.LIZIZ) != 0) {
                    objLIZIZ = r0.LIZ(c2372091HmeLIZJ);
                }
            } else {
                objLIZIZ = C2372041HmZ.LIZLLL().LIZIZ(c2371981HmT);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not support this capability!");
            sb.append(c2371981HmT.a);
            StringBuilderCache.release(sb);
            C2371831HmE.LJ("a");
        }
        C2371971HmS c2371971HmS = C2371961HmR.LIZ;
        c2371971HmS.getClass();
        C2371831HmE.LIZ("RequestManager");
        c2371971HmS.LIZIZ.lock();
        try {
            c2371971HmS.LJ.remove(c2371981HmT);
            ((HashMap) c2371971HmS.LIZJ).remove(c2371981HmT.a);
            return objLIZIZ;
        } finally {
            c2371971HmS.LIZIZ.unlock();
        }
    }
}

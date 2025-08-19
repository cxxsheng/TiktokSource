package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0w5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771420w5Z {
    public static final Keva LIZ = Keva.getRepo("moment_permission");

    public static int LIZ() {
        String strLIZJ;
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        C1775560wCF curUser = C1795780wir.LIZ().getAccountService().getCurUser();
        if (curUser != null) {
            strLIZJ = curUser.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append("last_time_publish_permission");
        String strRelease = StringBuilderCache.release(sb);
        int i = C1772470w7G.LJ;
        int i2 = keva.getInt(strRelease, i);
        if (i2 != C1772470w7G.LIZLLL) {
            return i2;
        }
        return i;
    }
}

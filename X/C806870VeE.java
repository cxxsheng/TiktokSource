package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806870VeE {
    public static C801500VPl LIZ(C806850VeC user) {
        String strLIZ;
        long appId;
        Intrinsics.checkNotNullParameter(user, "user");
        StringBuilder sb = StringBuilderCache.get();
        String str = "";
        sb.append("");
        sb.append(user.LJIILIIL());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(user.LJIIIIZZ());
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        C408960Ftz c408960FtzLIZIZ = user.LIZIZ();
        if (c408960FtzLIZIZ != null) {
            strLIZ = c408960FtzLIZIZ.LIZ();
        } else {
            strLIZ = null;
        }
        sb3.append(strLIZ);
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("");
        sb4.append(user.LJIIJJI());
        String strRelease4 = StringBuilderCache.release(sb4);
        if (Intrinsics.areEqual(user.LJIIZILJ(), Boolean.TRUE)) {
            appId = 1112;
        } else {
            appId = AppContextManager.INSTANCE.getAppId();
        }
        String strLJIIJ = user.LJIIJ();
        if (strLJIIJ != null) {
            str = strLJIIJ;
        }
        return new C801500VPl(strRelease, "", "", strRelease2, strRelease3, strRelease4, appId, null, true, str, user.LJ(), user.LIZJ(), user.LJIILJJIL(), user.LJIIIZ());
    }
}

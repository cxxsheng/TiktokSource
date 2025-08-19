package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TAJ, reason: invalid class name */
/* loaded from: classes11.dex */
public abstract class C0TAJ {
    public static boolean LIZ(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (C2268221DjV.LIZ().getAccountService().isSecret() || C0TDB.LJFF(shortVideoContext, null) || C0TDB.LJIIJ(shortVideoContext, new Integer[]{2})) {
            return true;
        }
        return false;
    }
}

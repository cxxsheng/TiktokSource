package X;

import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.profile.bean.FavoritesFolderException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19252710Dq {
    public static final FavoritesFolderException LIZIZ(C19252810Dr c19252810Dr) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(c19252810Dr, "<this>");
        Integer numLJIIIZ = c19252810Dr.LJIIIZ();
        String strLJIIIIZZ = c19252810Dr.LJIIIIZZ();
        Extra extraLIZLLL = c19252810Dr.LIZLLL();
        if (extraLIZLLL != null) {
            strLIZIZ = extraLIZLLL.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        return new FavoritesFolderException(numLJIIIZ, strLJIIIIZZ, strLIZIZ);
    }

    public static final FavoritesFolderException LIZ(InterfaceC1292640jdL interfaceC1292640jdL) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(interfaceC1292640jdL, "<this>");
        Integer numValueOf = Integer.valueOf(interfaceC1292640jdL.getStatusCode());
        String statusMsg = interfaceC1292640jdL.getStatusMsg();
        Extra extra = interfaceC1292640jdL.getExtra();
        if (extra == null || (strLIZIZ = extra.LIZIZ()) == null) {
            strLIZIZ = "empty";
        }
        return new FavoritesFolderException(numValueOf, statusMsg, strLIZIZ);
    }
}

package X;

import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857540yKT {
    public static final C20455614uF LIZIZ(SessionInteract sessionInteract, IExternalGroupService iExternalGroupService) {
        Intrinsics.checkNotNullParameter(sessionInteract, "<this>");
        if (iExternalGroupService == null) {
            iExternalGroupService = IMProxy.get().getGroupService();
            Intrinsics.checkNotNullExpressionValue(iExternalGroupService, "<get-groupService>(...)");
        }
        Pair<Long, String> pairLJIIL = iExternalGroupService.LJIIL(sessionInteract);
        long jLongValue = pairLJIIL.getFirst().longValue();
        String second = pairLJIIL.getSecond();
        if (jLongValue == -1) {
            return null;
        }
        return new C20455614uF(jLongValue, second, sessionInteract.a, sessionInteract.b);
    }

    public static final C20455614uF LIZ(AbstractC1859050yMu abstractC1859050yMu, IExternalGroupService iExternalGroupService) {
        Intrinsics.checkNotNullParameter(abstractC1859050yMu, "<this>");
        if (iExternalGroupService == null) {
            iExternalGroupService = IMProxy.get().getGroupService();
            Intrinsics.checkNotNullExpressionValue(iExternalGroupService, "<get-groupService>(...)");
        }
        Pair<Long, String> pairLJJIJLIJ = iExternalGroupService.LJJIJLIJ(abstractC1859050yMu);
        long jLongValue = pairLJJIJLIJ.getFirst().longValue();
        String second = pairLJJIJLIJ.getSecond();
        if (jLongValue == -1) {
            return null;
        }
        return new C20455614uF(jLongValue, second, String.valueOf(abstractC1859050yMu.hashCode()), abstractC1859050yMu.LJJ());
    }
}

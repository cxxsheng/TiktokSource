package X;

import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404500mXl {
    public final boolean LIZ(C1404550mXq pageContext) {
        MomentPageFloorFloorType momentPageFloorFloorTypeLIZIZ;
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        InterfaceC1403590mWI interfaceC1403590mWISL0 = pageContext.LJIILIIL().sL0();
        if (interfaceC1403590mWISL0 != null) {
            momentPageFloorFloorTypeLIZIZ = interfaceC1403590mWISL0.LIZIZ();
        } else {
            momentPageFloorFloorTypeLIZIZ = null;
        }
        if (momentPageFloorFloorTypeLIZIZ == MomentPageFloorFloorType.FEED) {
            return true;
        }
        return false;
    }
}

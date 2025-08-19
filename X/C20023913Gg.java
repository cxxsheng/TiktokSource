package X;

import com.ss.android.ugc.aweme.rank.api.ab.LiveWebcastFeedReRankAb;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20023913Gg implements InterfaceC20019413En {
    public final String LIZIZ() {
        return LiveWebcastFeedReRankAb.LIZ().LIZJ();
    }

    @Override // X.InterfaceC20019413En
    public final void LIZ(C20019313Em event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && Intrinsics.areEqual(LIZIZ(), event.LIZIZ) && Intrinsics.areEqual(event.LIZJ, "live")) {
            C20024413Gl c20024413Gl = C20024413Gl.LIZ;
            C20024413Gl.LIZ();
            C20024413Gl.LIZIZ(6, event.LIZLLL);
        }
    }
}

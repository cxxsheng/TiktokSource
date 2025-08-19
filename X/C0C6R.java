package X;

import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfoKt;
import com.bytedance.android.live.liveinteract.multiscene.LinkMicTeamFightInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6R, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C6R {
    public final InterfaceC308780Bwn LIZ;

    public final String LIZIZ() {
        return this.LIZ.LLZLLIL();
    }

    public final boolean LJ() {
        return this.LIZ.isTeamFightShowing();
    }

    public final boolean LJFF() {
        return this.LIZ.a();
    }

    public final LinkMicTeamFightInfo LIZ() {
        return (LinkMicTeamFightInfo) this.LIZ.LLJLILLLLZIIL();
    }

    public final boolean LIZLLL() {
        C0C6Q c0c6qLLJZIJLIL = this.LIZ.LLJZIJLIL();
        if (c0c6qLLJZIJLIL != null) {
            return c0c6qLLJZIJLIL.nR();
        }
        return false;
    }

    public C0C6R(InterfaceC308780Bwn original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    public final int LIZJ(long j) {
        ILinkMicTeamFightInfo iLinkMicTeamFightInfoZT0;
        C0C6Q c0c6qLLJZIJLIL = this.LIZ.LLJZIJLIL();
        if (c0c6qLLJZIJLIL != null && (iLinkMicTeamFightInfoZT0 = c0c6qLLJZIJLIL.zT0()) != null) {
            return ILinkMicTeamFightInfoKt.getUserTeamId(iLinkMicTeamFightInfoZT0, String.valueOf(j));
        }
        return 0;
    }
}

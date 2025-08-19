package X;

import com.bytedance.android.xr.impl.settings.XrConfigFetchImpl;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0x80, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811370x80 implements InterfaceC1828560xZj {
    public int LIZ;
    public final List<Integer> LIZIZ = XrConfigFetchImpl.LJJJJI().LJJIJL();
    public boolean LIZJ;
    public final List<C1824700xTV> LIZLLL;
    public final List<C1824700xTV> LJ;

    public C1811370x80() {
        XrConfigFetchImpl.LJJJJI().LJ();
        this.LIZJ = true;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
    }

    @Subscribe
    public final void onCommentDialogEvent(C1043940dAD event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1828560xZj
    public final void LIZ(boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActionMove, canShowInviteBubble=");
        sb.append(z);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "InviteGuideController", StringBuilderCache.release(sb), 1);
        if (this.LIZJ == z) {
            return;
        }
        this.LIZJ = z;
    }
}

package X;

import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AZY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AZY extends AbstractC2185741AZl {
    public static final C1AZY LJIILL = new C1AZY();

    @Override // X.AbstractC2185741AZl
    public final Map<String, Object> LIZ(int i) {
        return C789390Ur8.LIZJ.LIZ(i);
    }

    @Override // X.AbstractC2185741AZl
    public final void LJI(C1B45 requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Lazy lazy = PageMonitor.LIZ;
        if (PageMonitor.LJ == 0) {
            PageMonitor.LJ = System.currentTimeMillis();
        }
    }

    @Override // X.AbstractC2185741AZl
    public final void LJFF(C1AZO netMobParams) {
        String strLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(netMobParams, "netMobParams");
        Lazy lazy = PageMonitor.LIZ;
        if (PageMonitor.LJFF == 0) {
            PageMonitor.LJJJLIIL = true;
            PageMonitor.LJFF = System.currentTimeMillis();
            String str = "";
            if (netMobParams.LIZIZ instanceof C09I9) {
                PageMonitor.LJJIIJ = true;
                MLViewChannelResponse mLViewChannelResponse = netMobParams.LIZ;
                if (mLViewChannelResponse != null && (strLJJLIIIJLJLI = mLViewChannelResponse.LJJLIIIJLJLI()) != null) {
                    str = strLJJLIIIJLJLI;
                }
                PageMonitor.LJJIIJZLJL = str;
            } else {
                PageMonitor.LJJIIJ = false;
                PageMonitor.LJJIIJZLJL = "";
            }
            if (!MLChannelNewArchExp.LIZ()) {
                PageMonitor.LIZLLL(PageMonitor.ShowEventType.OLD_ARCH_SHOW);
            }
        }
    }
}

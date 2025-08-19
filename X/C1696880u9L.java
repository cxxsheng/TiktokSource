package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;

/* renamed from: X.0u9L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696880u9L {
    public static void LIZ(Aweme aweme) {
        if (aweme != null) {
            C13YK.LIZJ(aweme.getAid());
        }
        if (!C20058113Tk.LJIIIZ()) {
            C13U1.LIZ().cancelAll();
        }
        C13S7.LJIIJJI(aweme);
        if (aweme != null && aweme.getVideo() != null) {
            aweme.getVideo().setSourceId(aweme.getAid());
            VideoUrlModel properPlayAddr = aweme.getVideo().getProperPlayAddr();
            if (properPlayAddr != null) {
                properPlayAddr.setSourceId(aweme.getAid());
            }
        }
    }
}

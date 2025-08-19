package X;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;

/* renamed from: X.0x5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810020x5p {
    public static IMiniGameBaseLibDepend LIZIZ;
    public static final ArrayMap<String, C1810070x5u> LIZ = new ArrayMap<>();
    public static final C1810080x5v LIZJ = C1810080x5v.LIZ;

    public static void LIZIZ() {
        BdpLogger.i("MiniAppShareProxy", "registerShareEventBusCallback");
        IMiniGameBaseLibDepend iMiniGameBaseLibDepend = LIZIZ;
        if (iMiniGameBaseLibDepend != null) {
            iMiniGameBaseLibDepend.register("video_publish_start", LIZJ);
        }
        IMiniGameBaseLibDepend iMiniGameBaseLibDepend2 = LIZIZ;
        if (iMiniGameBaseLibDepend2 != null) {
            iMiniGameBaseLibDepend2.register("video_publish_final_result", LIZJ);
        }
        IMiniGameBaseLibDepend iMiniGameBaseLibDepend3 = LIZIZ;
        if (iMiniGameBaseLibDepend3 != null) {
            iMiniGameBaseLibDepend3.register("video_publish_cancel", LIZJ);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ef, code lost:
    
        if (r2.equals("video_publish_start") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f9, code lost:
    
        if (r2.equals("video_publish") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fd, code lost:
    
        if (r7 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ff, code lost:
    
        com.bytedance.bdp.appbase.base.log.BdpLogger.i("MiniAppShareProxy", "onProxyResult success,waiting for final publish result");
        r1 = X.C1810020x5p.LIZ.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0110, code lost:
    
        if (r1 == null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0112, code lost:
    
        r1.LJ = com.ss.android.ugc.aweme.minigame.merge.bdp.service.share.MiniAppShareState.PUBLISHING;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent r10) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1810020x5p.LIZ(com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent):void");
    }
}

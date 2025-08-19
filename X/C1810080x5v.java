package X;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810080x5v implements EventBusCallback {
    public static final C1810080x5v LIZ = new C1810080x5v();

    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback
    public final void onEvent(MpCommonEvent mpCommonEvent) {
        ArrayMap<String, C1810070x5u> arrayMap = C1810020x5p.LIZ;
        Intrinsics.checkNotNull(mpCommonEvent);
        C1810020x5p.LIZ(mpCommonEvent);
        if (C1810020x5p.LIZ.isEmpty()) {
            BdpLogger.i("MiniAppShareProxy", "unregisterShareEventBusCallback");
            IMiniGameBaseLibDepend iMiniGameBaseLibDepend = C1810020x5p.LIZIZ;
            if (iMiniGameBaseLibDepend != null) {
                iMiniGameBaseLibDepend.unregister("video_publish_start");
            }
            IMiniGameBaseLibDepend iMiniGameBaseLibDepend2 = C1810020x5p.LIZIZ;
            if (iMiniGameBaseLibDepend2 != null) {
                iMiniGameBaseLibDepend2.unregister("video_publish_final_result");
            }
            IMiniGameBaseLibDepend iMiniGameBaseLibDepend3 = C1810020x5p.LIZIZ;
            if (iMiniGameBaseLibDepend3 != null) {
                iMiniGameBaseLibDepend3.unregister("video_publish_cancel");
            }
        }
    }
}

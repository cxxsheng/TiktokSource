package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.playable.feed.service.IPlayableVideoService;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableVideoServiceImpl;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qpX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569280qpX extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "playable_video_preload_task_add";
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        Map<String, String> videoModelMap;
        FeedAdPreloadData feedAdPreloadData;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IPlayableVideoService iPlayableVideoServiceLJ = PlayableVideoServiceImpl.LJ();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZJ());
        if (awemeRawAdLIZIZ != null && (feedAdPreloadData = awemeRawAdLIZIZ.getFeedAdPreloadData()) != null) {
            videoModelMap = feedAdPreloadData.getVideoModelMap();
        } else {
            videoModelMap = null;
        }
        iPlayableVideoServiceLJ.LIZIZ(videoModelMap, params);
        iReturn.onSuccess("success");
    }
}

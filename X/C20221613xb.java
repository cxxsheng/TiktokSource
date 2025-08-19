package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20221613xb {
    public static FollowFeedList LIZ(Map map) throws ExecutionException, InterruptedException {
        boolean z;
        ILiveService liveService;
        InterfaceC902890ZNk featureOuterService;
        IFeatureService iFeatureServiceLIZ;
        String realtimeSequenceJson$default;
        Intrinsics.checkNotNullParameter(map, "map");
        try {
            C011N.LIZ.getClass();
            if (C011N.LIZIZ == 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                JsonObject jsonObject = new JsonObject();
                C011O.LIZ.getClass();
                if (C011O.LIZIZ != 0 && (liveService = TTLiveService.getLiveService()) != null && (featureOuterService = liveService.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (realtimeSequenceJson$default = IFeatureService.DefaultImpls.getRealtimeSequenceJson$default(iFeatureServiceLIZ, 3, null, 2, null)) != null) {
                    jsonObject.addProperty("client_extra", realtimeSequenceJson$default);
                }
                FollowFeedList followFeedList = C20221513xa.LIZLLL.getFollowFeedListPost(map, jsonObject).get();
                Intrinsics.checkNotNullExpressionValue(followFeedList, "get(...)");
                return followFeedList;
            }
            FollowFeedList followFeedList2 = C20221513xa.LIZLLL.getFollowFeedListNew(map).get();
            Intrinsics.checkNotNullExpressionValue(followFeedList2, "get(...)");
            return followFeedList2;
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.api.fol46", "gfolfeli", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw C20221513xa.LIZIZ.propagateCompatibleException(e);
        }
    }
}

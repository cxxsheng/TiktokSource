package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1739406kn {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        String playVideoModel;
        Resolution[] supportResolutions;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (episode = replayDataContextLIZIZ.getEpisode()) != null && (value = episode.getValue()) != null) {
            playVideoModel = value.getPlayVideoModel();
        } else {
            playVideoModel = null;
        }
        VideoModel videoModelLJ = AnonymousClass0732.LJ(playVideoModel);
        if (videoModelLJ == null || (supportResolutions = videoModelLJ.getSupportResolutions()) == null || supportResolutions.length <= 1) {
            return false;
        }
        return true;
    }
}

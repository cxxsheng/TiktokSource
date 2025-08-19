package X;

import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ReplayProgressUtil;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072L, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072L {
    public static final /* synthetic */ int LIZ = 0;

    public static AnonymousClass0724 LIZ(VideoModel videoModel, long j, ReplayVideoPositionInfo positionInfo) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        return AnonymousClass0732.LIZIZ(0L, ReplayProgressUtil.LIZ(j), -1L, positionInfo.getStartPosition(), positionInfo.getStartHighlight(), (int) (videoModel.getVideoRefInt(3) * 1000), 0, true, -1L);
    }
}

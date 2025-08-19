package X;

import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306991FBu {
    public final Episode LIZ;
    public final InterfaceC2307021FBx LIZIZ;
    public final ReplayVideoPositionInfo LIZJ;
    public String LIZLLL;

    public C2306991FBu(Episode episode, C2307001FBv callback, ReplayVideoPositionInfo replayVideoPositionInfo) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = episode;
        this.LIZIZ = callback;
        this.LIZJ = replayVideoPositionInfo;
    }
}

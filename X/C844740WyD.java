package X;

import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844740WyD {
    public static void LIZ(EPVideoStateInquirer videoStateInquirer, EPPlayerState currentState, EPPlayerState targetState) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
    }

    public static void LIZIZ(InterfaceC842820Wv7 stateInquirer, FirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
    }
}

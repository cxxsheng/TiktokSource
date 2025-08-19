package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06FP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06FP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("ShadowPlayerPosition", info);
    }

    public static void LIZIZ(String scene, VideoViewParams videoViewParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(videoViewParams, "videoViewParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(scene);
        sb.append("] put VideoViewParams: ");
        sb.append(videoViewParams);
        ALogger.i("ShadowPlayerPosition", StringBuilderCache.release(sb));
    }
}

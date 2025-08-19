package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941400aUp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(long j, String playType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(playType, "playType");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "ml_video");
        map.put("id", String.valueOf(j));
        map.put("play_type", playType);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_vs", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_vs_distribute_start_play", map, "com.ss.android.ugc.aweme.ml.video.channel.card.playable.mob.LiveMLVideoCardMob", "com.ss.android.ugc.aweme.ml.video.channel.card.playable.mob.LiveMLVideoCardMob", "mobStartPlay", "(Ljava/lang/String;JLjava/lang/String;Z)V", "0");
    }

    public static void LIZ(long j, long j2, String playType, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(playType, "playType");
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, "ml_video");
        map.put("id", String.valueOf(j));
        map.put("play_type", playType);
        map.put("duration", String.valueOf(j2));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_vs", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_vs_distribute_first_frame", map, "com.ss.android.ugc.aweme.ml.video.channel.card.playable.mob.LiveMLVideoCardMob", "com.ss.android.ugc.aweme.ml.video.channel.card.playable.mob.LiveMLVideoCardMob", "mobFirstFrame", "(Ljava/lang/String;JLjava/lang/String;JZ)V", "0");
    }
}

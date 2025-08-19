package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03VT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03VT implements ITrackContext {
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"video_play", "play_time", "video_play_finish", "like", "dislike", "share_video", "click_comment_button", "post_comment", "enter_personal_detail", "favourite_video", "follow", "follow_cancel", "enter_music_detail", "anchor_entrance_click", "favourite_song", "favourite_prop", "favourite_mv", "favourite_flash_mob", "share_music"});
    public final String LIZ;

    public C03VT(String passThroughJson) {
        Intrinsics.checkNotNullParameter(passThroughJson, "passThroughJson");
        this.LIZ = passThroughJson;
    }
}

package X;

import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0dyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075420dyz implements ITrackContext {
    public static final Set<String> LIZJ = SetsKt__SetsKt.setOf((Object[]) new String[]{"play_time", "video_play_finish", "like", "share_video", "post_comment", "follow", "follow_cancel", "favourite_video"});
    public static final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"favourite_prop", "favourite_song", "favourite_mv", "favourite_flash_mob"});
    public final Aweme LIZ;
    public final String LIZIZ;

    public C1075420dyz() {
        this(0);
    }

    public C1075420dyz(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}

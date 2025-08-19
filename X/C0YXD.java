package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YXD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXD {
    public static final HashMap LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        HashMap map = new HashMap();
        map.put("enter_from", "homepage_mediumvideo");
        map.put("is_medium_video_page", ProfileManager.VERSION);
        if (aweme.lvideoBrief != null) {
            map.put("album_id", C1695730u7U.LJIIZILJ(aweme));
            map.put("episode_id", C1695730u7U.LJIJJLI(aweme));
        }
        return map;
    }
}

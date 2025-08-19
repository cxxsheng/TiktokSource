package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073000dv5 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        MusicCardInfo musicCardInfo;
        if (aweme != null && (musicCardInfo = aweme.musicCardInfo) != null) {
            return musicCardInfo.songId;
        }
        return null;
    }

    @JvmStatic
    public static final boolean LIZJ(Aweme aweme) {
        if (aweme != null) {
            return MusicCardExtKt.LIZIZ(aweme);
        }
        return false;
    }

    @JvmStatic
    public static final HashMap<String, String> LIZIZ(Aweme aweme) {
        HashMap<String, String> map = new HashMap<>();
        if (LIZJ(aweme)) {
            map.put("TPSA_version", ProfileManager.VERSION);
            map.put("TPSA_biz_scene", "music_card");
        }
        return map;
    }
}

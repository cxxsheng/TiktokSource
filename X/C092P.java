package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092P, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C092P {
    public static final HashMap<String, AnonymousClass0944> LIZ = new HashMap<>();
    public static final HashMap<String, Aweme> LIZIZ = new HashMap<>();
    public static final HashMap<String, EpisodeInfoStructNew> LIZJ = new HashMap<>();
    public static final HashMap<String, Aweme> LIZLLL = new HashMap<>();

    public static AnonymousClass0944 LIZJ(String albumId) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        return LIZ.get(albumId);
    }

    public static Aweme LIZLLL(String episodeId) {
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Aweme aweme = null;
        if (TextUtils.equals(episodeId, "")) {
            return null;
        }
        Aweme aweme2 = LIZIZ.get(episodeId);
        if (aweme2 == null) {
            aweme2 = null;
        }
        Aweme aweme3 = aweme2;
        if (aweme3 == null) {
            Aweme aweme4 = LIZLLL.get(episodeId);
            if (!C1695730u7U.LJJIL(aweme4)) {
                aweme = aweme4;
            }
            return aweme;
        }
        return aweme3;
    }

    public static void LIZ(String albumId, AnonymousClass0944 info) {
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(info, "info");
        LVideoBriefStruct lVideoBriefStruct = info.a;
        if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || albumInfoStruct.albumId == null || TextUtils.equals(albumId, "")) {
            return;
        }
        LIZ.put(albumId, info);
    }

    public static void LIZIZ(Aweme aweme, String episodeId) {
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (TextUtils.equals(episodeId, "")) {
            return;
        }
        if (aweme.isCopyRightLongVideo() && aweme.lvideoBrief == null) {
            return;
        }
        if (C1693080u3D.LIZLLL(aweme)) {
            LIZLLL.put(episodeId, aweme);
        } else {
            LIZIZ.put(episodeId, aweme);
        }
    }
}

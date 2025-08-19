package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1708206fl {
    public static final String LIZ(Episode episode) {
        String strUserId;
        Intrinsics.checkNotNullParameter(episode, "<this>");
        IMainEpisode iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        if (iMainEpisode == null || (strUserId = UserIdCompat.Companion.userId(Long.valueOf(iMainEpisode.get_ownerUserId()), iMainEpisode.getOwnerOpenId())) == null) {
            return "0";
        }
        return strUserId;
    }
}

package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1708306fm {
    public static final String LIZ(IMainEpisode iMainEpisode) {
        Intrinsics.checkNotNullParameter(iMainEpisode, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(iMainEpisode.get_ownerUserId()), iMainEpisode.getOwnerOpenId());
    }
}

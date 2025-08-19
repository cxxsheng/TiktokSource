package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.movie.view.MovieDetailAwemeListProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0keV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331800keV {
    public static C1332020ker LIZ(String str, MovieDetailAwemeListProvider provider, String str2, boolean z, long j) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        C1332020ker c1332020ker = new C1332020ker();
        Bundle bundle = new Bundle();
        bundle.putInt("detail_aweme_list_type", 20);
        bundle.putString("event_label", "movie");
        bundle.putString("detail_id", str);
        bundle.putBoolean("extra_challenge_is_hashtag", false);
        bundle.putString("extra_challenge_hashtag_name", "");
        bundle.putString("detail_aweme_from", "from_detail_activity");
        bundle.putString("track_params", str2);
        bundle.putBoolean("need_music_backup", z);
        bundle.putLong("ug_id", j);
        c1332020ker.setArguments(bundle);
        c1332020ker.M = provider;
        return c1332020ker;
    }
}

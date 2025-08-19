package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682280Qil {
    public final Keva LIZ;

    public C682280Qil() {
        Keva repo = Keva.getRepo("recommend_sticker_according_to_music_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZ = repo;
    }

    public final boolean LIZ(String date, String str) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (str == null) {
            return false;
        }
        String string = this.LIZ.getString("recommend_sticker_bubble_show_date_1", GeckoXAdapter.INVALID_BUCKET_ID);
        String string2 = this.LIZ.getString("recommend_sticker_bubble_show_date_2", GeckoXAdapter.INVALID_BUCKET_ID);
        if (!Intrinsics.areEqual(string, date) && !Intrinsics.areEqual(string2, date)) {
            return true;
        }
        String string3 = this.LIZ.getString("recommend_music_id_1", GeckoXAdapter.INVALID_BUCKET_ID);
        if (!Intrinsics.areEqual(string, date) || Intrinsics.areEqual(string2, date) || Intrinsics.areEqual(string3, str)) {
            return false;
        }
        return true;
    }
}

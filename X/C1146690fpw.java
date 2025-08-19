package X;

import com.bytedance.keva.Keva;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.goldbooster.commontaskcard.FeedTaskCardModel;

/* renamed from: X.0fpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146690fpw {
    public static Keva LIZIZ() {
        return FeedTaskCardModel.LJIIIZ.getValue();
    }

    public static C1146680fpv LIZ() {
        String string = LIZIZ().getString("feed_card_cache_data", "");
        if (string != null && string.length() != 0) {
            Gson gson = C1146710fpy.LIZ;
            return (C1146680fpv) C1146710fpy.LIZ(string, C1146680fpv.class);
        }
        return null;
    }
}

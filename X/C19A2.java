package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.19A2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19A2 {
    public static List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("dou+", "company_link", "iron_man", "shopping_cart", "star_atlas_link", "national_task_link", "poi_trade_goods", "poi", "open_platform", "movie", "sticker");

    public static boolean LIZIZ(String str, Aweme aweme, int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null) {
            return false;
        }
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getDefaultCardInfo() != null) {
            return TextUtils.equals(str, "ad_card");
        }
        return LIZ(aweme, str, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19A2.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):boolean");
    }
}

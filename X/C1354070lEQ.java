package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;

/* renamed from: X.0lEQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354070lEQ {
    public static final HashMap<String, Aweme> LIZ = new HashMap<>();

    public static void LIZ(Aweme aweme) {
        if (aweme == null || TextUtils.isEmpty(aweme.getAid()) || !C1404260mXN.LIZLLL(aweme)) {
            return;
        }
        HashMap<String, Aweme> map = LIZ;
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        map.put(authorUid, aweme);
    }
}

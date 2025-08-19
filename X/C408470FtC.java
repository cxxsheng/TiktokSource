package X;

import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;

/* renamed from: X.0FtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408470FtC {
    public static final LinkedHashMap<String, LinkData> LIZ = new LinkedHashMap<>(12, 0.75f, true);

    public static LinkData LIZ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (aweme.getLinkAdData() == null && aweme.needPreloadAdLink()) {
            aweme.setLinkAdData(LIZ.get(aweme.getAid()));
        }
        return aweme.getLinkAdData();
    }
}

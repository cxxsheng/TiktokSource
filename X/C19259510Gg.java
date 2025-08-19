package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.UUID;

/* renamed from: X.10Gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19259510Gg {
    public static final /* synthetic */ int LIZ = 0;

    public static Aweme LIZ() {
        Aweme aweme = new Aweme();
        aweme.setAwemeType(3997);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story_flow_rec_user_card_");
        sb.append(UUID.randomUUID());
        aweme.setAid(StringBuilderCache.release(sb));
        return aweme;
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null || aweme.getAwemeType() != 3997) {
            return false;
        }
        return true;
    }
}

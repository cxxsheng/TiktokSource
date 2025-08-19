package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.AvatarDecoration;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1087, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1087 {
    public static final /* synthetic */ AnonymousClass1087 LIZ = new AnonymousClass1087();
    public static final Set<Integer> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{0, 1, 3, 2, 4});

    public static String LIZ(AvatarDecoration avatarDecoration) {
        Intrinsics.checkNotNullParameter(avatarDecoration, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(avatarDecoration.getId());
        sb.append('-');
        sb.append(avatarDecoration.configId);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static boolean LIZIZ(User user) {
        AvatarDecoration avatarDecorationLIZJ;
        if (user != null && (avatarDecorationLIZJ = AnonymousClass1086.LIZJ(user)) != null && LIZIZ.contains(Integer.valueOf(avatarDecorationLIZJ.getPositionType()))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static void LIZJ(Aweme aweme) {
        User author;
        AvatarDecoration avatarDecoration;
        User userLIZJ;
        AvatarDecoration avatarDecoration2;
        if (aweme != null && aweme.getAuthor() != null && (author = aweme.getAuthor()) != null && (avatarDecoration = author.getAvatarDecoration()) != null && LIZIZ.contains(Integer.valueOf(avatarDecoration.getPositionType()))) {
            User userLIZJ2 = C10W6.LIZJ();
            if ((userLIZJ2 == null || (avatarDecoration2 = userLIZJ2.getAvatarDecoration()) == null || !Intrinsics.areEqual(LIZ(avatarDecoration2), LIZ(avatarDecoration))) && (userLIZJ = C10W6.LIZJ()) != null) {
                userLIZJ.setAvatarDecoration(avatarDecoration);
            }
        }
    }
}

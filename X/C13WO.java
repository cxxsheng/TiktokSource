package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13WO, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13WO {
    public static void LIZ(Object msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        msg.getClass();
    }

    public static final void LIZLLL(List<C13WP> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                LIZ(((C13WP) it.next()).toString());
            }
        }
    }

    public static final void LIZJ(Aweme aweme) {
        String nickname;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        User author = aweme.getAuthor();
        Long lValueOf = null;
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(": ");
        sb.append(aweme.getDesc());
        sb.append(",aid:");
        sb.append(aweme.getAid());
        sb.append(", duration:");
        if (aweme.getVideo() != null) {
            lValueOf = Long.valueOf(r0.getDuration());
        }
        sb.append(String.valueOf(C0G0D.LJII(lValueOf) / C20134013jT.LIZ));
        LIZ(StringBuilderCache.release(sb));
    }

    public static final void LIZIZ(Object msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        msg.toString();
    }
}

package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13f7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20107013f7 {
    public static Aweme LIZ;
    public static Aweme LIZIZ;
    public static AbstractC19892712le LIZJ;
    public static Boolean LIZLLL;

    public static void LIZ(Aweme aweme, FeedPlayerContext playContext) {
        String aid;
        AbstractC19892712le abstractC19892712le;
        Boolean bool;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(playContext, "playContext");
        String aid2 = aweme.getAid();
        Aweme aweme2 = LIZIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid) && (abstractC19892712le = LIZJ) != null && (bool = LIZLLL) != null) {
            boolean zBooleanValue = bool.booleanValue();
            LIZ = aweme;
            playContext.LJJIIZI(abstractC19892712le, zBooleanValue);
            LIZJ = null;
            LIZLLL = null;
        }
    }
}

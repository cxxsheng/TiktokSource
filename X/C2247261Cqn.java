package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247261Cqn {
    public final User LIZ;
    public final List<? extends Aweme> LIZIZ;
    public final int LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;

    public C2247261Cqn(User user, List<? extends Aweme> awemeList, int i, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        this.LIZ = user;
        this.LIZIZ = awemeList;
        this.LIZJ = i;
        this.LIZLLL = bool;
        this.LJ = bool2;
    }
}

package X;

import com.ss.android.ugc.aweme.following.repository.FollowerRelationRepository;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.111u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194767111u {
    public static Observable LIZ(FollowerRelationRepository repo, String uid, String secUid, String str) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        int iLIZIZ2 = C1294110jfi.LIZIZ();
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        return repo.LJJ(new C194801113c(uid, secUid, 0L, 0, 2, iLIZIZ, iLIZIZ2, 0, str, c19512111Fk.getFollowerNotice().getCount(), c19512111Fk.getFollowerNotice().getReadTime()));
    }
}

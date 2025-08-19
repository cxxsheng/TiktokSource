package X;

import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856000yHz {
    public static final RelationIdentity LIZIZ(C1856020yI1 c1856020yI1) {
        Intrinsics.checkNotNullParameter(c1856020yI1, "<this>");
        RelationIdentity relationIdentity = new RelationIdentity();
        relationIdentity.setIdentityId(c1856020yI1.LIZIZ);
        relationIdentity.setInteractionType(c1856020yI1.LIZJ);
        relationIdentity.setInviteType(c1856020yI1.LIZLLL);
        relationIdentity.setLastUpdateTime(c1856020yI1.LJ);
        return relationIdentity;
    }

    public static final C1856020yI1 LIZ(RelationIdentity relationIdentity, String relationId) {
        Intrinsics.checkNotNullParameter(relationIdentity, "<this>");
        Intrinsics.checkNotNullParameter(relationId, "relationId");
        C1856020yI1 c1856020yI1 = new C1856020yI1();
        String identityId = relationIdentity.getIdentityId();
        Intrinsics.checkNotNull(identityId);
        Intrinsics.checkNotNullParameter(identityId, "<set-?>");
        c1856020yI1.LIZIZ = identityId;
        c1856020yI1.LIZ = relationId;
        c1856020yI1.LIZJ = relationIdentity.getInteractionType();
        c1856020yI1.LIZLLL = relationIdentity.getInviteType();
        c1856020yI1.LJ = relationIdentity.getLastUpdateTime();
        return c1856020yI1;
    }
}

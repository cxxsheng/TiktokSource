package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RecommendType;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19325210cJ {
    public static final boolean LIZ(User user, RelationItemViewMobParams relationItemViewMobParams) {
        Intrinsics.checkNotNullParameter(relationItemViewMobParams, "<this>");
        RecommendType.Companion.getClass();
        if (!C19322810bv.LIZLLL.contains(Integer.valueOf(relationItemViewMobParams.LJJ))) {
            if (user == null || user.getRelationClientStruct().getRecommendUserCellType() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final C19357210hT LIZLLL(RelationItemViewMobParams relationItemViewMobParams, Function1<? super C19326910ca, Unit> block) {
        Intrinsics.checkNotNullParameter(relationItemViewMobParams, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        C19326910ca c19326910ca = new C19326910ca(0);
        block.invoke(c19326910ca);
        String str = relationItemViewMobParams.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c19326910ca.LIZIZ = str;
        String str2 = relationItemViewMobParams.LIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c19326910ca.LIZJ = str2;
        c19326910ca.LJII = relationItemViewMobParams.LJIIIZ;
        String str3 = relationItemViewMobParams.LIZJ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c19326910ca.LIZLLL = str3;
        c19326910ca.LJIIIIZZ = relationItemViewMobParams.LJJ;
        c19326910ca.LJIIJJI = null;
        return new C19357210hT(c19326910ca);
    }

    public static final C19357210hT LIZJ(RelationItemViewMobParams relationItemViewMobParams, User user, Function1<? super C19326910ca, Unit> block) {
        Intrinsics.checkNotNullParameter(relationItemViewMobParams, "<this>");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(block, "block");
        C19326910ca c19326910ca = new C19326910ca(user);
        block.invoke(c19326910ca);
        String str = relationItemViewMobParams.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c19326910ca.LIZIZ = str;
        String str2 = relationItemViewMobParams.LIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c19326910ca.LIZJ = str2;
        c19326910ca.LJII = relationItemViewMobParams.LJIIIZ;
        String str3 = relationItemViewMobParams.LIZJ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c19326910ca.LIZLLL = str3;
        c19326910ca.LJIIIIZZ = relationItemViewMobParams.LJJ;
        c19326910ca.LJIIJJI = null;
        return new C19357210hT(c19326910ca);
    }
}

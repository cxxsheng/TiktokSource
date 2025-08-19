package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.localize.biz.follow.LocalizeFollowEntity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380540EpF implements InterfaceC378480Elv<LocalizeFollowEntity> {
    public static final C380540EpF LIZ = new C380540EpF();
    public static final String LIZIZ = "follow";

    @Override // X.InterfaceC378830EmU
    public final String getDataType() {
        return LIZIZ;
    }

    @Override // X.InterfaceC378480Elv
    public final void LIZ(IMUser to) {
        Intrinsics.checkNotNullParameter(to, "to");
        to.setFollowStatus(0);
    }

    public final void LIZJ(IMUser from, Object obj) {
        LocalizeFollowEntity to = (LocalizeFollowEntity) obj;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        to.setUid(from.getUid());
        to.setFollowStatus(from.getFollowStatus());
        to.setFollowType(from.getSocialRelationType());
        to.setFollowSubType(from.getSocialRelationSubType());
    }

    @Override // X.InterfaceC378830EmU
    public final Object LIZIZ(Object from, IMUser iMUser) {
        IMUser to = iMUser;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (!(from instanceof LocalizeFollowEntity)) {
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("input not LocalizeUserEntity"));
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
        LocalizeFollowEntity localizeFollowEntity = (LocalizeFollowEntity) from;
        to.setUid(localizeFollowEntity.getUid());
        to.setFollowStatus(localizeFollowEntity.getFollowStatus());
        to.setSocialRelationType(localizeFollowEntity.getFollowType());
        to.setSocialRelationSubType(localizeFollowEntity.getFollowSubType());
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        return unit;
    }
}

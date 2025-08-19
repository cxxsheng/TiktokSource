package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.usercenter.model.MateIdlModel;
import com.ss.ugc.aweme.MateRelationStructData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379870EoA implements InterfaceC378480Elv<MateIdlModel> {
    public static final C379870EoA LIZ = new C379870EoA();
    public static final String LIZIZ = "mate";

    @Override // X.InterfaceC378830EmU
    public final String getDataType() {
        return LIZIZ;
    }

    @Override // X.InterfaceC378480Elv
    public final void LIZ(IMUser to) {
        Intrinsics.checkNotNullParameter(to, "to");
        to.setMateRelation(null);
    }

    public static void LIZJ(IMUser from, MateIdlModel to) {
        int iIntValue;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        String uid = from.getUid();
        if (uid == null) {
            uid = "";
        }
        to.setUid(uid);
        MateRelationStructData mateRelation = from.getMateRelation();
        if (mateRelation != null && (numLIZIZ = C382040Erf.LIZIZ(mateRelation)) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        to.setStatus(iIntValue);
    }

    @Override // X.InterfaceC378830EmU
    public final Object LIZIZ(Object from, IMUser iMUser) {
        IMUser to = iMUser;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        if (!(from instanceof MateIdlModel)) {
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("input not MateRelationStructData"));
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
        to.setMateRelation(C382040Erf.LIZ(((MateIdlModel) from).getStatus()));
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        return unit;
    }
}

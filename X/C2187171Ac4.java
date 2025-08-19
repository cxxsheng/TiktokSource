package X;

import com.bytedance.ies.logic.model.api.request.ProfileNaviUserConfigUpdaterRequest;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ac4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187171Ac4 {
    public static Single LIZ(C2187231AcA param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return ProfileNaviUserConfigUpdaterRequest.LIZ.updateUserConfig(param.LIZ, param.LIZIZ, param.LIZJ, param.LIZLLL, param.LJ, Integer.valueOf(!C2317381Fgb.LIZ ? 1 : 0), param.LJFF, param.LJI);
    }
}

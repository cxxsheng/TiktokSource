package X;

import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1795406tp {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(IBaseUser iUser) {
        IBaseUseHonor userHonor;
        Intrinsics.checkNotNullParameter(iUser, "iUser");
        if (iUser.getUserHonor() == null || (userHonor = iUser.getUserHonor()) == null || userHonor.getLevel() != 0) {
            return 0;
        }
        return 1;
    }
}

package X;

import com.ss.android.ugc.aweme.userservice.UserService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556160Lkp {
    public static final IUserService LIZ;
    public static final String LIZIZ;
    public static final String[] LIZJ;

    static {
        IUserService iUserServiceLJJLIIIJ = UserService.LJJLIIIJ();
        Intrinsics.checkNotNullExpressionValue(iUserServiceLJJLIIIJ, "getService(...)");
        LIZ = iUserServiceLJJLIIIJ;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZIZ = string;
        LIZJ = new String[]{string};
    }
}

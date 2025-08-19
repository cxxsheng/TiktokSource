package X;

import android.content.Context;
import com.aweme.account.qqauth.QQAuth;
import com.bytedance.iac.iacGen.api.IaC;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IGX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGX {
    public static C0IG7 LIZ;

    public static C0IG7 LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0IG7 c0ig7 = LIZ;
        if (c0ig7 == null) {
            new QQAuth();
            C0VXD.LIZ(IaC.INSTANCE).LIZ().LIZ.getClass();
            C0IG7 c0ig7LIZJ = C0IG7.LIZJ(context, "1105602870");
            C0IG7.LJI();
            LIZ = c0ig7LIZJ;
            Intrinsics.checkNotNull(c0ig7LIZJ);
            return c0ig7LIZJ;
        }
        return c0ig7;
    }
}

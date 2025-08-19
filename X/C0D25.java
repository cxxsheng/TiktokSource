package X;

import android.content.Context;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D25, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D25 {
    public static final C0D25 LIZ = new C0D25();
    public static final long LIZIZ;
    public static final long LIZJ;

    static {
        C0D23.LIZ.getClass();
        LIZIZ = C0D23.LIZ().LIZIZ();
        LIZJ = C0D23.LIZ().LIZ();
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
        if (iShoppingPerfOptService != null) {
            iShoppingPerfOptService.requestBlockGc(context, 1000L);
        }
    }
}

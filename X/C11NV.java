package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11NV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NV {
    public static Context LIZ;

    public static Context LIZ() {
        if (C19533811Nt.LJII() && LIZ != null) {
            C11LO.LIZ("GameCP_ContextOpt", "使用初始化时context");
            Context context = LIZ;
            Intrinsics.checkNotNull(context);
            return context;
        }
        C11LO.LIZ("GameCP_ContextOpt", "使用原逻辑context");
        Context contextLIZ = C11XO.LIZ();
        Intrinsics.checkNotNullExpressionValue(contextLIZ, "getContext(...)");
        return contextLIZ;
    }
}

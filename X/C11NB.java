package X;

import android.content.Context;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11NB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NB {
    public static Context LIZ;

    public static Context LIZ() {
        if (C19533711Ns.LJI() && LIZ != null) {
            Context context = LIZ;
            Intrinsics.checkNotNull(context);
            return context;
        }
        Context context2 = GlobalInfo.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return context2;
    }
}

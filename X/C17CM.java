package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.revlink.api.ILinkService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CM {
    public static final boolean LIZIZ(Context context) {
        Activity activityLIZ;
        if (context == null || (activityLIZ = C1295704vQ.LIZ(context)) == null || (activityLIZ.getWindow().getAttributes().flags & 1024) != 0) {
            return false;
        }
        return true;
    }

    public static final int LIZ(Context context, boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(C21034117Cu.LIZ, "<this>");
        if (z2) {
            i = C1503405np.LIZ;
        } else {
            i = 0;
        }
        return C17FL.LIZ(context, z, i);
    }

    public static final boolean LIZJ(boolean z, boolean z2, boolean z3) {
        return ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getMultiAnchorService().LJ().LIZ(z, z2, z3);
    }
}

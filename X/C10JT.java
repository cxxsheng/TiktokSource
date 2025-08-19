package X;

import android.content.Context;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10JT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10JT {
    public static C10JU LIZ;

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPadUIService.Companion companion = IPadUIService.LIZ;
        if (companion.getInstance().LJ().LIZJ() == 0) {
            return false;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        int i = DuxWindowAdaptManager.LJII(context).LIZJ;
        int i2 = DuxWindowAdaptManager.LJII(context).LIZLLL;
        int iLIZ = DCPadHelper.LIZ(context);
        if (companion.getInstance().LJ().LIZJ() == 1) {
            if (i >= i2 && iLIZ > 2) {
                return true;
            }
        } else if (iLIZ > 2) {
            return true;
        }
        return false;
    }
}

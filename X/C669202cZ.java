package X;

import android.content.Context;
import com.ss.android.common.util.ToolUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02cZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C669202cZ {
    public static void LIZ(Context context, String from) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        if (ToolUtils.isMainProcess(context)) {
            System.out.print((Object) "LoadReparoRemotePatchTask....");
            C1G7A.LIZ().LJ();
        }
    }
}

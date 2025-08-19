package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JA2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JA2 {
    @JvmStatic
    public static void LIZ(Context context, String errMsg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        DuxToast.showText(context, errMsg, 17, 0, 0, 0, 0);
    }
}

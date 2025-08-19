package X;

import android.content.Context;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08XN, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08XN {
    public static DuxBasicPanel LIZ;

    public static void LIZ(Context context, String str, boolean z) {
        if (z) {
            String string = context.getString(R.string.__res_0x7f113e18);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            C1034740cvN.LIZJ(str, string, "close");
        } else {
            String string2 = context.getString(R.string.__res_0x7f113e1c);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            C1034740cvN.LIZJ(str, string2, "close");
        }
    }
}

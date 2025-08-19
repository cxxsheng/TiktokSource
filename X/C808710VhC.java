package X;

import android.content.Context;
import com.ss.android.ugc.vcd.IVcdApi;
import com.ss.android.ugc.vcd.Vcd;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0VhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808710VhC {
    @JvmStatic
    public static final void LIZ(Context context, Integer num) {
        IVcdApi iVcdApiLIZ = Vcd.LIZ();
        if (num != null) {
            num.intValue();
        }
        iVcdApiLIZ.LJ(context);
    }
}

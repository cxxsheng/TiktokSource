package X;

import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686070Qos {
    public static String LIZ() {
        String quickShootTabName = C2317371Fga.LJIIIIZZ.getQuickShootTabName();
        if (quickShootTabName == null || quickShootTabName.length() == 0) {
            String string = C2317371Fga.LIZ.getString(R.string.__res_0x7f1121f1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return quickShootTabName;
    }
}

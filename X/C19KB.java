package X;

import Y.AObjectS135S0000000_44;
import android.os.Build;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.19KB, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19KB {
    public static final boolean LIZ = ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(7))).booleanValue();

    public static boolean LIZ() {
        int i;
        if ((C709802j7.LIZ().matches("[\\w|.]*:miniappX") || C709802j7.LIZ().matches("[\\w|.]*:minigame\\d+")) && (i = Build.VERSION.SDK_INT) > 23 && i < 26) {
            return true;
        }
        return false;
    }
}

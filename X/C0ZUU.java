package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ZUU, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZUU {
    @JvmStatic
    public static final boolean LIZ() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (LIZ() && LIZJ()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        int i;
        Configuration configuration;
        Configuration configuration2;
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        if (resourcesLJIJI != null && (configuration2 = resourcesLJIJI.getConfiguration()) != null) {
            i = configuration2.orientation;
        } else {
            i = 1;
        }
        if (LIZ()) {
            Resources resourcesLJIJI2 = C1621630sBy.LJIJI();
            if (resourcesLJIJI2 != null && (configuration = resourcesLJIJI2.getConfiguration()) != null && configuration.orientation == 2) {
                return true;
            }
            return false;
        }
        if (i == 0) {
            return true;
        }
        return false;
    }
}

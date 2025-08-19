package androidx.core.os;

import X.C1776130wDA;
import android.os.Build;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;

/* loaded from: classes30.dex */
public final class BuildCompat {
    @Deprecated(message = "Android Q is a finalized release and this method is no longer necessary. It will be removed in a future release of this library. Instead, use `Build.VERSION.SDK_INT >= 29`.", replaceWith = @ReplaceWith(expression = "android.os.Build.VERSION.SDK_INT >= 29", imports = {}))
    @JvmStatic
    public static final boolean isAtLeastQ() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    static {
        new BuildCompat();
        if (Build.VERSION.SDK_INT >= 30) {
            C1776130wDA.LIZ.LIZ(30);
            C1776130wDA.LIZ.LIZ(31);
            C1776130wDA.LIZ.LIZ(33);
            C1776130wDA.LIZ.LIZ(1000000);
        }
    }
}

package X;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330990CrW {
    public static int LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((UIUtils.getScreenWidth(context) * 1.0f) / 1.5f);
    }

    public static int LIZJ(Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = C330900CrN.LJIIL;
        if (num != null) {
            return num.intValue();
        }
        int dimensionPixelOffset = PluginResourcesKt.pluginResources(context).getDimensionPixelOffset(R.dimen.__res_0x7f0702c4);
        C330900CrN.LJIIL = Integer.valueOf(dimensionPixelOffset);
        return dimensionPixelOffset;
    }

    public static int LIZIZ(Context context) {
        return (((int) ((UIUtils.getScreenWidth(context) - C357840Dtj.LIZ(44)) / 3.0f)) * 2) + C357840Dtj.LIZ(6);
    }
}

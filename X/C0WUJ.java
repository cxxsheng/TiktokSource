package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WUJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WUJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String orientation) {
        String str;
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOrientation to ");
        sb.append(orientation);
        sb.append(" && ");
        sb.append(i);
        LogUtil.LIZ("OrientationManager", StringBuilderCache.release(sb));
        WorldActivity worldActivity = C12R8.LIZJ;
        if (worldActivity == null) {
            LogUtil.LIZ("OrientationManager", "setOrientation abort, worldActivity=null");
            return;
        }
        if (worldActivity.isFinishing()) {
            LogUtil.LIZ("OrientationManager", "setOrientation abort, activity is finishing");
            return;
        }
        WorldActivity worldActivity2 = C12R8.LIZJ;
        if (worldActivity2 != null && (resources = worldActivity2.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        if (Intrinsics.areEqual(orientation, str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setOrientation abort, curOrientation=");
            sb2.append(str);
            sb2.append(", orientation=");
            sb2.append(orientation);
            LogUtil.LIZ("OrientationManager", StringBuilderCache.release(sb2));
            return;
        }
        if (i != -1) {
            WorldActivity worldActivity3 = C12R8.LIZJ;
            if (worldActivity3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(worldActivity3, i);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setOrientation success: _lastOrientationInt=");
            sb3.append(i);
            LogUtil.LIZ("OrientationManager", StringBuilderCache.release(sb3));
        }
    }
}

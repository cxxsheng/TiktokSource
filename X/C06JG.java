package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;

/* renamed from: X.06JG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06JG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Configuration configuration) {
        if (configuration == null || FoldScreenUtils.LIZJ(configuration) != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Context context) {
        Configuration configuration;
        Resources resources;
        Resources resources2;
        if (context == null || (resources2 = context.getResources()) == null || (configuration = resources2.getConfiguration()) == null) {
            Context contextLJI = C1621630sBy.LJI();
            if (contextLJI != null && (resources = contextLJI.getResources()) != null) {
                configuration = resources.getConfiguration();
            } else {
                configuration = null;
            }
        }
        if (configuration == null || FoldScreenUtils.LIZJ(configuration) != 0) {
            return false;
        }
        return true;
    }
}

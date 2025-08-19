package X;

import android.content.Context;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Z8X, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8X {
    @JvmStatic
    public static final boolean LIZ(Context context) {
        if (context == null) {
            return TiktokSkinHelper.isNightMode();
        }
        int i = C898950Z8g.LIZ;
        if (!SearchVideoCardPerformanceOptimize.LIZ() ? SettingsManager.getInstance().getIntValue("search_skin_optimize", 1) == 1 : C898950Z8g.LIZ == 1) {
            if (context == context.getApplicationContext() || context == AppContextManager.INSTANCE.getApplicationContext()) {
                return TiktokSkinHelper.isNightMode();
            }
        }
        if ((context.getResources().getConfiguration().uiMode & 48) != 32) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZIZ(Context context, Integer num) {
        if (num != null) {
            if (num.intValue() == 32) {
                return true;
            }
            return false;
        }
        return LIZ(context);
    }
}

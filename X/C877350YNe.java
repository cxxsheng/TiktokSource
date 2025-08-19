package X;

import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877350YNe {
    @JvmStatic
    public static final boolean LIZIZ(int i) {
        if (i == 0) {
            return TiktokSkinHelper.isNightMode();
        }
        if (i == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LIZ(int i, int i2, int i3) {
        Resources resources = AppContextManager.INSTANCE.getApplicationContext().getResources();
        if (!LIZIZ(i)) {
            i2 = i3;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i2);
    }
}

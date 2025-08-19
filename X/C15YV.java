package X;

import android.content.Context;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15YV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YV {
    public static int LIZJ() {
        return ((C20580615Yj) EComABUtils.getLiveSettingValue("flash_create_config", C15YU.LJIJ)).LIZ();
    }

    public static int LIZLLL() {
        return ((C20580615Yj) EComABUtils.getLiveSettingValue("flash_create_config", C15YU.LJIJ)).LIZIZ();
    }

    public static String LIZ(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j == 9999) {
            return PluginResourcesKt.string(context, R.string.__res_0x7f11281e);
        }
        return PluginResourcesKt.string(context, R.string.__res_0x7f112816, Long.valueOf(j));
    }

    public static long LIZIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        long j = 0;
        if (str == null) {
            return 0L;
        }
        if (Intrinsics.areEqual(str, PluginResourcesKt.string(context, R.string.__res_0x7f11281e))) {
            return 9999L;
        }
        try {
            j = Long.parseLong(new Regex("[^0-9]").replace(str, ""));
            return j;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.bro.ui.fla.liv275", "con1dep5daystr2tdaynum1", "java/lang/Throwable", ProfileManager.VERSION);
            return j;
        }
    }

    public static int LJ(int i, String str) {
        if (str != null) {
            try {
                String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
                if (string != null) {
                    return (int) (Double.parseDouble(string) * i);
                }
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.fla.liv275", "tnum1", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }
}

package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847820X7p {
    public static Context LIZ;
    public static Context LIZIZ;

    public static Context LJ(Context context) {
        Context context2 = LIZ;
        if (context2 != null && (context2.getResources().getConfiguration().uiMode & 48) == 16) {
            return context2;
        }
        Context contextLIZ = ThemeHelperKt.LIZ(context);
        LIZ = contextLIZ;
        return contextLIZ;
    }

    public static Context LJFF(Context context) {
        Context context2 = LIZIZ;
        if (context2 != null && (context2.getResources().getConfiguration().uiMode & 48) == 32) {
            return context2;
        }
        Context contextLIZIZ = ThemeHelperKt.LIZIZ(context);
        LIZIZ = contextLIZIZ;
        return contextLIZIZ;
    }

    public static int LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJ(context), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.the.the2", "gligcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            ToolsExtKt.LIZ("Try Resources.NotFoundException error occur");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ThemeHelperKt.LIZ(context), i);
        }
    }

    public static Drawable LIZIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return ContextCompat.getDrawable(LJ(context), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.the.the2", "gligdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            ToolsExtKt.LIZ("Try Resources.NotFoundException error occur");
            return ContextCompat.getDrawable(ThemeHelperKt.LIZ(context), i);
        }
    }

    public static int LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJFF(context), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.the.the2", "gnigcol", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            ToolsExtKt.LIZ("Try Resources.NotFoundException error occur");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ThemeHelperKt.LIZIZ(context), i);
        }
    }

    public static Drawable LIZLLL(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return ContextCompat.getDrawable(LJFF(context), i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.the.the2", "gnigdra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            ToolsExtKt.LIZ("Try Resources.NotFoundException error occur");
            return ContextCompat.getDrawable(ThemeHelperKt.LIZIZ(context), i);
        }
    }
}

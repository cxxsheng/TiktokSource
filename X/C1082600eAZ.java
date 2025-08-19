package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eAZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082600eAZ {
    public static final Drawable LIZ(InterfaceC1082610eAa interfaceC1082610eAa, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (interfaceC1082610eAa == null) {
                return ContextCompat.getDrawable(context, i);
            }
            if (interfaceC1082610eAa.LIZ()) {
                return C847820X7p.LIZIZ(context, i);
            }
            if (interfaceC1082610eAa.LIZIZ()) {
                return C847820X7p.LIZLLL(context, i);
            }
            return ContextCompat.getDrawable(context, i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.ut.ShareThemeExtKt", "grea1dra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            ToolsExtKt.LIZ("Try Resources.NotFoundException error occur");
            return ContextCompat.getDrawable(context, i);
        }
    }

    public static final int LIZIZ(C1082370eAC c1082370eAC, Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (c1082370eAC == null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
            }
            if (c1082370eAC.LJIILLIIL) {
                return C847820X7p.LIZ(i, context);
            }
            if (c1082370eAC.LJIIZILJ) {
                return C847820X7p.LIZJ(i, context);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.ut.ShareThemeExtKt", "getRealResInt", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            ToolsExtKt.LIZ("Try Resources.NotFoundException error occur");
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
        }
    }
}

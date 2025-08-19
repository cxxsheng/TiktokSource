package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ZP9, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZP9 {
    @JvmStatic
    public static final int LIZLLL() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
    }

    @JvmStatic
    public static final int LJ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels;
    }

    public static float LIZ(float f) {
        return (f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f;
    }

    public static int LIZIZ(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static Drawable LIZJ(int i) {
        Context context;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService == null || (context = iLivePlayerHostServiceHostService.context()) == null || context.getResources() == null) {
            return null;
        }
        return context.getResources().getDrawable(i);
    }
}

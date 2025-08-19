package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.statusbar.StatusBarInfoType;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1503405np {
    public static int LIZ;
    public static final boolean LIZIZ = new SettingKey<Boolean>() { // from class: X.05nq
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();
    public static boolean LIZJ = false;
    public static int LIZLLL = 0;

    public static boolean LIZJ() {
        IHostContext iHostContextAppContext;
        if (new SettingKey<Boolean>() { // from class: X.05nr
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ == null || (iHostContextAppContext = c1486130ofQ.appContext()) == null) {
                return false;
            }
            return iHostContextAppContext.isTransparentStatusBar();
        }
        if (LIZ != 0) {
            return false;
        }
        return true;
    }

    public static int LIZ(Context context) {
        int dimensionPixelSize = 0;
        if (context == null) {
            return 0;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        C071K.LIZJ.LIZ();
        C071K.LIZ(dimensionPixelSize, StatusBarInfoType.STATUSBAR_HEIGHT);
        return dimensionPixelSize;
    }

    public static void LIZIZ(Activity activity) {
        if (activity != null && !DigHoleScreenUtil.LIZIZ(activity, false, false)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(activity.getWindow(), 1024, 1024);
            activity.getWindow().setStatusBarColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.transparent));
            C071K.LIZJ.LIZ();
            C071K.LIZ(0, StatusBarInfoType.HIDE_STATUSBAR);
        }
    }
}

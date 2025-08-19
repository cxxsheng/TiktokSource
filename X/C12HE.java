package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12HE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HE {
    public final String LIZ() {
        return AppContextManager.INSTANCE.getStringAppName();
    }

    public final String LIZIZ() {
        return AppContextManager.getApiHost().API_HOST_I_SNSSDK;
    }

    public final String LJ() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    public final Context LJFF() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public final String LIZJ() {
        return String.valueOf(AppContextManager.INSTANCE.getAppId());
    }

    public final String LIZLLL() {
        return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    public final String LJI() {
        String strLIZJ = C459410HtA.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCpuAbi(...)");
        return strLIZJ;
    }

    public final String LJII() {
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            return "";
        }
        return strTryGetDeviceId;
    }

    public final String LJIIIIZZ() {
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
        return strCurrentSkinName;
    }
}

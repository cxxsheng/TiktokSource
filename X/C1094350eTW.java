package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094350eTW {
    public static ShareQrCodeParams LIZ(int i) {
        Object obj;
        ShareQrCodeParams shareQrCodeParams;
        Field declaredField;
        String str = QrCodeSharePlatformAction.f.getValue().get(String.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Intrinsics.checkNotNull(str);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && (declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("INSTANCE")) != null) {
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
            } else {
                obj = null;
            }
            if (obj instanceof ShareQrCodeParams) {
                shareQrCodeParams = (ShareQrCodeParams) obj;
            } else {
                shareQrCodeParams = null;
            }
            CrashlyticsWrapper.log(4, "QrCodeSharePlatformAction", "获取到params：" + shareQrCodeParams);
            return shareQrCodeParams;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.act1.qrc13", "gqrcodp", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "QrCodeSharePlatformAction", "获取异常,报错信息如下：" + th.getMessage());
            return null;
        }
    }
}

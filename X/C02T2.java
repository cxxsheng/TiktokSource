package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharefeed.AwemeSharePlatformManager;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.lang.reflect.Constructor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02T2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02T2 {
    public static final /* synthetic */ int LIZ = 0;

    public static ShareChannelModel LIZ(String key) {
        Object objNewInstance;
        Constructor constructor;
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) ((Map) AwemeSharePlatformManager.LIZ.getValue()).get(key);
        if (TextUtils.isEmpty(str)) {
            IMLog.i("Share panel getChannelModel channelPath empty");
            return null;
        }
        try {
            Intrinsics.checkNotNull(str);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && (constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(new Class[0])) != null) {
                objNewInstance = constructor.newInstance(new Object[0]);
            } else {
                objNewInstance = null;
            }
            if (!(objNewInstance instanceof ShareChannelModel)) {
                return null;
            }
            return (ShareChannelModel) objNewInstance;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha27.sha133", "gcha2mod", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.i(O.C("Share panel getChannelModel channelPath e=", th.getMessage(), ", channelPath=", str));
            return null;
        }
    }
}

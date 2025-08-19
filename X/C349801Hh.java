package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.ClientUploadRouterModel;

@SettingsKey("creative_client_upload_router_setting")
/* renamed from: X.01Hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C349801Hh {
    public static ClientUploadRouterModel LIZ() {
        try {
            return (ClientUploadRouterModel) SettingsManager.getInstance().getValue("creative_client_upload_router_setting", ClientUploadRouterModel.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.up.spe16.cli24", "gcliuprou1mod", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}

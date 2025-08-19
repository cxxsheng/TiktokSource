package X;

import android.media.AudioManager;
import android.telecom.TelecomManager;
import androidx.core.content.ContextCompat;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelecomManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823620xRl {
    public static boolean LIZ() {
        TelecomManager telecomManager;
        XQContext xQContext = XQContext.INSTANCE;
        boolean zBooleanValue = false;
        if (ContextCompat.checkSelfPermission(xQContext.getContextSecurity(), "android.permission.READ_PHONE_STATE") == 0) {
            try {
                Object systemService = xQContext.getContextSecurity().getSystemService("telecom");
                if ((systemService instanceof TelecomManager) && (telecomManager = (TelecomManager) systemService) != null) {
                    Boolean boolIsInCall = TelecomManagerEntry.Companion.isInCall(telecomManager, TokenCert.Companion.with("bpea-bpea_device_telecom_av_call"));
                    if (boolIsInCall == null) {
                        return false;
                    }
                    zBooleanValue = boolIsInCall.booleanValue();
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.com.pho11.tel5", "isinphocal", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Object systemService2 = XQContext.INSTANCE.getContextSecurity().getSystemService("audio");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        if (((AudioManager) systemService2).getMode() == 2) {
            return true;
        }
        return zBooleanValue;
    }
}

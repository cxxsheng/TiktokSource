package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("aweme_recorder_lynx_schema")
/* renamed from: X.016h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3212016h {

    @Group
    public static final C1FHF LIZ = new C1FHF();

    @JvmStatic
    public static final C1FHF LIZ() {
        C1FHF c1fhf;
        try {
            c1fhf = (C1FHF) SettingsManager.getInstance().getValueSafely("aweme_recorder_lynx_schema", C1FHF.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.dy.set.lyn107", "grec9lycha2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (c1fhf == null) {
            return new C1FHF();
        }
        return c1fhf;
    }
}

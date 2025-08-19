package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("ec_ai_search_config")
/* renamed from: X.0ISH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISH {

    @Group(isDefault = true, value = "default")
    public static final C0ISI LIZ;
    public static final C0ISI LIZIZ;

    static {
        C0ISI c0isi = new C0ISI(3, 6, 30);
        LIZ = c0isi;
        try {
            C0ISI c0isi2 = (C0ISI) SettingsManager.getInstance().getValueSafely("ec_ai_search_config", C0ISI.class, c0isi);
            if (c0isi2 != null) {
                c0isi = c0isi2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ai.set1.ECAiSearchRetrySettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            c0isi = LIZ;
        }
        LIZIZ = c0isi;
    }
}

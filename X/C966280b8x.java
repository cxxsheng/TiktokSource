package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.router.ProxySchemaSettingsKt;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("router_proxy_setting")
/* renamed from: X.0b8x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966280b8x {

    @Group
    public static final C966290b8y LIZ = new C966290b8y("sslocal://router/proxy?_proxy_id_=luckycat_task_page", ProxySchemaSettingsKt.LIZ, ProxySchemaSettingsKt.LIZIZ, ProxySchemaSettingsKt.LIZJ);

    public static C966290b8y LIZ() {
        C966290b8y c966290b8y;
        try {
            c966290b8y = (C966290b8y) SettingsManager.getInstance().getValueSafely("router_proxy_setting", C966290b8y.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ro.pro154", "g", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c966290b8y != null) {
            return c966290b8y;
        }
        Result.m1866constructorimpl(null);
        return new C966290b8y("sslocal://router/proxy?_proxy_id_=luckycat_task_page", ProxySchemaSettingsKt.LIZ, ProxySchemaSettingsKt.LIZIZ, ProxySchemaSettingsKt.LIZJ);
    }
}

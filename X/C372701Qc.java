package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

@SettingsKey("timon_media_observer")
/* renamed from: X.01Qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372701Qc {
    public static final /* synthetic */ int LIZ = 0;

    public static C1244510iNi LIZ() {
        C1244510iNi c1244510iNi = (C1244510iNi) C385001Uv.LJ("ab_repo_cold_boot").LJII("timon_media_observer", "com/ss/android/ugc/aweme/TimonMediaObserverSetting", C1244510iNi.class, null, "ExpGroup2");
        if (c1244510iNi == null) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            return new C1244510iNi(false, true, true, true, true, true, true, false);
        }
        return c1244510iNi;
    }
}

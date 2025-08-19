package X;

import androidx.core.view.ViewCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.cutsame.prepare.FeatureConfig;
import com.bytedance.ies.cutsame.prepare.VECompileBpsConfig;
import com.bytedance.ies.cutsame.prepare.VEConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("cutsame_veconfig")
/* renamed from: X.0RkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708700RkH {
    static {
        new VEConfig(true, 30, 35, new VECompileBpsConfig(ViewCompat.MEASURED_STATE_TOO_SMALL, 10485760, false), 10000000, "high", new FeatureConfig(40, 3686400));
    }

    public static VEConfig LIZ() {
        try {
            Object value = SettingsManager.getInstance().getValue("cutsame_veconfig", VEConfig.class);
            Intrinsics.checkNotNull(value);
            return (VEConfig) value;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.set.cut21", "va", "java/lang/Throwable", ProfileManager.VERSION);
            return new VEConfig(true, 30, 35, new VECompileBpsConfig(ViewCompat.MEASURED_STATE_TOO_SMALL, 10485760, false), 10000000, "high", new FeatureConfig(40, 3686400));
        }
    }
}

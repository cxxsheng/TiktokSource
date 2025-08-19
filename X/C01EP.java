package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("disable_splash_task_downgrade")
/* renamed from: X.01EP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01EP {
    static {
        new C01EP();
    }

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("disable_splash_task_downgrade", SettingsManager.getInstance().getBooleanValue("disable_splash_task_downgrade", false));
    }
}

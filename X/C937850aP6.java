package X;

import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C937850aP6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SettingIncStrategy.IncScene.values().length];
        try {
            iArr[SettingIncStrategy.IncScene.COLD_LAUNCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.upd.SettingIncStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SettingIncStrategy.IncScene.FRONTIER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.set.v2.upd.SettingIncStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

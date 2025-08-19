package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;

/* renamed from: X.0W49, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0W49 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PushSettingHelper.ReceiveType.values().length];
        try {
            iArr[PushSettingHelper.ReceiveType.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemForShortcut$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushSettingHelper.ReceiveType.ONLY_FOLLOWEE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemForShortcut$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushSettingHelper.ReceiveType.ONLY_FRIEND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemForShortcut$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushSettingHelper.ReceiveType.NONE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemForShortcut$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

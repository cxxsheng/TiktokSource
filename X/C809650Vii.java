package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Vii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C809650Vii {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuxAvatar.AvatarSize.values().length];
        try {
            iArr[DuxAvatar.AvatarSize.DP_24.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatar.AvatarSize.DP_32.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatar.AvatarSize.DP_36.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatar.AvatarSize.DP_40.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatar.AvatarSize.DP_48.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatar.AvatarSize.DP_56.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatar.AvatarSize.DP_64.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DuxAvatar.AvatarSize.DP_72.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        DuxAvatar.IconType.values();
        try {
            DuxAvatar.IconType.LOGO.ordinal();
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            DuxAvatar.IconType.ONLINE.ordinal();
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.du.ava.DuxAvatar$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}

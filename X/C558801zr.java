package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.01zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public /* synthetic */ class C558801zr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShortcutPermissionStatus.values().length];
        try {
            iArr[ShortcutPermissionStatus.GRANTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.cla3.br.pin_shortcut.ClassroomHasShortcutPermissionMethodIDL$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShortcutPermissionStatus.UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.cla3.br.pin_shortcut.ClassroomHasShortcutPermissionMethodIDL$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

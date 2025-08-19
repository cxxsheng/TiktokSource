package X;

import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ShortcutResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C442130HFg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShortcutResultCallback.ShortcutError.values().length];
        try {
            iArr[ShortcutResultCallback.ShortcutError.FEATURE_UNSUPPORTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.cp.im.ha.sho2.ApiCheckShortcutHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

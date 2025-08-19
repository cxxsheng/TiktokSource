package X;

import com.bytedance.android.livesdk.chatroom.ui.framework.base.IComponentScheduler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.05v5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1548405v5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IComponentScheduler.LoadMode.values().length];
        try {
            iArr[IComponentScheduler.LoadMode.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.ba.CompatComponentScheduler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IComponentScheduler.LoadMode.PREVIEW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ui.fra1.ba.CompatComponentScheduler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

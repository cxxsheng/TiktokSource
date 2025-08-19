package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.component.digg.DiggAction;

/* renamed from: X.0ULu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final /* synthetic */ class C775070ULu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DiggAction.values().length];
        try {
            iArr[DiggAction.DIGG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.com3.dig1.DiggActionKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DiggAction.UNDIGG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.q.com3.dig1.DiggActionKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

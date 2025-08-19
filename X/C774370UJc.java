package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.sub.emoji.IXEmojiBiz$LongClickOption;

/* renamed from: X.0UJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774370UJc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IXEmojiBiz$LongClickOption.values().length];
        try {
            iArr[IXEmojiBiz$LongClickOption.COLLECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sub.em.XEmojiBiz$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXEmojiBiz$LongClickOption.FORWAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.se.sub.em.XEmojiBiz$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

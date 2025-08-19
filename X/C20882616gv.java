package X;

import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public /* synthetic */ class C20882616gv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RandomMatchCheckSource.values().length];
        try {
            iArr[RandomMatchCheckSource.PKUserListFragment.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.randompkcheck.RandomCheckLogger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RandomMatchCheckSource.MultiPKUserListFragment.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.pk.randompkcheck.RandomCheckLogger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RandomMatchCheckSource.Setting.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.rev.im.pk.randompkcheck.RandomCheckLogger$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

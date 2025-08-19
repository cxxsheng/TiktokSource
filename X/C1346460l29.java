package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.player.component.holders.LoadingPlaceHolder;

/* renamed from: X.0l29, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1346460l29 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadingPlaceHolder.StatusType.values().length];
        try {
            iArr[LoadingPlaceHolder.StatusType.EMPTY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.pl.com3.hol1.LoadingPlaceHolder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadingPlaceHolder.StatusType.NET_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mem1.pl.com3.hol1.LoadingPlaceHolder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

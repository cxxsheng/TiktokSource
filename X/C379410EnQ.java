package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.internal.model.SyncRequestType;

/* renamed from: X.0EnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C379410EnQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SyncRequestType.values().length];
        try {
            iArr[SyncRequestType.Single.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.in.deb.UserCenterTableDataFragment$showMoreDialog$1$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SyncRequestType.Multiple.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.use.in.deb.UserCenterTableDataFragment$showMoreDialog$1$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

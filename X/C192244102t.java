package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;

/* renamed from: X.102t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C192244102t {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AddButtonType.values().length];
        try {
            iArr[AddButtonType.ADD_FOLLOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.mat1.pro4.FamiliarFeedMateCardProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AddButtonType.ADD_FRIEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.big.mat1.pro4.FamiliarFeedMateCardProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

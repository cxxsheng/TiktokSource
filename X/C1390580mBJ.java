package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;

/* renamed from: X.0mBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public /* synthetic */ class C1390580mBJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CKBeautyUIChangeType.values().length];
        try {
            iArr[CKBeautyUIChangeType.LIST_CHANGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bea.v.InfiniBeautyPanelView$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CKBeautyUIChangeType.SELECT_ITEM_CHANGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.bea.v.InfiniBeautyPanelView$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

package X;

import com.bytedance.bdp.app.interactgame.biz.ui.button.NativeViewManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1796350wjm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NativeViewManager.NativeViewError.values().length];
        try {
            iArr[NativeViewManager.NativeViewError.OPERATE_TYPE_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.api.OperateInteractiveButtonApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NativeViewManager.NativeViewError.VIEW_ID_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.int4.biz.api.OperateInteractiveButtonApiHandler$handleApi$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

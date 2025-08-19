package X;

import com.bytedance.android.ec.store.view.ECShopVideoView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C613500Nv7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECShopVideoView.ScaleType.values().length];
        try {
            iArr[ECShopVideoView.ScaleType.FIT_CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECRemoteVideoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECShopVideoView.ScaleType.CENTER_CROP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.sto.v.ECRemoteVideoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

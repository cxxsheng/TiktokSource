package X;

import com.bytedance.android.ec.window.base.view.ECWindowVideoView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C613450Nv2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECWindowVideoView.ScaleType.values().length];
        try {
            iArr[ECWindowVideoView.ScaleType.FIT_CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowRemoteVideoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECWindowVideoView.ScaleType.CENTER_CROP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.v.ECWindowRemoteVideoView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

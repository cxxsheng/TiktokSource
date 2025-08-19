package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.provider.TECameraProviderManager;

/* renamed from: X.0vzQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1767610vzQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TECameraProviderManager.SURFACE_OPERATION.values().length];
        LIZ = iArr;
        try {
            iArr[TECameraProviderManager.SURFACE_OPERATION.REMOVE_SURFACE_TEXTURE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttv2.TECameraBase$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}

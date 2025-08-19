package X;

import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0w6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1772110w6g {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NowSourceType.values().length];
        try {
            iArr[NowSourceType.UploadPicture.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.sho34.NowCameraShootResultKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

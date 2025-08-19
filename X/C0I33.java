package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0I33, reason: invalid class name */
/* loaded from: classes3.dex */
public /* synthetic */ class C0I33 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MediaType.values().length];
        try {
            iArr[MediaType.IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.med4.pre2.in.mai.PreviewView$providePagerViewProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MediaType.VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.med4.pre2.in.mai.PreviewView$providePagerViewProvider$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

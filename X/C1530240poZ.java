package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.preloadv2.cache.PreloadResourceType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0poZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1530240poZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreloadResourceType.values().length];
        try {
            iArr[PreloadResourceType.Template.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.pre12.ut.PreloadHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadResourceType.ExternalJs.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.pre12.ut.PreloadHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadResourceType.Font.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.pre12.ut.PreloadHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadResourceType.DynamicComponent.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.bul.pre12.ut.PreloadHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

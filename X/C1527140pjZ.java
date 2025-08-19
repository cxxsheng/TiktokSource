package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1527140pjZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ResourceType.values().length];
        try {
            iArr[ResourceType.ASSET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.pre1.PreLoadService$preloadImage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

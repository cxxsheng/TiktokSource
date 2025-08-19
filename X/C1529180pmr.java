package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.CacheItemStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1529180pmr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CacheItemStatus.values().length];
        try {
            iArr[CacheItemStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.poo.im.KeyPreRenderPool$preRender$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CacheItemStatus.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.poo.im.KeyPreRenderPool$preRender$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CacheItemStatus.FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.poo.im.KeyPreRenderPool$preRender$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}

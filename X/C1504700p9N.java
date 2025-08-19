package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0p9N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1504700p9N {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[IDLXBridgeMethod.Access.values().length];
        try {
            iArr[IDLXBridgeMethod.Access.PRIVATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.PROTECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.PUBLIC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.SECURE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[KitType.values().length];
        try {
            iArr2[KitType.LYNX.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[KitType.RN.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[KitType.WEB.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.ie.xb.pla.bul.ut.XBridgeBulletIDLTransformer$transform$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1802630wtu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[StorageService.StorageType.values().length];
        LIZ = iArr;
        try {
            iArr[StorageService.StorageType.InnerApp.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StorageService.StorageType.InnerUser.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StorageService.StorageType.InnerPermanent.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[StorageService.StorageType.Developer.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.mi.me.m.sto1.Storage$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}

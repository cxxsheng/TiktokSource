package X;

import com.bytedance.android.livesdk.crash.TombstoneProtos;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Iha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public /* synthetic */ class C2394431Iha {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[TombstoneProtos.MemoryDump.MetadataCase.values().length];
        LIZJ = iArr;
        try {
            iArr[TombstoneProtos.MemoryDump.MetadataCase.ARM_MTE_METADATA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cr.TombstoneProtos$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZJ[TombstoneProtos.MemoryDump.MetadataCase.METADATA_NOT_SET.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.cr.TombstoneProtos$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[TombstoneProtos.Cause.DetailsCase.values().length];
        LIZIZ = iArr2;
        try {
            iArr2[TombstoneProtos.Cause.DetailsCase.MEMORY_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.cr.TombstoneProtos$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[TombstoneProtos.Cause.DetailsCase.DETAILS_NOT_SET.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.cr.TombstoneProtos$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr3 = new int[TombstoneProtos.MemoryError.LocationCase.values().length];
        LIZ = iArr3;
        try {
            iArr3[TombstoneProtos.MemoryError.LocationCase.HEAP.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.cr.TombstoneProtos$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[TombstoneProtos.MemoryError.LocationCase.LOCATION_NOT_SET.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.li.cr.TombstoneProtos$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}

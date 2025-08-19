package X;

import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0z23, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1884560z23 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlcPipelineDraweeControllerBuilder.CacheLevel.values().length];
        LIZ = iArr;
        try {
            iArr[SlcPipelineDraweeControllerBuilder.CacheLevel.FULL_FETCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.SlcPipelineDraweeControllerBuilder$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SlcPipelineDraweeControllerBuilder.CacheLevel.DISK_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.eco.arc.sl.ren.w.fre.SlcPipelineDraweeControllerBuilder$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SlcPipelineDraweeControllerBuilder.CacheLevel.BITMAP_MEMORY_CACHE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.eco.arc.sl.ren.w.fre.SlcPipelineDraweeControllerBuilder$3", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02R1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02R1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String directoryPath) {
        Intrinsics.checkNotNullParameter(directoryPath, "directoryPath");
        if (!StringsKt__StringsJVMKt.startsWith$default(directoryPath, "fresco_", false, 2, null) || directoryPath.length() <= 7) {
            return false;
        }
        return true;
    }

    public static void LIZ(long j, String directoryPath) {
        ImagePipeline imagePipeline;
        Intrinsics.checkNotNullParameter(directoryPath, "directoryPath");
        try {
            if (!LIZIZ(directoryPath)) {
                return;
            }
            String strSubstring = directoryPath.substring(StringsKt__StringsKt.indexOf$default((CharSequence) directoryPath, "fresco_", 0, false, 6, (Object) null) + 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (StringsKt__StringsKt.isBlank(strSubstring) || (imagePipeline = Fresco.getImagePipeline()) == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - (j * 86400000);
            if (Intrinsics.areEqual(strSubstring, "main")) {
                imagePipeline.clearMainDiskCacheByTimestamp(jCurrentTimeMillis);
            } else if (Intrinsics.areEqual(strSubstring, "custom_disk_all")) {
                imagePipeline.clearAllCustomDiskCacheByTimestamp(jCurrentTimeMillis);
            } else {
                imagePipeline.clearCustomDiskCacheByTimestamp(strSubstring, jCurrentTimeMillis);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.sto1.aut3.fre28", "deleteExpiredFiles$storage_release", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}

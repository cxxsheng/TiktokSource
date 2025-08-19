package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518760KFz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("safeDeleteFile ");
        sb.append(str);
        ALogger.i("LiveVEFileUtils", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (!file.exists()) {
                ALogger.i("LiveVEFileUtils", "safeDeleteFile file not exist");
                return;
            }
            boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("safeDeleteFile result = ");
            sb2.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
            ALogger.i("LiveVEFileUtils", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZIZ(String srcPath, String dstPath, Map metadata) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(dstPath, "dstPath");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        try {
            objCreateFailure = Integer.valueOf(VEUtils.setMetaData(srcPath, dstPath, metadata));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.vid.uti.LiveVEFileUtils", "setMetadata", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ALogger.e("LiveVEFileUtils", "setMetadata failed, srcPath = " + srcPath + ", dstPath = " + dstPath + ", metadata = " + metadata);
        }
    }
}

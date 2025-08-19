package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139680fed {
    public static final ConcurrentHashMap<String, C1139690fee> LIZ = new ConcurrentHashMap<>();
    public static final String LIZIZ = "dylite_lottie_file_load";
    public static final String LIZJ = "tag";
    public static final String LIZLLL = "lottie_url";
    public static final String LJ = "lottie_md5";
    public static final String LJFF = "file_name";
    public static final String LJI = "status";
    public static final String LJII = "is_pre_download";
    public static final String LJIIIIZZ = "is_cache_hit";
    public static final String LJIIIZ = "err_stage";
    public static final String LJIIJ = "err_msg";
    public static final String LJIIJJI = "download_duration";
    public static final String LJIIL = "load_duration";
    public static final String LJIILIIL = "total_duration";
    public static final int LJIILJJIL = 1;
    public static final String LJIILL = "download";
    public static final String LJIILLIIL = TrackLoadSettingsAtom.TYPE;

    public static void LIZIZ(String str) {
        C1139690fee c1139690feeRemove = LIZ.remove(str);
        if (c1139690feeRemove != null) {
            String str2 = LIZIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(LIZJ, c1139690feeRemove.LIZIZ);
            eventMapBuilderNewBuilder.appendParam(LIZLLL, c1139690feeRemove.LIZJ);
            eventMapBuilderNewBuilder.appendParam(LJ, c1139690feeRemove.LIZLLL);
            eventMapBuilderNewBuilder.appendParam(LJFF, c1139690feeRemove.LJ);
            eventMapBuilderNewBuilder.appendParam(LJI, c1139690feeRemove.LJFF);
            eventMapBuilderNewBuilder.appendParam(LJII, c1139690feeRemove.LJI);
            eventMapBuilderNewBuilder.appendParam(LJIIIIZZ, c1139690feeRemove.LJII);
            eventMapBuilderNewBuilder.appendParam(LJIIIZ, c1139690feeRemove.LJIIIIZZ);
            eventMapBuilderNewBuilder.appendParam(LJIIJ, c1139690feeRemove.LJIIIZ);
            eventMapBuilderNewBuilder.appendParam(LJIIJJI, c1139690feeRemove.LJIIJ);
            eventMapBuilderNewBuilder.appendParam(LJIIL, c1139690feeRemove.LJIIJJI);
            eventMapBuilderNewBuilder.appendParam(LJIILIIL, SystemClock.elapsedRealtime() - c1139690feeRemove.LIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lottie.LottieFileMobHelper", "com.ss.android.ugc.aweme.lottie.LottieFileMobHelper", "mob", "(Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZJ(String sessionId, String errStage, String errMsg) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        ConcurrentHashMap<String, C1139690fee> concurrentHashMap = LIZ;
        C1139690fee c1139690fee = concurrentHashMap.get(sessionId);
        if (c1139690fee != null) {
            c1139690fee.LJIIIIZZ = errStage;
        }
        C1139690fee c1139690fee2 = concurrentHashMap.get(sessionId);
        if (c1139690fee2 != null) {
            c1139690fee2.LJIIIZ = errMsg;
        }
        C1139690fee c1139690fee3 = concurrentHashMap.get(sessionId);
        if (c1139690fee3 != null) {
            c1139690fee3.LJFF = 0;
        }
        LIZIZ(sessionId);
    }

    public static String LIZ(String tag, String lottieUrl, String lottieMd5, String fileName, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lottieUrl, "lottieUrl");
        Intrinsics.checkNotNullParameter(lottieMd5, "lottieMd5");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append('_');
        sb.append(jElapsedRealtime);
        String strRelease = StringBuilderCache.release(sb);
        LIZ.put(strRelease, new C1139690fee(jElapsedRealtime, tag, lottieUrl, lottieMd5, fileName, z ? 1 : 0, ReportExperiment.REPORT_RANDOM_MAX));
        return strRelease;
    }
}

package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.io.ChunkFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221351Bq6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C2221481BqJ c2221481BqJ) {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("origin_file", c2221481BqJ.LIZIZ.getAbsolutePath());
            jSONObject.put("gkfs_version", c2221481BqJ.LIZ.LIZIZ.LIZ);
            jSONObject.put("header_size", c2221481BqJ.LIZ.LIZIZ.LIZJ);
            jSONObject.put("chunk_count", c2221481BqJ.LIZ.LIZJ.size());
            Iterator<T> it = c2221481BqJ.LIZ.LIZJ.iterator();
            int iLIZIZ = 0;
            int i = 0;
            while (it.hasNext()) {
                i += ((C2221511BqM) it.next()).LIZJ.LJIIIIZZ;
            }
            jSONObject.put("chunk_size", i);
            Iterator<T> it2 = c2221481BqJ.LIZ.LIZJ.iterator();
            while (it2.hasNext()) {
                iLIZIZ += ((C2221511BqM) it2.next()).LIZJ.LIZIZ();
            }
            jSONObject.put("chunk_diluted_size", iLIZIZ);
            jSONObject.put("cdc_stats", c2221481BqJ.LIZJ.LIZ.LIZJ.getCode());
            C2221421BqD c2221421BqD = c2221481BqJ.LIZJ;
            Throwable th = c2221421BqD.LIZ.LIZIZ;
            if (th == null) {
                jSONObject.put("min_size_suppress", c2221421BqD.LIZIZ);
                jSONObject.put("max_size_suppress", c2221481BqJ.LIZJ.LIZJ);
                Iterator<T> it3 = c2221481BqJ.LIZJ.LIZLLL.values().iterator();
                long jLongValue = 0;
                while (it3.hasNext()) {
                    jLongValue += ((Number) it3.next()).longValue();
                }
                jSONObject.put("cdc_chunk_time_cost", jLongValue);
                jSONObject.put("cdc_time_cost", c2221481BqJ.LIZJ.LJFF);
                jSONObject.put("store_stats", c2221481BqJ.LIZLLL.LIZJ.LIZJ.getCode());
                C2221391BqA c2221391BqA = c2221481BqJ.LIZLLL;
                Throwable th2 = c2221391BqA.LIZJ.LIZIZ;
                if (th2 != null) {
                    jSONObject.put("store_error_msg", th2.getMessage() + ", cause:" + th2.getCause());
                } else {
                    jSONObject.put("header_time_cost", c2221391BqA.LIZLLL);
                    jSONObject.put("chunk_time_cost", CollectionsKt___CollectionsKt.sumOfLong(c2221481BqJ.LIZLLL.LJFF.LIZIZ.values()));
                    jSONObject.put("tail_size", c2221481BqJ.LIZLLL.LJIIIIZZ);
                    jSONObject.put("tail_time_cost", c2221481BqJ.LIZLLL.LJII);
                    jSONObject.put("total_time_cost", c2221481BqJ.LIZLLL.LJIIIZ);
                }
            } else {
                jSONObject.put("cdc_error_msg", th.getMessage() + ", cause:" + th.getCause());
            }
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.gkfs.GkFSReporter", "reportFileStoreStats$geckox_noasanRelease", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (Result.m1873isSuccessimpl(obj)) {
            C1559850qaK.LIZJ("geckosdk_gkfs_store_stats", (JSONObject) obj);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        Result.m1872isFailureimpl(obj);
    }

    public static void LIZJ(Throwable th, C2221251Bpw c2221251Bpw, long j) {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            if (th == null) {
                if (c2221251Bpw == null) {
                    jSONObject.put("error_msg", "GkFSChunkTidyInfo is null");
                } else {
                    jSONObject.put("gecko_total_resource_usage", j);
                    jSONObject.put("gkfs_file_count", c2221251Bpw.LJI.LIZ);
                    jSONObject.put("gkfs_chunk_count", c2221251Bpw.LJI.LIZIZ);
                    jSONObject.put("gkfs_chunk_usage", c2221251Bpw.LJI.LIZJ);
                    jSONObject.put("gkfs_total_resource_usage", c2221251Bpw.LJI.LIZLLL);
                    jSONObject.put("gkfs_diluted_resource_usage", c2221251Bpw.LJI.LJ);
                    jSONObject.put("gkfs_tidy_delete_chunk_count", c2221251Bpw.LIZ);
                    jSONObject.put("gkfs_tidy_delete_chunk_size", c2221251Bpw.LIZIZ);
                    jSONObject.put("gkfs_tidy_refs_reduce_chunk_count", c2221251Bpw.LIZJ);
                    jSONObject.put("gkfs_tidy_chunk_indexing_cost", c2221251Bpw.LIZLLL);
                    jSONObject.put("gkfs_tidy_chunk_io_cost", c2221251Bpw.LJ);
                    jSONObject.put("gkfs_tidy_chunk_time_cost", c2221251Bpw.LJFF);
                }
            } else {
                String message = th.getMessage();
                if (message == null) {
                    message = th.toString();
                }
                jSONObject.put("error_msg", message);
            }
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.gkfs.GkFSReporter", "reportGeneralResourceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (Result.m1873isSuccessimpl(obj)) {
            C1559850qaK.LIZJ("geckosdk_gkfs_resource_info", (JSONObject) obj);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        Result.m1872isFailureimpl(obj);
    }

    public static void LIZ(C2221491BqK c2221491BqK, File file, ChunkFrom chunkFrom, C2221511BqM c2221511BqM) throws JSONException {
        Object obj;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.GkFSReporter", "reportChunkReadStats$geckox_noasanRelease", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (c2221491BqK.LIZ) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("source_file", file.getAbsolutePath());
        jSONObject.put("id", c2221511BqM.LIZ.LIZ);
        jSONObject.put("stats", c2221491BqK.LIZJ.getCode());
        Throwable th2 = c2221491BqK.LIZIZ;
        if (th2 != null) {
            jSONObject.put("error_msg", th2.getMessage() + ", cause:" + th2.getCause());
        } else {
            jSONObject.put("from", chunkFrom.getValue());
            jSONObject.put("size", c2221511BqM.LIZJ.LJIIIIZZ);
            jSONObject.put("lock_cost", c2221511BqM.LIZJ.LJFF);
            jSONObject.put("indexing_cost", c2221511BqM.LIZJ.LJ.LJFF);
            jSONObject.put("read_cost", c2221511BqM.LIZJ.LJI);
            jSONObject.put("total_cost", c2221511BqM.LIZJ.LJII);
        }
        Result.m1866constructorimpl(jSONObject);
        obj = jSONObject;
        if (Result.m1873isSuccessimpl(obj)) {
            C1559850qaK.LIZJ("geckosdk_gkfs_chunk_read_stats", (JSONObject) obj);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        Result.m1872isFailureimpl(obj);
    }
}

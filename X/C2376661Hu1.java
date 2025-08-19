package X;

import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.InputStreamReader;
import java.util.ArrayList;

/* renamed from: X.1Hu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376661Hu1<T> implements Converter<TypedInput, ChunkDataStream<T>> {
    public final Gson LIZ;
    public final TypeAdapter<T> LIZIZ;
    public final IThreadPriority LIZJ;

    @Override // com.bytedance.retrofit2.Converter
    public final Object convert(TypedInput typedInput) {
        TypedInput typedInput2 = typedInput;
        final C2375801Hsd c2375801Hsd = new C2375801Hsd(typedInput2.in());
        final String charset = "UTF-8";
        if (typedInput2.mimeType() != null) {
            charset = MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8");
        }
        final ChunkReadingReport chunkReadingReport = new ChunkReadingReport();
        ChunkDataStream chunkDataStream = new ChunkDataStream(new InterfaceC1201110hFi<Object>() { // from class: X.1Hu2
            @Override // X.InterfaceC1201110hFi
            public final void LIZ(ChunkDataStream chunkDataStream2, C1201100hFh c1201100hFh) {
                chunkReadingReport.LIZIZ = System.currentTimeMillis();
                chunkDataStream2.LIZ.i("ZeroCopyChunkedConverter", "start read response");
                IThreadPriority iThreadPriority = this.LIZLLL.LIZJ;
                if (iThreadPriority != null) {
                    iThreadPriority.boostThreadPriority();
                }
                while (true) {
                    try {
                        ChunkReadingReport.Snapshot snapshot = new ChunkReadingReport.Snapshot();
                        snapshot.LIZ = System.currentTimeMillis();
                        C2369901Hj7 c2369901Hj7LIZ = c2375801Hsd.LIZ();
                        snapshot.LIZIZ = System.currentTimeMillis();
                        if (c2369901Hj7LIZ == null) {
                            break;
                        }
                        Object objCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ = this.LIZLLL.LIZIZ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(this.LIZLLL.LIZ.newJsonReader(new InputStreamReader(c2369901Hj7LIZ, charset)));
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        snapshot.LIZLLL = jCurrentTimeMillis;
                        try {
                            snapshot.LIZJ = snapshot.LIZIZ + (c2369901Hj7LIZ.d / 1000000);
                            snapshot.LJFF = jCurrentTimeMillis;
                            snapshot.byteCount = c2369901Hj7LIZ.a;
                            ChunkReadingReport chunkReadingReport2 = chunkReadingReport;
                            synchronized (chunkReadingReport2) {
                                ((ArrayList) chunkReadingReport2.LIZ).add(snapshot);
                            }
                            C1201130hFk c1201130hFk = chunkDataStream2.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("addSnapshot: ");
                            sb.append(snapshot);
                            c1201130hFk.i("ZeroCopyChunkedConverter", StringBuilderCache.release(sb));
                            if (objCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ instanceof ChunkReadingReportSensitive) {
                                ((ChunkReadingReportSensitive) objCom_squareup_wire_ByteStringTypeAdapter__read$___twin___).setChunkReadingReport(chunkReadingReport);
                            }
                            c1201100hFh.onNext(objCom_squareup_wire_ByteStringTypeAdapter__read$___twin___);
                            snapshot.LJ = System.currentTimeMillis();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.a.chunkstreamprediction.n.zerocopy.ZeroCopyChunkedGsonResponseBodyConverter$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                c1201100hFh.onFailed(th);
                                try {
                                    StreamParser.safeClose(c2375801Hsd.LIZ);
                                    IThreadPriority iThreadPriority2 = this.LIZLLL.LIZJ;
                                    if (iThreadPriority2 != null) {
                                        iThreadPriority2.resetThreadPriority();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.a.chunkstreamprediction.n.zerocopy.ZeroCopyChunkedGsonResponseBodyConverter$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                                    return;
                                }
                            } catch (Throwable th3) {
                                try {
                                    StreamParser.safeClose(c2375801Hsd.LIZ);
                                    IThreadPriority iThreadPriority3 = this.LIZLLL.LIZJ;
                                    if (iThreadPriority3 != null) {
                                        iThreadPriority3.resetThreadPriority();
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    CatcherTrace.reportThrowable(th4, "c.b.a.chunkstreamprediction.n.zerocopy.ZeroCopyChunkedGsonResponseBodyConverter$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                                }
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                chunkDataStream2.LIZ.i("ZeroCopyChunkedConverter", "stop read response");
                c1201100hFh.onComplete();
                try {
                    StreamParser.safeClose(c2375801Hsd.LIZ);
                    IThreadPriority iThreadPriority4 = this.LIZLLL.LIZJ;
                    if (iThreadPriority4 != null) {
                        iThreadPriority4.resetThreadPriority();
                    }
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.b.a.chunkstreamprediction.n.zerocopy.ZeroCopyChunkedGsonResponseBodyConverter$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                }
            }
        });
        c2375801Hsd.LIZIZ = chunkDataStream.LIZ;
        return chunkDataStream;
    }

    public C2376661Hu1(Gson gson, TypeAdapter<T> typeAdapter, IThreadPriority iThreadPriority) {
        this.LIZ = gson;
        this.LIZIZ = typeAdapter;
        this.LIZJ = iThreadPriority;
    }
}

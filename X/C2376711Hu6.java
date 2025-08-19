package X;

import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376711Hu6<T> implements Converter<TypedInput, ChunkDataStream<T>> {
    public final Gson LIZ;
    public final TypeAdapter<T> LIZIZ;
    public final IThreadPriority LIZJ;

    @Override // com.bytedance.retrofit2.Converter
    public final Object convert(TypedInput typedInput) {
        TypedInput typedInput2 = typedInput;
        final C1291430jbO c1291430jbO = new C1291430jbO(typedInput2.in());
        final IThreadPriority iThreadPriority = this.LIZJ;
        ChunkDataStream chunkDataStream = new ChunkDataStream(new InterfaceC1201110hFi<byte[]>() { // from class: X.1Hu4
            @Override // X.InterfaceC1201110hFi
            public final void LIZ(ChunkDataStream dataStream, C1201100hFh observer) throws IOException {
                Intrinsics.checkNotNullParameter(dataStream, "dataStream");
                Intrinsics.checkNotNullParameter(observer, "observer");
                c1291430jbO.LIZ();
                C1291430jbO c1291430jbO2 = c1291430jbO;
                if (c1291430jbO2.n != 0) {
                    observer.onComplete();
                    return;
                }
                c1291430jbO2.n = 1;
                c1291430jbO2.c.LIZIZ = System.currentTimeMillis();
                c1291430jbO.b.i("ChunkedInputStream", "start read response");
                try {
                    IThreadPriority iThreadPriority2 = iThreadPriority;
                    if (iThreadPriority2 != null) {
                        iThreadPriority2.boostThreadPriority();
                    }
                    while (true) {
                        ChunkReadingReport.Snapshot snapshot = new ChunkReadingReport.Snapshot();
                        snapshot.LIZ = System.currentTimeMillis();
                        int iLJFF = c1291430jbO.LJFF();
                        if (iLJFF < 0) {
                            break;
                        }
                        byte[] bArr = new byte[iLJFF];
                        C1291430jbO c1291430jbO3 = c1291430jbO;
                        System.arraycopy(c1291430jbO3.f, c1291430jbO3.g, bArr, 0, iLJFF);
                        snapshot.LIZJ = System.currentTimeMillis();
                        c1291430jbO.g += iLJFF;
                        snapshot.byteCount = iLJFF;
                        ChunkReadingReport chunkReadingReport = c1291430jbO.c;
                        synchronized (chunkReadingReport) {
                            ((ArrayList) chunkReadingReport.LIZ).add(snapshot);
                        }
                        c1291430jbO.b.i("ChunkedInputStream", Intrinsics.stringPlus("addSnapshot: ", snapshot));
                        observer.onNext(bArr);
                        snapshot.LJ = System.currentTimeMillis();
                    }
                    c1291430jbO.b.i("ChunkedInputStream", "stop read response");
                    observer.onComplete();
                    try {
                        StreamParser.safeClose(c1291430jbO.a);
                        IThreadPriority iThreadPriority3 = iThreadPriority;
                        if (iThreadPriority3 != null) {
                            iThreadPriority3.resetThreadPriority();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.chunkstreamprediction.n.ChunkedInputStream$asChunkDataStream$chunkDataStream$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.a.chunkstreamprediction.n.ChunkedInputStream$asChunkDataStream$chunkDataStream$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                        observer.onFailed(th2);
                        try {
                            StreamParser.safeClose(c1291430jbO.a);
                            IThreadPriority iThreadPriority4 = iThreadPriority;
                            if (iThreadPriority4 != null) {
                                iThreadPriority4.resetThreadPriority();
                            }
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.a.chunkstreamprediction.n.ChunkedInputStream$asChunkDataStream$chunkDataStream$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        }
                    } catch (Throwable th4) {
                        try {
                            StreamParser.safeClose(c1291430jbO.a);
                            IThreadPriority iThreadPriority5 = iThreadPriority;
                            if (iThreadPriority5 != null) {
                                iThreadPriority5.resetThreadPriority();
                                throw th4;
                            }
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.b.a.chunkstreamprediction.n.ChunkedInputStream$asChunkDataStream$chunkDataStream$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                        }
                        throw th4;
                    }
                }
            }
        });
        C1201130hFk c1201130hFk = chunkDataStream.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1201130hFk, "chunkDataStream.logger");
        c1291430jbO.b = c1201130hFk;
        ChunkDataStream chunkDataStream2 = new ChunkDataStream(new C2376741Hu9(chunkDataStream, new C2376761HuB(this, typedInput2, c1291430jbO)));
        C1201130hFk c1201130hFk2 = chunkDataStream.LIZ;
        C1201130hFk logger = chunkDataStream2.LIZ;
        c1201130hFk2.getClass();
        Intrinsics.checkNotNullParameter(logger, "logger");
        c1201130hFk2.LIZ = logger;
        chunkDataStream2.LIZLLL = chunkDataStream.LIZLLL;
        return chunkDataStream2;
    }

    public C2376711Hu6(Gson gson, TypeAdapter<T> typeAdapter, IThreadPriority iThreadPriority) {
        this.LIZ = gson;
        this.LIZIZ = typeAdapter;
        this.LIZJ = iThreadPriority;
    }
}

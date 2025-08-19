package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.android.chunkstreamprediction.network.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376681Hu3<T> {
    public final TypedInput LIZ;
    public final Gson LIZIZ;
    public final TypeAdapter<T> LIZJ;
    public final Executor LIZLLL;
    public final IThreadPriority LJ;
    public volatile int LJFF;
    public final Object LJI;
    public volatile boolean LJII;
    public final ConcurrentLinkedQueue<C2376751HuA<T>> LJIIIIZZ;
    public final ChunkReadingReport LJIIIZ;
    public final BufferedInputStream LJIIJ;
    public final String LJIIJJI;
    public Logger LJIIL;

    public final C2369901Hj7 LIZ() throws IOException {
        int i = 0;
        while (true) {
            int i2 = this.LJIIJ.read();
            if (i2 != -1) {
                if (i2 == 13) {
                    if (this.LJIIJ.read() == 10) {
                        this.LJIIL.i("ZeroCopyChunkedStream", Intrinsics.stringPlus("nextChunkSize: ", Integer.valueOf(i)));
                        if (i == 0) {
                            return null;
                        }
                        return new C2369901Hj7(i, this.LJIIJ);
                    }
                    throw new IOException("Chunk header not end with CRLF");
                }
                int iDigit = Character.digit(i2, 16);
                if (iDigit >= 0) {
                    i = (i << 4) | iDigit;
                } else {
                    throw new IOException("Chunk header is not hex string");
                }
            } else {
                throw new IOException("Unexpected EOF");
            }
        }
    }

    public final C2376751HuA<T> LIZJ() {
        C2376751HuA<T> c2376751HuAPoll;
        C2376751HuA<T> c2376751HuAPoll2 = this.LJIIIIZZ.poll();
        if (c2376751HuAPoll2 != null) {
            return c2376751HuAPoll2;
        }
        C2376751HuA<T> c2376751HuALIZIZ = null;
        if (this.LJFF != 0) {
            return null;
        }
        if (this.LJIIIZ.LIZIZ == 0) {
            this.LJIIIZ.LIZIZ = System.currentTimeMillis();
        }
        this.LJII = true;
        this.LJIIL.i("ZeroCopyChunkReader", "consumer waiting for lock");
        synchronized (this.LJI) {
            this.LJII = false;
            this.LJI.notifyAll();
            c2376751HuAPoll = this.LJIIIIZZ.poll();
            if (c2376751HuAPoll == null) {
                if (this.LJFF == 0) {
                    c2376751HuALIZIZ = LIZIZ("consumer");
                }
                c2376751HuAPoll = c2376751HuALIZIZ;
            }
        }
        return c2376751HuAPoll;
    }

    public final C2376751HuA<T> LIZIZ(String from) {
        this.LJIIL.i("ZeroCopyChunkReader", Intrinsics.stringPlus("nextEventLocked, from: ", from));
        try {
            ChunkReadingReport.Snapshot snapshot = new ChunkReadingReport.Snapshot();
            snapshot.LIZ = System.currentTimeMillis();
            C2369901Hj7 c2369901Hj7LIZ = LIZ();
            snapshot.LIZIZ = System.currentTimeMillis();
            if (c2369901Hj7LIZ == null) {
                this.LJFF = 1;
                Intrinsics.checkNotNullParameter(from, "from");
                return new C2376751HuA<>(0, null, null, from);
            }
            JsonReader jsonReaderNewJsonReader = this.LIZIZ.newJsonReader(new InputStreamReader(c2369901Hj7LIZ, this.LJIIJJI));
            Intrinsics.checkNotNullExpressionValue(jsonReaderNewJsonReader, "gson.newJsonReader(isr)");
            T tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ = this.LIZJ.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReaderNewJsonReader);
            if (this.LJIIJ.read() == 13 && this.LJIIJ.read() == 10) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                snapshot.LIZLLL = jCurrentTimeMillis;
                snapshot.LIZJ = snapshot.LIZIZ + (c2369901Hj7LIZ.d / 1000000);
                snapshot.LJFF = jCurrentTimeMillis;
                snapshot.byteCount = c2369901Hj7LIZ.a;
                ChunkReadingReport chunkReadingReport = this.LJIIIZ;
                synchronized (chunkReadingReport) {
                    ((ArrayList) chunkReadingReport.LIZ).add(snapshot);
                }
                this.LJIIL.i("ZeroCopyChunkReader", Intrinsics.stringPlus("addSnapshot: ", snapshot));
                if (tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ instanceof ChunkReadingReportSensitive) {
                    ((ChunkReadingReportSensitive) tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___).setChunkReadingReport(this.LJIIIZ);
                }
                snapshot.LJ = System.currentTimeMillis();
                Intrinsics.checkNotNullParameter(from, "from");
                return new C2376751HuA<>(1, tCom_squareup_wire_ByteStringTypeAdapter__read$___twin___, null, from);
            }
            throw new IOException("Chunk data not end with CRLF");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.chunkstreamprediction.n.zerocopy.ZeroCopyChunkReader", "nextEventLocked", "java/lang/Throwable", ProfileManager.VERSION);
            this.LJFF = 2;
            Intrinsics.checkNotNullParameter(from, "from");
            return new C2376751HuA<>(2, null, th, from);
        }
    }

    public C2376681Hu3(TypedInput typedInput, Gson gson, TypeAdapter<T> adapter, Executor executor, IThreadPriority iThreadPriority) {
        String charset;
        Intrinsics.checkNotNullParameter(typedInput, "typedInput");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZ = typedInput;
        this.LIZIZ = gson;
        this.LIZJ = adapter;
        this.LIZLLL = executor;
        this.LJ = iThreadPriority;
        this.LJI = new Object();
        this.LJIIIIZZ = new ConcurrentLinkedQueue<>();
        this.LJIIIZ = new ChunkReadingReport();
        this.LJIIJ = new BufferedInputStream(typedInput.in());
        String str = "UTF-8";
        if (typedInput.mimeType() != null && (charset = MimeUtil.parseCharset(typedInput.mimeType(), "UTF-8")) != null) {
            str = charset;
        }
        this.LJIIJJI = str;
        this.LJIIL = new C1291440jbP();
    }
}

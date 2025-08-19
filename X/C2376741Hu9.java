package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MimeUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* renamed from: X.1Hu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376741Hu9 implements InterfaceC1201110hFi<Object> {
    public final /* synthetic */ InterfaceC471720IVb LIZ;
    public final /* synthetic */ ChunkDataStream LIZIZ;

    public C2376741Hu9(ChunkDataStream chunkDataStream, C2376761HuB c2376761HuB) {
        this.LIZIZ = chunkDataStream;
        this.LIZ = c2376761HuB;
    }

    @Override // X.InterfaceC1201110hFi
    public final void LIZ(ChunkDataStream chunkDataStream, final C1201100hFh c1201100hFh) {
        this.LIZIZ.subscribe(new ChunkDataObserver<Object>() { // from class: X.1Hu5
            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onComplete() {
                c1201100hFh.onComplete();
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onFailed(Throwable th) {
                c1201100hFh.onFailed(th);
            }

            @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
            public final void onNext(Object obj) throws IOException {
                C2376761HuB c2376761HuB = (C2376761HuB) this.LIZIZ.LIZ;
                c2376761HuB.getClass();
                byte[] bArr = (byte[]) obj;
                String charset = "UTF-8";
                if (c2376761HuB.LIZ.mimeType() != null) {
                    charset = MimeUtil.parseCharset(c2376761HuB.LIZ.mimeType(), "UTF-8");
                }
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(bArr), charset);
                    try {
                        Object objCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = c2376761HuB.LIZJ.LIZIZ.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(c2376761HuB.LIZJ.LIZ.newJsonReader(inputStreamReader));
                        List<ChunkReadingReport.Snapshot> listLIZ = c2376761HuB.LIZIZ.c.LIZ();
                        if (!listLIZ.isEmpty()) {
                            ChunkReadingReport.Snapshot snapshot = listLIZ.get(listLIZ.size() - 1);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            snapshot.LIZLLL = jCurrentTimeMillis;
                            snapshot.LJFF = jCurrentTimeMillis;
                        }
                        if (objCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ instanceof ChunkReadingReportSensitive) {
                            ((ChunkReadingReportSensitive) objCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___).setChunkReadingReport(c2376761HuB.LIZIZ.c);
                        }
                        inputStreamReader.close();
                        c1201100hFh.onNext(objCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___);
                    } catch (Throwable th) {
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.a.chunkstreamprediction.n.ChunkGsonResponseBodyConverter$1", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.a.chunkstreamprediction.n.ChunkGsonResponseBodyConverter$1", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                                    th.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } finally {
                            inputStreamReader.close();
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.chunkstreamprediction.n.ChunkGsonResponseBodyConverter$1", "app1", "java/lang/Exception", ProfileManager.VERSION);
                    throw new RuntimeException(e);
                }
            }
        });
    }
}

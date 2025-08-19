package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStreamReader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1Hu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376651Hu0 implements Converter<TypedInput, ChunkDataStream<String>> {
    public final IThreadPriority LIZ;

    public C2376651Hu0(IThreadPriority iThreadPriority) {
        this.LIZ = iThreadPriority;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    @Override // com.bytedance.retrofit2.Converter
    public final ChunkDataStream<String> convert(TypedInput typedInput) {
        ChunkDataStream<String> chunkDataStream;
        TypedInput value = typedInput;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "UTF-8";
            if (value.mimeType() != null) {
                objectRef.element = MimeUtil.parseCharset(value.mimeType(), (String) objectRef.element);
            }
            final C2375801Hsd c2375801Hsd = new C2375801Hsd(value.in());
            ChunkDataStream chunkDataStream2 = new ChunkDataStream(new InterfaceC1201110hFi<String>() { // from class: X.1Htz
                @Override // X.InterfaceC1201110hFi
                public final void LIZ(ChunkDataStream chunkDataStream3, C1201100hFh c1201100hFh) {
                    Unit unit = null;
                    try {
                        try {
                            try {
                                IThreadPriority iThreadPriority = this.LIZ.LIZ;
                                if (iThreadPriority != null) {
                                    iThreadPriority.boostThreadPriority();
                                }
                                C2369901Hj7 c2369901Hj7LIZ = c2375801Hsd.LIZ();
                                while (c2369901Hj7LIZ != null) {
                                    InputStreamReader inputStreamReader = new InputStreamReader(c2369901Hj7LIZ, objectRef.element);
                                    c1201100hFh.onNext(TextStreamsKt.readText(inputStreamReader));
                                    inputStreamReader.close();
                                    c2369901Hj7LIZ.close();
                                    c2369901Hj7LIZ = c2375801Hsd.LIZ();
                                }
                                c1201100hFh.onComplete();
                                C2375801Hsd c2375801Hsd2 = c2375801Hsd;
                                C2376651Hu0 c2376651Hu0 = this.LIZ;
                                c2375801Hsd2.LIZ.close();
                                IThreadPriority iThreadPriority2 = c2376651Hu0.LIZ;
                                if (iThreadPriority2 != null) {
                                    iThreadPriority2.resetThreadPriority();
                                    unit = Unit.INSTANCE;
                                }
                            } catch (Throwable th) {
                                C2375801Hsd c2375801Hsd3 = c2375801Hsd;
                                C2376651Hu0 c2376651Hu02 = this.LIZ;
                                try {
                                    c2375801Hsd3.LIZ.close();
                                    IThreadPriority iThreadPriority3 = c2376651Hu02.LIZ;
                                    if (iThreadPriority3 != null) {
                                        iThreadPriority3.resetThreadPriority();
                                        unit = Unit.INSTANCE;
                                    }
                                    Result.m1866constructorimpl(unit);
                                    throw th;
                                } finally {
                                    CatcherTrace.reportThrowable(th, "c.b.a.e.hy.dat.n.ECHybridChunkedDataConverter$convert$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.dat.n.ECHybridChunkedDataConverter$convert$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            c1201100hFh.onFailed(e);
                            C2375801Hsd c2375801Hsd4 = c2375801Hsd;
                            C2376651Hu0 c2376651Hu03 = this.LIZ;
                            c2375801Hsd4.LIZ.close();
                            IThreadPriority iThreadPriority4 = c2376651Hu03.LIZ;
                            if (iThreadPriority4 != null) {
                                iThreadPriority4.resetThreadPriority();
                                unit = Unit.INSTANCE;
                            }
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th2) {
                    }
                }
            });
            Result.m1866constructorimpl(chunkDataStream2);
            chunkDataStream = chunkDataStream2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.dat.n.ech16", "con1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            chunkDataStream = objCreateFailure;
        }
        if (Result.m1872isFailureimpl(chunkDataStream)) {
            return null;
        }
        return chunkDataStream;
    }
}

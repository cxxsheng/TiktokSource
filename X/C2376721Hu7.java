package X;

import Y.ARunnableS388S0100000_52;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.android.chunkstreamprediction.network.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376721Hu7<T> implements Converter<TypedInput, ChunkDataStream<T>> {
    public final Gson LIZ;
    public final TypeAdapter<T> LIZIZ;
    public final C19876012ix LIZJ;

    @Override // com.bytedance.retrofit2.Converter
    public final Object convert(TypedInput typedInput) {
        Gson gson = this.LIZ;
        TypeAdapter<T> typeAdapter = this.LIZIZ;
        C19876012ix c19876012ix = this.LIZJ;
        final C2376681Hu3 c2376681Hu3 = new C2376681Hu3(typedInput, gson, typeAdapter, c19876012ix.LIZIZ, c19876012ix.LIZ);
        ChunkDataStream chunkDataStream = new ChunkDataStream(new InterfaceC1201110hFi<Object>() { // from class: X.1Hu8
            @Override // X.InterfaceC1201110hFi
            public final void LIZ(ChunkDataStream chunkDataStream2, C1201100hFh c1201100hFh) {
                C1201130hFk c1201130hFk = chunkDataStream2.LIZ;
                IThreadPriority iThreadPriority = this.LIZIZ.LIZJ.LIZ;
                c1201130hFk.i("ZeroCopyChunkedConverter2", "start read response");
                if (iThreadPriority != null) {
                    iThreadPriority.boostThreadPriority();
                }
                while (true) {
                    try {
                        C2376751HuA c2376751HuALIZJ = c2376681Hu3.LIZJ();
                        if (c2376751HuALIZJ == null) {
                            c1201130hFk.i("ZeroCopyChunkedConverter2", "nextEvent is null");
                            if (iThreadPriority != null) {
                                iThreadPriority.resetThreadPriority();
                                return;
                            }
                            return;
                        }
                        int i = c2376751HuALIZJ.LIZ;
                        String str = c2376751HuALIZJ.LIZLLL;
                        if (i == 0) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("read response complete, from: ");
                            sb.append(str);
                            c1201130hFk.i("ZeroCopyChunkedConverter2", StringBuilderCache.release(sb));
                            c1201100hFh.onComplete();
                            if (iThreadPriority != null) {
                                iThreadPriority.resetThreadPriority();
                                return;
                            }
                            return;
                        }
                        if (i != 2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("got a chunk, from: ");
                            sb2.append(str);
                            c1201130hFk.i("ZeroCopyChunkedConverter2", StringBuilderCache.release(sb2));
                            c1201100hFh.onNext(c2376751HuALIZJ.LIZIZ);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("read response error, from: ");
                            sb3.append(str);
                            c1201130hFk.e("ZeroCopyChunkedConverter2", StringBuilderCache.release(sb3));
                            c1201100hFh.onFailed(c2376751HuALIZJ.LIZJ);
                            if (iThreadPriority != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                    } finally {
                        if (iThreadPriority != null) {
                            iThreadPriority.resetThreadPriority();
                        }
                    }
                }
            }
        });
        Logger logger = this.LIZJ.LIZJ;
        C1201130hFk c1201130hFk = chunkDataStream.LIZ;
        c1201130hFk.getClass();
        Intrinsics.checkNotNullParameter(logger, "logger");
        c1201130hFk.LIZ = logger;
        C1201130hFk logger2 = chunkDataStream.LIZ;
        Intrinsics.checkNotNullParameter(logger2, "logger");
        c2376681Hu3.LJIIL = logger2;
        logger2.i("ZeroCopyChunkReader", "asyncLoad");
        c2376681Hu3.LIZLLL.execute(new ARunnableS388S0100000_52(c2376681Hu3, 17));
        return chunkDataStream;
    }

    public C2376721Hu7(Gson gson, TypeAdapter<T> typeAdapter, C19876012ix c19876012ix) {
        this.LIZ = gson;
        this.LIZIZ = typeAdapter;
        this.LIZJ = c19876012ix;
    }
}

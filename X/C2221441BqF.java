package X;

import com.bytedance.gkfs.storage.GkFSChunkStorageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;

/* renamed from: X.1BqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221441BqF {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 97));
    public volatile int LIZIZ;
    public final C2221531BqO LIZJ;
    public final GkFSChunkStorageInfo LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChunkBuffer@");
        sb.append(hashCode());
        sb.append('#');
        sb.append(this.LIZJ.LIZ);
        sb.append("(totalSize=");
        sb.append(this.LIZLLL.LJIIIIZZ);
        sb.append(", totalReadCount=");
        sb.append(this.LIZIZ);
        sb.append(", available=");
        sb.append(((InputStream) this.LIZ.getValue()).available());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2221441BqF(C2221531BqO c2221531BqO, GkFSChunkStorageInfo gkFSChunkStorageInfo) {
        this.LIZJ = c2221531BqO;
        this.LIZLLL = gkFSChunkStorageInfo;
    }
}

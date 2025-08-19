package X;

import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C650370PWe extends C652110PbC {
    public final long LJIILIIL;

    @Override // X.C652110PbC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILIIL);
        sb.append(": ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C650370PWe(long j, String url, String savePath, String fileName, LyricsDisplayConfig config) {
        super(url, savePath, fileName, config);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIILIIL = j;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;

/* renamed from: X.1DRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260161DRr {
    public static final String LIZJ;
    public int LIZ = -1;
    public C2260141DRp LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMusicExternalServiceKt.LIZ().LIZIZ().LIZIZ());
        sb.append("lyric/");
        LIZJ = StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        Downloader.getInstance(IMusicExternalServiceKt.LIZ().LIZIZ().getApplication()).removeSubThreadListener(this.LIZ, this.LIZIZ);
    }
}

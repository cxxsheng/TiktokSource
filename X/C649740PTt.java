package X;

import android.content.Context;
import com.bytedance.component.lyric.LyricComponentImplManager;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PTt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649740PTt {
    public LyricsDisplayConfig LIZ;
    public C0PYT LIZIZ;

    public final LyricComponentImplManager LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LyricsDisplayConfig lyricsDisplayConfig = this.LIZ;
        if (lyricsDisplayConfig == null) {
            lyricsDisplayConfig = new LyricsDisplayConfig();
        }
        return new LyricComponentImplManager(context, lyricsDisplayConfig, new C652130PbE(context, this.LIZIZ));
    }
}

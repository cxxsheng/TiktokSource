package X;

import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LyricViewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2198771Aum extends AbstractC2198871Auw {
    public final LyricViewType LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    public abstract AbstractC2198771Aum LIZLLL();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2198771Aum(LyricViewType lyricViewType, int i, int i2) {
        super(lyricViewType.ordinal());
        Intrinsics.checkNotNullParameter(lyricViewType, "lyricViewType");
        this.LIZIZ = lyricViewType;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}

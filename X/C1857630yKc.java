package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.rips.RecommendCellInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857630yKc extends C1857660yKf {
    public static final /* synthetic */ int LJJ = 0;

    @SerializedName("recommendCellInfo")
    public final RecommendCellInfo LJIJJLI;

    @SerializedName("incentiveChatState")
    public final C1860800yPj LJIL;

    public final C1860800yPj LJIIL() {
        return this.LJIL;
    }

    public final RecommendCellInfo LJIILIIL() {
        return this.LJIJJLI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1857630yKc(RecommendCellInfo recommendCellInfo, C1860800yPj c1860800yPj, C1857660yKf delegate) {
        super(delegate.getId(), delegate.getType(), delegate.getTitle(), delegate.getAvatar(), delegate.getContent(), delegate.LJFF(), delegate.LIZIZ(), delegate.LJ(), delegate.LJII(), delegate.LJIIIZ, delegate.LJIIIZ(), delegate.LJIIJ(), delegate.LJIIIIZZ(), delegate.LJI(), delegate.LJIIJJI(), delegate.LJIILL, delegate.LJIILLIIL, delegate.LJIIZILJ, delegate.LJIJ, delegate.LJIJI, delegate.LJIJJ);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LJIJJLI = recommendCellInfo;
        this.LJIL = c1860800yPj;
    }
}

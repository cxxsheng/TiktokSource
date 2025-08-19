package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.MediaAlignPosition;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.scene.VideoScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866660XsT extends AbstractC863090Xmi {
    public final Aweme a;
    public final String b;
    public final int c;
    public final float d;
    public final int e;
    public final InterfaceC872300Y3t f;
    public final MediaAlignPosition g;
    public final InterfaceC866730Xsa h;
    public final Map<String, Object> i;
    public final InterfaceC784550UjK<C866660XsT> j;

    public C866660XsT() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C866660XsT(Aweme aweme, String enterFrom, C880200YYd c880200YYd, C896580Yzd videoViewSizeStrategy, VideoScene videoScene, Map map, C784540UjJ c784540UjJ) {
        float fLIZIZ = C850710XIs.LIZIZ(8);
        MediaAlignPosition mediaAlignPosition = MediaAlignPosition.CENTER;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(videoViewSizeStrategy, "videoViewSizeStrategy");
        Intrinsics.checkNotNullParameter(videoScene, "videoScene");
        this.a = aweme;
        this.b = enterFrom;
        this.c = 99;
        this.d = fLIZIZ;
        this.e = R.color.BGPrimary;
        this.f = c880200YYd;
        this.g = mediaAlignPosition;
        this.h = videoViewSizeStrategy;
        this.i = map;
        this.j = c784540UjJ;
    }
}

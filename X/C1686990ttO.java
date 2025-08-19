package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.cover.CoverVisibleOptPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol.HideIfPlayPresenter;
import com.ss.android.ugc.aweme.o.experiment.LaunchOptimizationExperiment;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686990ttO implements InterfaceC1687100ttZ {
    @Override // X.InterfaceC1687100ttZ
    public final Pair<Integer, Integer> LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return null;
    }

    @Override // X.InterfaceC1687100ttZ
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1687100ttZ
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1687100ttZ
    public final AbstractC2204171B8i LJI() {
        if (((Boolean) LaunchOptimizationExperiment.LIZIZ.getValue()).booleanValue()) {
            return new CoverVisibleOptPresenter();
        }
        return new HideIfPlayPresenter();
    }

    @Override // X.InterfaceC1687100ttZ
    public final C2226908hE LJII(Aweme aweme) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            urlModel = chanFeedVideoStruct.bigCardUrl;
        } else {
            urlModel = null;
        }
        C2226908hE c2226908hELIZ = C2227308hI.LIZ(urlModel);
        Intrinsics.checkNotNullExpressionValue(c2226908hELIZ, "convert(...)");
        return c2226908hELIZ;
    }

    @Override // X.InterfaceC1687100ttZ
    public final Map<String, Object> LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "playable"), TuplesKt.to(Scene.SCENE_SERVICE, "large_card"));
    }
}

package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687130ttc implements InterfaceC1687100ttZ {
    @Override // X.InterfaceC1687100ttZ
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1687100ttZ
    public final AbstractC2204171B8i LJI() {
        return null;
    }

    @Override // X.InterfaceC1687100ttZ
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC1687100ttZ
    public final Pair<Integer, Integer> LIZJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return AnonymousClass0976.LIZLLL(aweme);
    }

    @Override // X.InterfaceC1687100ttZ
    public final C2226908hE LJII(Aweme aweme) {
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            urlModel = chanFeedVideoStruct.smallCardUrl;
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
        return MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "static"), TuplesKt.to(Scene.SCENE_SERVICE, "small_card"));
    }
}

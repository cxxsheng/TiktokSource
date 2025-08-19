package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687120ttb implements InterfaceC1687100ttZ {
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
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        String str2;
        AlbumInfoStruct albumInfoStruct;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Pair[] pairArr = new Pair[4];
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        String str3 = "";
        if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.albumId) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("album_id", str);
        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
        if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null && (str2 = episodeInfoStructNew.episodeId) != null) {
            str3 = str2;
        }
        pairArr[1] = TuplesKt.to("episode_id", str3);
        pairArr[2] = TuplesKt.to("enter_method", "static");
        pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, "small_card");
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}

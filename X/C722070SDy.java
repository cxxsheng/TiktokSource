package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722070SDy {
    public static final /* synthetic */ int LIZ = 0;

    public static C713750RsQ LIZ(InterfaceC741680SwN interfaceC741680SwN, int i, int i2, TextStickerV2 textStickerV2) {
        TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
        C713750RsQ c713750RsQ = new C713750RsQ();
        String stickerNleUuid = textStickerModel.getStickerNleUuid();
        if (stickerNleUuid != null && stickerNleUuid.length() > 0) {
            c713750RsQ.LIZJ = stickerNleUuid;
        }
        c713750RsQ.LIZIZ = null;
        c713750RsQ.LJI = textStickerV2.V;
        c713750RsQ.LJII = textStickerV2.LJJIIZI();
        c713750RsQ.LJIIIIZZ = C733630SjO.LIZ(textStickerV2.K, textStickerV2.LJJJIL());
        if (InfiniPackDataReviewerExtKt.LJJIJIL(interfaceC741680SwN.getData())) {
            c713750RsQ.LJ = 1.0f;
            c713750RsQ.LJFF = 1.0f;
        } else if (!((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwN.getData().getOriginDataList())).is9to16()) {
            c713750RsQ.LJ = i / interfaceC741680SwN.getData().getSyntheticData().getCanvasWidthOnSurface();
            c713750RsQ.LJFF = i2 / interfaceC741680SwN.getData().getSyntheticData().getCanvasHeightOnSurface();
        }
        Map<String, String> mapLIZIZ = C728120SaV.LIZIZ(textStickerV2);
        if (mapLIZIZ == null) {
            mapLIZIZ = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(mapLIZIZ, "<set-?>");
        c713750RsQ.LJIIIZ = mapLIZIZ;
        return c713750RsQ;
    }
}

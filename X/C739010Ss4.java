package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.model.HashTagStickerBizModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ss4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739010Ss4 {
    public static final HashtagStruct LIZIZ(C0U4F c0u4f) {
        HashtagStruct hashtagStruct = new HashtagStruct();
        if (c0u4f != null && c0u4f.LIZ != null) {
            hashtagStruct.setHashtagName(c0u4f.LIZ.challengeName);
            hashtagStruct.setHashtagId(c0u4f.LIZ.cid);
            hashtagStruct.inspirationId = c0u4f.LIZ.inspireId;
        }
        return hashtagStruct;
    }

    public static final C739080SsB LIZ(HashtagStruct content, int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new C739080SsB(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, i, 0, i, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -81921, 2047), new HashTagStickerBizModel(content, null, null));
    }

    public static final StickerItemModel LJ(HashTagSticker hashTagSticker, int i, String stickerCompilePath) {
        Intrinsics.checkNotNullParameter(hashTagSticker, "<this>");
        Intrinsics.checkNotNullParameter(stickerCompilePath, "stickerCompilePath");
        StickerItemModel stickerItemModel = new StickerItemModel(hashTagSticker.M.LIZIZ.getEffectId(), stickerCompilePath, "", i, false, hashTagSticker.B, hashTagSticker.LJJIIZI(), C737390SpS.LIZ(hashTagSticker.L));
        stickerItemModel.isImageStickerLayer = true;
        stickerItemModel.stickerMobParams = hashTagSticker.i;
        RectF rectFLIZ = C726540SVd.LIZ(hashTagSticker.LJJJJJ());
        float fLIZ = C901003Xh.LIZ(2.0f);
        rectFLIZ.inset(fLIZ, fLIZ);
        stickerItemModel.setDrawRect(rectFLIZ);
        return stickerItemModel;
    }

    public static final InteractStickerStruct LIZJ(HashTagSticker hashTagSticker, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig, IEditPageEventsDelegate iEditPageEventsDelegate) {
        int i;
        Intrinsics.checkNotNullParameter(hashTagSticker, "<this>");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        int i2 = hashTagSticker.L;
        ArrayList<Integer> arrayList = C737390SpS.LIZ;
        InteractStickerStruct interactStickerStructLIZ = C739250SsS.LIZ(i2 % Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, hashTagSticker.LJJJJLI(), hashTagSticker.LJJJJZI(), coordinateConfig.invoke(new PointF(hashTagSticker.LJIL(), hashTagSticker.LJJ()), hashTagSticker.g), sizeConfig.invoke(new PointF(hashTagSticker.LJJLIIIJJI(), hashTagSticker.LJJIL()), hashTagSticker.g), hashTagSticker.B, hashTagSticker.LJJIIZI(), MapsKt__MapsJVMKt.mapOf(new Pair("hashtag_sticker_id", hashTagSticker.M.LIZIZ.getEffectId())), hashTagSticker.LJJJIL(), iEditPageEventsDelegate, hashTagSticker.LJJI(), null);
        interactStickerStructLIZ.setHashtagInfo(hashTagSticker.M.LIZIZ.getContent());
        if (hashTagSticker.M.LIZIZ.getContent().hashtagNewStyle) {
            i = 1;
        } else {
            i = 2;
        }
        interactStickerStructLIZ.clipScope = i;
        return interactStickerStructLIZ;
    }
}

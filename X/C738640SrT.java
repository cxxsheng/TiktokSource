package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738640SrT {
    public static final MentionStruct LIZJ(User user) {
        MentionStruct mentionStruct = new MentionStruct();
        String uid = user.getUid();
        String str = "";
        if (uid == null) {
            uid = "";
        }
        mentionStruct.setUserId(uid);
        String secUid = user.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        mentionStruct.setSecUid(secUid);
        String nickname = user.getNickname();
        if (nickname == null) {
            nickname = "";
        }
        mentionStruct.setUsername(nickname);
        String nickname2 = user.getNickname();
        if (nickname2 != null) {
            str = nickname2;
        }
        mentionStruct.setTextContent(str);
        mentionStruct.setFollowStatus(user.getFollowStatus());
        return mentionStruct;
    }

    public static final StickerItemModel LIZLLL(C737040Sot c737040Sot, int i, String stickerCompilePath) {
        Intrinsics.checkNotNullParameter(c737040Sot, "<this>");
        Intrinsics.checkNotNullParameter(stickerCompilePath, "stickerCompilePath");
        StickerItemModel stickerItemModel = new StickerItemModel(c737040Sot.M.LIZIZ.getEffectId(), stickerCompilePath, "", i, false, c737040Sot.B, c737040Sot.LJJIIZI(), C737390SpS.LIZ(c737040Sot.L));
        stickerItemModel.isImageStickerLayer = true;
        stickerItemModel.stickerMobParams = c737040Sot.i;
        RectF rectFLIZ = C726540SVd.LIZ(c737040Sot.LJJJJJ());
        float fLIZ = C901003Xh.LIZ(2.0f);
        rectFLIZ.inset(fLIZ, fLIZ);
        stickerItemModel.setDrawRect(rectFLIZ);
        return stickerItemModel;
    }

    public static final InteractStickerStruct LIZ(C737040Sot c737040Sot, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig, IEditPageEventsDelegate iEditPageEventsDelegate) {
        Intrinsics.checkNotNullParameter(c737040Sot, "<this>");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        int i = c737040Sot.L;
        ArrayList<Integer> arrayList = C737390SpS.LIZ;
        InteractStickerStruct interactStickerStructLIZ = C739250SsS.LIZ(i % Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, c737040Sot.LJJJJLI(), c737040Sot.LJJJJZI(), coordinateConfig.invoke(new PointF(c737040Sot.LJIL(), c737040Sot.LJJ()), c737040Sot.g), sizeConfig.invoke(new PointF(c737040Sot.LJJLIIIJJI(), c737040Sot.LJJIL()), c737040Sot.g), c737040Sot.B, c737040Sot.LJJIIZI(), MapsKt__MapsJVMKt.mapOf(new Pair("mention_sticker_id", c737040Sot.M.LIZIZ.getEffectId())), c737040Sot.LJJJIL(), iEditPageEventsDelegate, c737040Sot.LJJI(), c737040Sot.g);
        interactStickerStructLIZ.setMentionInfo(c737040Sot.M.LIZIZ.getContent());
        interactStickerStructLIZ.clipScope = 2;
        return interactStickerStructLIZ;
    }
}

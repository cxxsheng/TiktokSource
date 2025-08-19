package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735440SmJ {
    public static final StickerItemModel LIZIZ(C734880SlP c734880SlP, int i) {
        Intrinsics.checkNotNullParameter(c734880SlP, "<this>");
        C735500SmP c735500SmP = c734880SlP.L.LIZIZ;
        StickerItemModel stickerItemModel = new StickerItemModel(c735500SmP.LIZLLL, c735500SmP.LIZJ, c735500SmP.LIZIZ, i, false, c734880SlP.B, c734880SlP.LJJIIZI(), C737390SpS.LIZ(c734880SlP.K));
        stickerItemModel.uuid = c734880SlP.L.LIZIZ.getStickerUuid();
        stickerItemModel.currentOffsetX = c734880SlP.LJIL();
        stickerItemModel.currentOffsetY = c734880SlP.LJJ();
        stickerItemModel.scale = c734880SlP.LJJJJZI() / 0.75f;
        RectF rectFLIZ = C726540SVd.LIZ(c734880SlP.LJJJJJ());
        float fLIZ = C901003Xh.LIZ(2.0f);
        rectFLIZ.inset(fLIZ, fLIZ);
        stickerItemModel.setDrawRect(rectFLIZ);
        stickerItemModel.rotateAngle = c734880SlP.LJJJJLI();
        stickerItemModel.uiStartTime = c734880SlP.x;
        stickerItemModel.uiEndTime = c734880SlP.y;
        stickerItemModel.stickerMobParams = c734880SlP.i;
        return stickerItemModel;
    }

    public static final InteractStickerStruct LIZ(C734880SlP c734880SlP, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig, IEditPageEventsDelegate iEditPageEventsDelegate) {
        Pair pair;
        Pair pair2;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(c734880SlP, "<this>");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        RectF rectFLIZ = C726540SVd.LIZ(c734880SlP.LJJJJJ());
        float fLIZ = C901003Xh.LIZ(2.0f);
        rectFLIZ.inset(fLIZ, fLIZ);
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = c734880SlP.g;
            int iLIZ = 1;
            if (c734710Sl8 != null) {
                iLIZJ = c734710Sl8.LIZJ();
            } else {
                iLIZJ = 1;
            }
            Integer numValueOf = Integer.valueOf(iLIZJ);
            C734710Sl8 c734710Sl82 = c734880SlP.g;
            if (c734710Sl82 != null) {
                iLIZ = c734710Sl82.LIZ();
            }
            pair = TuplesKt.to(numValueOf, Integer.valueOf(iLIZ));
        } else {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            StickerContainer stickerContainerLIZ = C735520SmR.LIZ(c734880SlP.LJJI());
            c736350Snm.getClass();
            pair = TuplesKt.to(Integer.valueOf(C736350Snm.LJIIJJI(stickerContainerLIZ)), Integer.valueOf(C736350Snm.LJII(C735520SmR.LIZ(c734880SlP.LJJI()))));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (C0S4R.LIZ()) {
            RectF rectFLJJJJ = c734880SlP.LJJJJ();
            pair2 = TuplesKt.to(Float.valueOf(rectFLJJJJ.width()), Float.valueOf(rectFLJJJJ.height()));
        } else {
            pair2 = TuplesKt.to(Float.valueOf(rectFLIZ.width() / iIntValue), Float.valueOf(rectFLIZ.height() / iIntValue2));
        }
        float fFloatValue = ((Number) pair2.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair2.getSecond()).floatValue();
        int i = c734880SlP.K;
        ArrayList<Integer> arrayList = C737390SpS.LIZ;
        InteractStickerStruct interactStickerStructLIZ = C739250SsS.LIZ(i % Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, c734880SlP.LJJJJLI(), c734880SlP.LJJJJZI(), coordinateConfig.invoke(new PointF(c734880SlP.LJIL(), c734880SlP.LJJ()), c734880SlP.g), sizeConfig.invoke(new PointF(fFloatValue, fFloatValue2), c734880SlP.g), c734880SlP.B, c734880SlP.LJJIIZI(), MapsKt__MapsJVMKt.mapOf(new Pair("poi_sticker_id", c734880SlP.L.LIZIZ.LIZLLL)), c734880SlP.LJJJIL(), iEditPageEventsDelegate, c734880SlP.LJJI(), null);
        interactStickerStructLIZ.setPoiStruct(c734880SlP.L.LIZIZ.LIZ);
        interactStickerStructLIZ.clipScope = 2;
        return interactStickerStructLIZ;
    }
}

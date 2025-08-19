package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.ugc.aweme.creative.DraftCherEffectParam;
import com.ss.ugc.aweme.creative.PropModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMP {
    public static PropModel LIZ(AwemeDraft draft) {
        String strLJJLIIIJ;
        String strLLLF;
        MultiSegmentPropExtra multiSegmentPropExtraLJLJJI;
        String strLJJLIIIJILLIZJL;
        StickerInfo stickerInfoLLIZLLLIL;
        String propProvider;
        StickerInfo stickerInfoLLIZLLLIL2;
        StickerInfo stickerInfoLLIZLLLIL3;
        List<String> arrayList;
        List<Double> arrayList2;
        List<Boolean> arrayList3;
        C757530Tgq c757530TgqLJJIJIIJI;
        boolean[] zArrLIZJ;
        C757530Tgq c757530TgqLJJIJIIJI2;
        double[] dArrLIZ;
        C757530Tgq c757530TgqLJJIJIIJI3;
        String[] strArrLIZIZ;
        Intrinsics.checkNotNullParameter(draft, "draft");
        String propZipSize = null;
        PropModel propModel = new PropModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            strLJJLIIIJ = c750150TNyLJJJJI.LJJLIIIJ();
        } else {
            strLJJLIIIJ = null;
        }
        propModel.setFromPropId(strLJJLIIIJ);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        if (c750150TNyLJJJJI2 != null) {
            strLLLF = c750150TNyLJJJJI2.LLLF();
        } else {
            strLLLF = null;
        }
        propModel.setDefaultProp(strLLLF);
        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
        if (c750150TNyLJJJJI3 != null) {
            multiSegmentPropExtraLJLJJI = c750150TNyLJJJJI3.LJLJJI();
        } else {
            multiSegmentPropExtraLJLJJI = null;
        }
        propModel.setMultiSegmentPropClipsInfo(multiSegmentPropExtraLJLJJI);
        C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
        if (c750150TNyLJJJJI4 != null && c750150TNyLJJJJI4.LJJIJIIJI() != null) {
            DraftCherEffectParam draftCherEffectParam = new DraftCherEffectParam(new ArrayList(), new ArrayList(), new ArrayList());
            C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
            if (c750150TNyLJJJJI5 == null || (c757530TgqLJJIJIIJI3 = c750150TNyLJJJJI5.LJJIJIIJI()) == null || (strArrLIZIZ = c757530TgqLJJIJIIJI3.LIZIZ()) == null || (arrayList = ArraysKt___ArraysKt.toMutableList(strArrLIZIZ)) == null) {
                arrayList = new ArrayList<>();
            }
            draftCherEffectParam.setMatrix(arrayList);
            C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
            if (c750150TNyLJJJJI6 == null || (c757530TgqLJJIJIIJI2 = c750150TNyLJJJJI6.LJJIJIIJI()) == null || (dArrLIZ = c757530TgqLJJIJIIJI2.LIZ()) == null || (arrayList2 = ArraysKt___ArraysKt.toMutableList(dArrLIZ)) == null) {
                arrayList2 = new ArrayList<>();
            }
            draftCherEffectParam.setDuration(arrayList2);
            C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
            if (c750150TNyLJJJJI7 == null || (c757530TgqLJJIJIIJI = c750150TNyLJJJJI7.LJJIJIIJI()) == null || (zArrLIZJ = c757530TgqLJJIJIIJI.LIZJ()) == null || (arrayList3 = ArraysKt___ArraysKt.toMutableList(zArrLIZJ)) == null) {
                arrayList3 = new ArrayList<>();
            }
            draftCherEffectParam.setSegUserCher(arrayList3);
            propModel.setCherEffectParam(draftCherEffectParam);
        }
        C750150TNy c750150TNyLJJJJI8 = draft.LJJJJI();
        if (c750150TNyLJJJJI8 != null) {
            strLJJLIIIJILLIZJL = c750150TNyLJJJJI8.LJJLIIIJILLIZJL();
        } else {
            strLJJLIIIJILLIZJL = null;
        }
        propModel.setFromPropEffectParentId(strLJJLIIIJILLIZJL);
        C750150TNy c750150TNyLJJJJI9 = draft.LJJJJI();
        if (c750150TNyLJJJJI9 != null) {
            stickerInfoLLIZLLLIL = c750150TNyLJJJJI9.LLIZLLLIL();
        } else {
            stickerInfoLLIZLLLIL = null;
        }
        propModel.setStickerinfo(stickerInfoLLIZLLLIL);
        C750150TNy c750150TNyLJJJJI10 = draft.LJJJJI();
        if (c750150TNyLJJJJI10 != null && (stickerInfoLLIZLLLIL3 = c750150TNyLJJJJI10.LLIZLLLIL()) != null) {
            propProvider = stickerInfoLLIZLLLIL3.getPropProvider();
        } else {
            propProvider = null;
        }
        propModel.setPropProvider(propProvider);
        C750150TNy c750150TNyLJJJJI11 = draft.LJJJJI();
        if (c750150TNyLJJJJI11 != null && (stickerInfoLLIZLLLIL2 = c750150TNyLJJJJI11.LLIZLLLIL()) != null) {
            propZipSize = stickerInfoLLIZLLLIL2.getPropZipSize();
        }
        propModel.setPropZipSize(propZipSize);
        return propModel;
    }
}

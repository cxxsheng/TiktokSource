package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733560SjH {
    public static final String LIZ(List<String> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }

    public static final StickerItemModel LIZIZ(C733600SjL c733600SjL, int i) {
        Intrinsics.checkNotNullParameter(c733600SjL, "<this>");
        TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
        if (!C733590SjK.LIZ(textTemplateStickerModel)) {
            textTemplateStickerModel.setStartTime(c733600SjL.LJJJLZIJ());
            textTemplateStickerModel.setEndTime(c733600SjL.LJJIIZI());
        }
        StickerItemModel stickerItemModel = new StickerItemModel(textTemplateStickerModel.getEffectID(), textTemplateStickerModel.getPath(), GsonProtectorUtils.toJson(CukaieManifest.LJ(), textTemplateStickerModel), i, true, c733600SjL.LJJJLZIJ(), c733600SjL.LJJIIZI(), C737390SpS.LIZ(c733600SjL.LJJLI()));
        stickerItemModel.x = c733600SjL.LJJIZ(c733600SjL.LJIL());
        stickerItemModel.y = c733600SjL.LJJLIIIJILLIZJL(c733600SjL.LJJ());
        stickerItemModel.currentOffsetX = c733600SjL.LJJIZ(c733600SjL.LJIL());
        stickerItemModel.currentOffsetY = c733600SjL.LJJLIIIJILLIZJL(c733600SjL.LJJ());
        stickerItemModel.scale = c733600SjL.LJJJJZI();
        stickerItemModel.rotateAngle = c733600SjL.LJJJJLI();
        stickerItemModel.setId(textTemplateStickerModel.getIndex());
        stickerItemModel.uuid = textTemplateStickerModel.getNleAudioTrackUuid();
        stickerItemModel.extra2 = textTemplateStickerModel.getUuid();
        stickerItemModel.uiStartTime = c733600SjL.Z;
        stickerItemModel.uiEndTime = c733600SjL.H0;
        stickerItemModel.stickerMobParams = c733600SjL.i;
        stickerItemModel.normalizedWidth = c733600SjL.LJJLIIIJJI();
        stickerItemModel.normalizedHeight = c733600SjL.LJJIL();
        stickerItemModel.setDrawRect(C726540SVd.LIZ(c733600SjL.LJJJJJ()));
        stickerItemModel.timeRangeType = c733600SjL.D;
        stickerItemModel.hasEditTime = c733600SjL.E;
        stickerItemModel.inPixelTemplate = textTemplateStickerModel.getInPixelTemplate();
        stickerItemModel.subtitlesId = textTemplateStickerModel.getSubtitlesId();
        stickerItemModel.subtitlesTemplateId = textTemplateStickerModel.getSubtitlesTemplateId();
        stickerItemModel.isUseNewTextTemplate = textTemplateStickerModel.isUseNewTextTemplate();
        return stickerItemModel;
    }

    public static final List LIZJ(C733610SjM c733610SjM, int i) {
        String str;
        Intrinsics.checkNotNullParameter(c733610SjM, "<this>");
        ArrayList arrayList = new ArrayList();
        List<C732290ShE> list = c733610SjM.V0;
        if (list != null) {
            for (C732290ShE c732290ShE : list) {
                TextTemplateStickerModel textTemplateStickerModel = c732290ShE.LIZIZ;
                StickerItemModel stickerItemModel = new StickerItemModel(textTemplateStickerModel.getEffectID(), textTemplateStickerModel.getPath(), GsonProtectorUtils.toJson(CukaieManifest.LJ(), textTemplateStickerModel), i, true, textTemplateStickerModel.getStartTime(), textTemplateStickerModel.getEndTime(), C737390SpS.LIZ(c733610SjM.P0));
                stickerItemModel.x = c733610SjM.LJJIZ(c733610SjM.LJIL());
                stickerItemModel.y = c733610SjM.LJJLIIIJILLIZJL(c733610SjM.LJJ());
                stickerItemModel.currentOffsetX = c733610SjM.LJJIZ(c733610SjM.LJIL());
                stickerItemModel.currentOffsetY = c733610SjM.LJJLIIIJILLIZJL(c733610SjM.LJJ());
                stickerItemModel.scale = c733610SjM.LJJJJZI();
                stickerItemModel.rotateAngle = c733610SjM.LJJJJLI();
                stickerItemModel.setId(textTemplateStickerModel.getIndex());
                stickerItemModel.uuid = textTemplateStickerModel.getNleAudioTrackUuid();
                stickerItemModel.extra2 = textTemplateStickerModel.getUuid();
                stickerItemModel.uiStartTime = c732290ShE.LIZIZ.getUiStartTime();
                stickerItemModel.uiEndTime = c732290ShE.LIZIZ.getUiEndTime();
                stickerItemModel.stickerMobParams = c733610SjM.i;
                stickerItemModel.normalizedWidth = c733610SjM.LJJLIIIJJI();
                stickerItemModel.normalizedHeight = c733610SjM.LJJIL();
                stickerItemModel.setDrawRect(C726540SVd.LIZ(c733610SjM.LJJJJJ()));
                stickerItemModel.timeRangeType = textTemplateStickerModel.getTimeRangeType();
                stickerItemModel.hasEditTime = c733610SjM.E;
                stickerItemModel.inPixelTemplate = textTemplateStickerModel.getInPixelTemplate();
                stickerItemModel.subtitlesId = textTemplateStickerModel.getSubtitlesId();
                stickerItemModel.subtitlesTemplateId = textTemplateStickerModel.getSubtitlesTemplateId();
                stickerItemModel.isUseNewTextTemplate = textTemplateStickerModel.isUseNewTextTemplate();
                Map<Integer, String> textMap = textTemplateStickerModel.getTextMap();
                if (textMap != null) {
                    str = textMap.get(0);
                } else {
                    str = null;
                }
                stickerItemModel.uploadFrameText = str;
                arrayList.add(stickerItemModel);
            }
        }
        return arrayList;
    }

    public static StickerItemModel LIZLLL(TextStickerV2 textStickerV2, int i, String stickerCompilePath) {
        boolean z;
        float fLJIL;
        AFLambdaS373S0000000_17 resizeCallback = AFLambdaS373S0000000_17.get$arr$(85);
        Intrinsics.checkNotNullParameter(textStickerV2, "<this>");
        Intrinsics.checkNotNullParameter(stickerCompilePath, "stickerCompilePath");
        Intrinsics.checkNotNullParameter(resizeCallback, "resizeCallback");
        TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
        String json = GsonProtectorUtils.toJson(CukaieManifest.LJ(), C734130SkC.LIZJ(textStickerModel));
        boolean useVERender = textStickerModel.getUseVERender();
        if (textStickerV2.LJIL() == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        float fLJJ = 0.5f;
        if (z) {
            fLJIL = 0.5f;
        } else {
            fLJIL = textStickerV2.LJIL();
        }
        textStickerModel.setNormalizedCenterX(fLJIL);
        if (textStickerV2.LJJ() != 0.0f) {
            fLJJ = textStickerV2.LJJ();
        }
        textStickerModel.setNormalizedCenterY(fLJJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("text_sticker_");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        resizeCallback.invoke(stickerCompilePath);
        String str = stickerCompilePath;
        int i2 = textStickerV2.V;
        int iLJJIIZI = textStickerV2.LJJIIZI();
        int i3 = 31;
        if (textStickerV2.K != 31) {
            if (useVERender) {
                i3 = 20;
            } else {
                i3 = 2;
            }
        }
        StickerItemModel stickerItemModel = new StickerItemModel(strRelease, str, json, i, false, i2, iLJJIIZI, C737390SpS.LIZ(i3));
        stickerItemModel.isImageStickerLayer = !useVERender;
        stickerItemModel.stickerMobParams = textStickerV2.i;
        stickerItemModel.x = textStickerV2.LJIL();
        stickerItemModel.y = textStickerV2.LJJ();
        stickerItemModel.normalizedWidth = textStickerV2.LJJLIIIJJI();
        stickerItemModel.normalizedHeight = textStickerV2.LJJIL();
        RectF rectFLIZ = C726540SVd.LIZ(textStickerV2.LJJJJJ());
        if (!rectFLIZ.isEmpty()) {
            float fLIZ = C901003Xh.LIZ(7.0f);
            rectFLIZ.inset(fLIZ, fLIZ);
        }
        stickerItemModel.setDrawRect(rectFLIZ);
        if (useVERender) {
            stickerItemModel.x = textStickerV2.LJJIZ(textStickerV2.LJIL());
            stickerItemModel.y = textStickerV2.LJJLIIIJILLIZJL(textStickerV2.LJJ());
            stickerItemModel.currentOffsetX = textStickerV2.LJJIZ(textStickerV2.LJIL());
            stickerItemModel.currentOffsetY = textStickerV2.LJJLIIIJILLIZJL(textStickerV2.LJJ());
            stickerItemModel.scale = textStickerV2.LJJJJZI();
            stickerItemModel.rotateAngle = textStickerV2.LJJJJLI();
            stickerItemModel.uiStartTime = textStickerV2.W;
            stickerItemModel.uiEndTime = textStickerV2.f14097X;
        }
        ToolsLogUtil.d(C418520GMl.LIZIZ, "[TextStickerHelper.kt TextStickerV2.toStickerItemModel], sticker compile, path=" + stickerCompilePath);
        stickerItemModel.timeRangeType = textStickerV2.D;
        stickerItemModel.hasEditTime = textStickerV2.E;
        stickerItemModel.needBoarderLine = textStickerV2.o;
        return stickerItemModel;
    }
}

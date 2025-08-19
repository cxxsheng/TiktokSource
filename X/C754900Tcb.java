package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.draft.NLETextStickerAlign;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.draft.StandardizedTextStickerBGMode;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754900Tcb {
    public static final int LIZ = C744030T0k.l;

    public static final NLETrack LJII(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        NLETrack nLETrack = new NLETrack();
        nLETrack.LJJIIJ(stickerItemModel.layerWeight);
        return nLETrack;
    }

    public static final int LIZIZ(int i) {
        if (i == NLETextStickerAlign.LEFT.getAlign()) {
            return 1;
        }
        if (i != NLETextStickerAlign.CENTER.getAlign() && i == NLETextStickerAlign.RIGHT.getAlign()) {
            return 3;
        }
        return 2;
    }

    public static final int LIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return NLETextStickerAlign.CENTER.ordinal();
                }
                return NLETextStickerAlign.RIGHT.ordinal();
            }
            return NLETextStickerAlign.CENTER.ordinal();
        }
        return NLETextStickerAlign.LEFT.ordinal();
    }

    public static final NLETrackSlot LJFF(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIJL(stickerItemModel.scale);
        nLETrackSlot.LJJIJIL(-stickerItemModel.rotateAngle);
        nLETrackSlot.LJJIL(C751110TRq.LIZJ(stickerItemModel.currentOffsetX, false));
        nLETrackSlot.LJJIZ(C751110TRq.LIZJ(stickerItemModel.currentOffsetY, true));
        C754990Tck.LJI(stickerItemModel.startTime, nLETrackSlot);
        C754990Tck.LJFF(stickerItemModel.endTime, nLETrackSlot);
        nLETrackSlot.LJJIJIIJIL(stickerItemModel.w);
        nLETrackSlot.LJJIJIIJI(stickerItemModel.h);
        return nLETrackSlot;
    }

    public static final NLETrackSlot LJIIIIZZ(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        nLETrackSlot.LJJIJL(stickerItemModel.scale);
        nLETrackSlot.LJJIJIL(-stickerItemModel.rotateAngle);
        nLETrackSlot.LJJIL(C751110TRq.LIZJ(stickerItemModel.currentOffsetX, false));
        nLETrackSlot.LJJIZ(C751110TRq.LIZJ(stickerItemModel.currentOffsetY, true));
        C754990Tck.LJI(stickerItemModel.startTime, nLETrackSlot);
        C754990Tck.LJFF(stickerItemModel.endTime, nLETrackSlot);
        return nLETrackSlot;
    }

    public static final int LIZJ(int i) {
        if (i == TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag()) {
            return StandardizedTextStickerBGMode.TEXT.getMode();
        }
        if (i == TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag()) {
            return StandardizedTextStickerBGMode.STROKE.getMode();
        }
        if (i == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag()) {
            return StandardizedTextStickerBGMode.BACKGROUND.getMode();
        }
        if (i == TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag()) {
            return StandardizedTextStickerBGMode.ALPHA_BACKGROUND.getMode();
        }
        if (i == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.getFlag()) {
            return StandardizedTextStickerBGMode.RECTANGLE_BACKGROUND.getMode();
        }
        return StandardizedTextStickerBGMode.TEXT.getMode();
    }

    public static final int LIZLLL(int i) {
        if (i == StandardizedTextStickerBGMode.TEXT.getMode()) {
            return TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag();
        }
        if (i == StandardizedTextStickerBGMode.STROKE.getMode()) {
            return TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR.getFlag();
        }
        if (i == StandardizedTextStickerBGMode.BACKGROUND.getMode()) {
            return TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR.getFlag();
        }
        if (i == StandardizedTextStickerBGMode.ALPHA_BACKGROUND.getMode()) {
            return TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR.getFlag();
        }
        if (i == StandardizedTextStickerBGMode.RECTANGLE_BACKGROUND.getMode()) {
            return TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR.getFlag();
        }
        return TextStickerEditText.FillMode.MODE_TEXT_NONE.getFlag();
    }

    public static final StandardizedStickerType LJ(int i) {
        switch (i) {
            case -1:
                return StandardizedStickerType.EFFECT_POI;
            case 0:
                return StandardizedStickerType.INFO;
            case 1:
                return StandardizedStickerType.POI;
            case 2:
                return StandardizedStickerType.TEXT;
            case 3:
                return StandardizedStickerType.LYRIC;
            case 4:
                return StandardizedStickerType.COMMENT_REPLY;
            case 5:
                return StandardizedStickerType.SUBTITLE;
            case 6:
            case 7:
            case 10:
            case 14:
            case 15:
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 19:
            case 20:
            default:
                throw new IllegalStateException("Unsupported sticker type...");
            case 8:
                return StandardizedStickerType.MENTION;
            case 9:
                return StandardizedStickerType.HASH_TAG;
            case 11:
                return StandardizedStickerType.CUSTOM;
            case 12:
                return StandardizedStickerType.DAILY;
            case 13:
                return StandardizedStickerType.NEARBY_HASH_TAG;
            case 18:
                return StandardizedStickerType.GROOT;
            case 21:
                return StandardizedStickerType.VIDEO_REPLY;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return StandardizedStickerType.COMMENT_REPLY_NEW;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return StandardizedStickerType.TEXT_TEMPLATE;
        }
    }

    public static final NLEResourceNode LJI(StickerItemModel stickerItemModel, String draftDir) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        if (stickerItemModel.isPin) {
            NLEResourceNode nLEResourceNode = new NLEResourceNode();
            nLEResourceNode.LJIJ(NLEResType.PIN);
            String pinAlgorithmFile = stickerItemModel.pinAlgorithmFile;
            Intrinsics.checkNotNullExpressionValue(pinAlgorithmFile, "pinAlgorithmFile");
            nLEResourceNode.LJIILJJIL(C0TXE.LIZLLL(draftDir, pinAlgorithmFile));
            return nLEResourceNode;
        }
        return null;
    }

    public static final void LJIIIZ(NLETrackSlot nLETrackSlot, StickerItemModel item) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        item.scale = nLETrackSlot.LJIIJ();
        item.stickerDrawScale = nLETrackSlot.LJIIJ();
        item.rotateAngle = -nLETrackSlot.LJIIIZ();
        item.currentOffsetX = C751110TRq.LIZIZ(nLETrackSlot.LJIIL(), false);
        item.currentOffsetY = C751110TRq.LIZIZ(nLETrackSlot.LJIILIIL(), true);
        item.w = nLETrackSlot.LJIIIIZZ();
        item.h = nLETrackSlot.LJII();
        item.startTime = (int) C754990Tck.LIZLLL(nLETrackSlot);
        int iLIZJ = (int) C754990Tck.LIZJ(nLETrackSlot);
        item.endTime = iLIZJ;
        item.uiStartTime = item.startTime;
        item.uiEndTime = iLIZJ;
    }

    public static final void LJIIJJI(NLETrackSlot nLETrackSlot, StickerItemModel item) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        item.scale = nLETrackSlot.LJIIJ();
        item.stickerDrawScale = nLETrackSlot.LJIIJ();
        item.rotateAngle = -nLETrackSlot.LJIIIZ();
        item.currentOffsetX = C751110TRq.LIZIZ(nLETrackSlot.LJIIL(), false);
        item.currentOffsetY = C751110TRq.LIZIZ(nLETrackSlot.LJIILIIL(), true);
        item.startTime = (int) C754990Tck.LIZLLL(nLETrackSlot);
        int iLIZJ = (int) C754990Tck.LIZJ(nLETrackSlot);
        item.endTime = iLIZJ;
        item.uiStartTime = item.startTime;
        item.uiEndTime = iLIZJ;
    }

    public static final void LJIIJ(StickerItemModel stickerItemModel, NLEResourceNode nLEResourceNode, String draftDir) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        if (nLEResourceNode == null) {
            return;
        }
        stickerItemModel.isPin = true;
        String strLJ = nLEResourceNode.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
        stickerItemModel.pinAlgorithmFile = C0TXE.LIZJ(draftDir, strLJ);
    }

    public static StickerItemModel LJIIL(C754920Tcd nleExtra, String stickerId, String str, String str2, int i) {
        int i2;
        String path = str;
        String str3 = "";
        if ((i & 32) != 0) {
            path = "";
        }
        if ((i & 64) == 0) {
            str3 = str2;
        }
        Intrinsics.checkNotNullParameter(nleExtra, "nleExtra");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(path, "path");
        int i3 = (int) 0;
        int i4 = (int) 0;
        int iLIZ = nleExtra.LIZ();
        if (iLIZ == StandardizedStickerType.EFFECT_POI.getType()) {
            i2 = -1;
        } else if (iLIZ != StandardizedStickerType.INFO.getType() && iLIZ != StandardizedStickerType.MAGNIFIER.getType()) {
            if (iLIZ == StandardizedStickerType.POI.getType()) {
                i2 = 1;
            } else if (iLIZ == StandardizedStickerType.TEXT.getType()) {
                i2 = 2;
            } else if (iLIZ == StandardizedStickerType.LYRIC.getType()) {
                i2 = 3;
            } else if (iLIZ == StandardizedStickerType.SUBTITLE.getType()) {
                i2 = 5;
            } else if (iLIZ == StandardizedStickerType.MENTION.getType()) {
                i2 = 8;
            } else if (iLIZ == StandardizedStickerType.HASH_TAG.getType()) {
                i2 = 9;
            } else if (iLIZ == StandardizedStickerType.CUSTOM.getType()) {
                i2 = 11;
            } else if (iLIZ == StandardizedStickerType.DAILY.getType()) {
                i2 = 12;
            } else if (iLIZ == StandardizedStickerType.NEARBY_HASH_TAG.getType()) {
                i2 = 13;
            } else if (iLIZ == StandardizedStickerType.COMMENT_REPLY.getType()) {
                i2 = 4;
            } else if (iLIZ == StandardizedStickerType.VIDEO_REPLY.getType()) {
                i2 = 21;
            } else if (iLIZ == StandardizedStickerType.COMMENT_REPLY_NEW.getType()) {
                i2 = 22;
            } else if (iLIZ == StandardizedStickerType.GROOT.getType()) {
                i2 = 18;
            } else if (iLIZ == StandardizedStickerType.TEXT_TEMPLATE.getType()) {
                i2 = 23;
            } else {
                throw new IllegalStateException("Unsupported sticker type...");
            }
        } else {
            i2 = 0;
        }
        return new StickerItemModel(stickerId, path, str3, 0, false, i3, i4, i2);
    }
}

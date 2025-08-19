package X;

import android.graphics.RectF;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733080SiV {
    public static final C733290Siq LIZIZ(StickerItemModel stickerItemModel, boolean z) {
        float f;
        float f2;
        int i;
        boolean z2;
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        float f3 = stickerItemModel.currentOffsetX;
        float f4 = stickerItemModel.currentOffsetY;
        float f5 = stickerItemModel.scale;
        float f6 = stickerItemModel.rotateAngle;
        int i2 = stickerItemModel.startTime;
        int i3 = stickerItemModel.endTime;
        int i4 = stickerItemModel.uiStartTime;
        int i5 = stickerItemModel.uiEndTime;
        if (!stickerItemModel.enableScale) {
            f = f5;
            f2 = f5;
        } else {
            f = stickerItemModel.maxScale;
            f2 = stickerItemModel.minScale;
        }
        boolean z3 = stickerItemModel.enableRotate;
        boolean z4 = stickerItemModel.enableMoveHorizontal;
        boolean z5 = stickerItemModel.enablePan;
        boolean z6 = stickerItemModel.deletable;
        boolean z7 = stickerItemModel.isEnableInteraction;
        float f7 = stickerItemModel.x;
        float f8 = stickerItemModel.y;
        float f9 = stickerItemModel.w;
        float f10 = stickerItemModel.h;
        float f11 = stickerItemModel.ratio;
        if (stickerItemModel.inPixelTemplate) {
            i = stickerItemModel.layerWeight;
        } else {
            stickerItemModel.isMagnifier();
            i = 2;
        }
        if (!stickerItemModel.inPixelTemplate && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        return new C733290Siq(f3, f4, f7, f8, f9, f10, f11, f6, f5, f, f2, 0.0f, 0, i2, i3, i4, i5, i, 0, z7, false, false, z6, false, false, false, z2, false, z3, z4, z5, null, null, false, 0L, false, false, false, false, 0, -1951131648, 2047);
    }

    public static final StickerItemModel LIZ(C733480Sj9 c733480Sj9, int i) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(c733480Sj9, "<this>");
        StickerItemModel stickerItemModel = new StickerItemModel(c733480Sj9.L.LIZIZ.getStickerId(), c733480Sj9.L.LIZIZ.getPath(), c733480Sj9.L.LIZIZ.getExtra(), c733480Sj9.L.LIZIZ.getIndex(), true, c733480Sj9.LJJJLZIJ(), c733480Sj9.LJJIIZI(), c733480Sj9.L.LIZIZ.getInfoStickerType());
        stickerItemModel.uuid = c733480Sj9.L.LIZIZ.getStickerUuid();
        stickerItemModel.currentOffsetX = c733480Sj9.LJIL();
        stickerItemModel.currentOffsetY = c733480Sj9.LJJ();
        stickerItemModel.scale = c733480Sj9.LJJJJZI();
        stickerItemModel.rotateAngle = c733480Sj9.LJJJJLI();
        stickerItemModel.startTime = c733480Sj9.LJJJLZIJ();
        stickerItemModel.endTime = c733480Sj9.LJJIIZI();
        stickerItemModel.uiStartTime = c733480Sj9.x;
        stickerItemModel.uiEndTime = c733480Sj9.y;
        stickerItemModel.pinAlgorithmFile = c733480Sj9.L.LIZIZ.getPinAlgorithmFile();
        stickerItemModel.isPin = c733480Sj9.L.LIZIZ.isPin();
        C0SFO c0sfo = c733480Sj9.L;
        C733290Siq c733290Siq = c0sfo.LIZ;
        stickerItemModel.maxScale = c733290Siq.LJIIIZ;
        stickerItemModel.minScale = c733290Siq.LJIIJ;
        stickerItemModel.extra = c0sfo.LIZIZ.getExtra();
        stickerItemModel.extra2 = c733480Sj9.L.LIZIZ.getExtra2();
        stickerItemModel.extra3 = c733480Sj9.L.LIZIZ.getExtra3();
        C733290Siq c733290Siq2 = c733480Sj9.L.LIZ;
        stickerItemModel.enableRotate = c733290Siq2.LJJIIJ;
        stickerItemModel.enableMoveHorizontal = c733290Siq2.LJJIIJZLJL;
        float fLIZ = C901003Xh.LIZ(2.0f);
        RectF rectFLJJJJIZL = c733480Sj9.LJJJJIZL();
        rectFLJJJJIZL.inset(fLIZ, fLIZ);
        ViewParent parent = c733480Sj9.f2231O.LJJIIZ().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        C736350Snm.LIZ.getClass();
        int iLJ = C736350Snm.LJ(viewGroup);
        int iLIZJ = C736350Snm.LIZJ(viewGroup);
        if (iLJ != 1 && iLIZJ != 1) {
            stickerItemModel.w = rectFLJJJJIZL.width() / iLJ;
            float fHeight = rectFLJJJJIZL.height() / iLIZJ;
            stickerItemModel.h = fHeight;
            stickerItemModel.normalizedWidth = stickerItemModel.w;
            stickerItemModel.normalizedHeight = fHeight;
        }
        stickerItemModel.setDrawRect(C726540SVd.LIZ(c733480Sj9.LJJJJJ()));
        stickerItemModel.x = c733480Sj9.LJIL();
        stickerItemModel.y = c733480Sj9.LJJ();
        C0SFO c0sfo2 = c733480Sj9.L;
        stickerItemModel.ratio = c0sfo2.LIZ.LJI;
        stickerItemModel.mLyricInfo = c0sfo2.LIZIZ.getMLyricInfo();
        stickerItemModel.mLyricFontPath = c733480Sj9.L.LIZIZ.getMLyricFontPath();
        stickerItemModel.mLyricFontId = c733480Sj9.L.LIZIZ.getMLyricFontId();
        stickerItemModel.mLyricColor = c733480Sj9.L.LIZIZ.getMLyricColor();
        stickerItemModel.mLyricInPoint = c733480Sj9.L.LIZIZ.getMLyricInPoint();
        stickerItemModel.mLyricStartTime = c733480Sj9.L.LIZIZ.getMLyricStartTime();
        stickerItemModel.mLyricOutPoint = c733480Sj9.L.LIZIZ.getMLyricOutPoint();
        stickerItemModel.mLyricMusicLoop = c733480Sj9.L.LIZIZ.getMLyricMusicLoop();
        C0SFO c0sfo3 = c733480Sj9.L;
        C733290Siq c733290Siq3 = c0sfo3.LIZ;
        stickerItemModel.deletable = c733290Siq3.LJIL;
        stickerItemModel.isEnableInteraction = c733290Siq3.LJIJI;
        stickerItemModel.inPath = c0sfo3.LIZIZ.getInPath();
        stickerItemModel.inDuration = c733480Sj9.L.LIZIZ.getInDuration();
        stickerItemModel.outPath = c733480Sj9.L.LIZIZ.getOutPath();
        stickerItemModel.outDuration = c733480Sj9.L.LIZIZ.getOutDuration();
        stickerItemModel.layerWeight = i;
        stickerItemModel.stickerMobParams = c733480Sj9.i;
        stickerItemModel.isDynamicSticker = c733480Sj9.LJLILLLLZI();
        stickerItemModel.timeRangeType = c733480Sj9.D;
        stickerItemModel.iconUrl = c733480Sj9.L.LIZIZ.getIconUrl();
        stickerItemModel.hasEditTime = c733480Sj9.E;
        stickerItemModel.inPixelTemplate = c733480Sj9.L.LIZIZ.getInPixelTemplate();
        return stickerItemModel;
    }
}

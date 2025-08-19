package X;

import Y.AObjectS329S0200000_17;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0RtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714440RtX {
    public static void LIZ(C0S1H c0s1h, List<EffectPointModel> list, InfoStickerModel infoStickerModel, C908020Zcz<C713310Rri> c908020Zcz) {
        boolean z;
        int i;
        Objects.requireNonNull(c908020Zcz);
        if (list != null && !list.isEmpty()) {
            int i2 = 0;
            while (true) {
                if (i2 < list.size()) {
                    EffectPointModel effectPointModel = list.get(i2);
                    if (effectPointModel.getType() == 2 && effectPointModel.getKey().equals(ProfileManager.VERSION)) {
                        z = true;
                        i = 0;
                        break;
                    }
                    i2++;
                } else {
                    z = false;
                    i = 0;
                    break;
                }
            }
            while (i < list.size()) {
                EffectPointModel effectPointModel2 = list.get(i);
                if (effectPointModel2.getType() == 2) {
                    if (infoStickerModel != null && !C410370FwG.LIZ(infoStickerModel.stickers)) {
                        for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                            int i3 = stickerItemModel.startTime;
                            int i4 = stickerItemModel.uiStartTime;
                            if (i3 == i4 && stickerItemModel.endTime == stickerItemModel.uiEndTime) {
                                if (z) {
                                    int iLJJJJI = c0s1h.LJJJJI();
                                    int i5 = iLJJJJI - stickerItemModel.uiEndTime;
                                    int i6 = iLJJJJI - stickerItemModel.uiStartTime;
                                    stickerItemModel.startTime = i5;
                                    stickerItemModel.endTime = i6;
                                } else {
                                    int iLJJIJL = c0s1h.LJJIJL(i4);
                                    int iLJJIJL2 = c0s1h.LJJIJL(stickerItemModel.uiEndTime);
                                    stickerItemModel.startTime = iLJJIJL;
                                    stickerItemModel.endTime = iLJJIJL2;
                                }
                            }
                        }
                    }
                } else if (effectPointModel2.getStartPoint() == 0 && effectPointModel2.getEndPoint() == 0) {
                    if (z) {
                        int iLJJJJI2 = c0s1h.LJJJJI();
                        int uiEndPoint = iLJJJJI2 - effectPointModel2.getUiEndPoint();
                        int uiStartPoint = iLJJJJI2 - effectPointModel2.getUiStartPoint();
                        effectPointModel2.setStartPoint(uiEndPoint);
                        effectPointModel2.setEndPoint(uiStartPoint);
                    } else {
                        int iLJJIJL3 = c0s1h.LJJIJL(effectPointModel2.getUiStartPoint());
                        int iLJJIJL4 = c0s1h.LJJIJL(effectPointModel2.getUiEndPoint());
                        effectPointModel2.setStartPoint(iLJJIJL3);
                        effectPointModel2.setEndPoint(iLJJIJL4);
                    }
                }
                i++;
            }
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            EffectPointModel effectPointModel3 = list.get(i7);
            if (effectPointModel3.getType() != 2) {
                C713310Rri c713310RriLIZ = C713310Rri.LIZ(effectPointModel3.getStartPoint(), effectPointModel3.getResDir());
                c713310RriLIZ.LJ = effectPointModel3.getUiStartPoint();
                c713310RriLIZ.LJFF = effectPointModel3.getUiEndPoint();
                c713310RriLIZ.LJIIIIZZ = effectPointModel3.getSelectedColor();
                c713310RriLIZ.LJIIJJI = effectPointModel3.getKey();
                c713310RriLIZ.LJII = effectPointModel3.isFromEnd();
                c713310RriLIZ.LJIILJJIL = effectPointModel3.getCategory();
                c713310RriLIZ.LJIILIIL = effectPointModel3.getDuration();
                c713310RriLIZ.LJIILL = effectPointModel3.getExtra();
                C715310Ruw.LJ("", new AObjectS329S0200000_17(effectPointModel3, c713310RriLIZ, 2));
                c908020Zcz.setValue(c713310RriLIZ);
                C713310Rri c713310RriLIZIZ = C713310Rri.LIZIZ(effectPointModel3.getEndPoint());
                c713310RriLIZIZ.LJ = effectPointModel3.getUiStartPoint();
                c713310RriLIZIZ.LJFF = effectPointModel3.getUiEndPoint();
                c713310RriLIZIZ.LJII = effectPointModel3.isFromEnd();
                C715310Ruw.LJ("", new AObjectS329S0200000_17(effectPointModel3, c713310RriLIZ, 3));
                c908020Zcz.setValue(c713310RriLIZIZ);
            }
        }
    }
}

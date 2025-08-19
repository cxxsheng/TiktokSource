package X;

import com.bytedance.ies.nle.editor_jni.NLEChromaChannel;
import com.bytedance.ies.nle.editor_jni.NLEClassType;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEMask;
import com.bytedance.ies.nle.editor_jni.NLEMatrix;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLESegmentChromaChannel;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentMask;
import com.bytedance.ies.nle.editor_jni.NLESegmentSticker;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nlemediajava.DefaultNLEIdVEIndexMapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VEAmazingFilterParam;
import com.ss.android.vesdk.filterparam.VEAudioVolumeFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095890eW0 {
    public final DefaultNLEIdVEIndexMapper LIZ;
    public VEEditor LIZIZ;
    public NLEModel LIZJ;
    public final Gson LIZLLL;

    public final VEEditor LIZ() {
        VEEditor vEEditor = this.LIZIZ;
        if (vEEditor != null) {
            return vEEditor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("veEditor");
        return null;
    }

    public C1095890eW0(DefaultNLEIdVEIndexMapper indexMapper) {
        Intrinsics.checkNotNullParameter(indexMapper, "indexMapper");
        this.LIZ = indexMapper;
        this.LIZLLL = new Gson();
    }

    public final void LIZIZ(NLETrack track) {
        NLEModel nLEModel;
        NLETrackSlot next;
        int iIntValue;
        String strLIZ;
        Intrinsics.checkNotNullParameter(track, "track");
        ArrayList<NLETrackSlot> arrayListLJJLIIIIJ = track.LJJLIIIIJ();
        int i = 1;
        if (arrayListLJJLIIIIJ != null && !arrayListLJJLIIIIJ.isEmpty()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIIJ2 = track.LJJLIIIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIIJ2, "track.keyframeSlots");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIIJ2.iterator();
            while (it.hasNext()) {
                NLETrackSlot keyFrameSlot = it.next();
                Intrinsics.checkNotNullExpressionValue(keyFrameSlot, "keyFrameSlot");
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = track.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "nleTrack.slots");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (true) {
                    nLEModel = null;
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next.LJJLI().contains(keyFrameSlot.getUUID())) {
                            break;
                        }
                    } else {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = track.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "nleTrack.slots");
                        Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
                        while (it3.hasNext()) {
                            next = it3.next();
                            long jLJIIJJI = keyFrameSlot.LJIIJJI();
                            if (jLJIIJJI < next.LJIIJJI() || jLJIIJJI > next.LIZIZ()) {
                            }
                        }
                        return;
                    }
                }
                String slotId = next.getUUID();
                NLEModel nLEModel2 = this.LIZJ;
                if (nLEModel2 != null) {
                    nLEModel = nLEModel2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("nleModel");
                }
                NLEMatrix nLEMatrixLJJL = nLEModel.LJJL(keyFrameSlot);
                int iIntValue2 = -1;
                if (NLESegmentVideo.dynamicCast((NLENode) keyFrameSlot.LJJLIIIJILLIZJL()) == null) {
                    if (NLESegmentFilter.LIZ(keyFrameSlot.LJJLIIIJILLIZJL()) == null) {
                        if (NLESegmentAudio.dynamicCast((NLENode) keyFrameSlot.LJJLIIIJILLIZJL()) == null) {
                            NLESegmentSticker nLESegmentStickerLIZ = NLESegmentSticker.LIZ(keyFrameSlot.LJJLIIIJILLIZJL());
                            if (nLESegmentStickerLIZ != null) {
                                DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper = this.LIZ;
                                Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
                                Integer numLJIIJJI = defaultNLEIdVEIndexMapper.LJIIJJI(slotId);
                                if (numLJIIJJI == null) {
                                    iIntValue = -1;
                                } else {
                                    iIntValue = numLJIIJJI.intValue();
                                }
                                int iLIZ = C724860SOr.LIZ(keyFrameSlot.LJIIJJI());
                                NLEClassType classType = nLESegmentStickerLIZ.getClassType();
                                if (classType != null && C714100Rsz.LIZ[classType.ordinal()] == i) {
                                    strLIZ = C1095900eW1.LIZ(nLESegmentStickerLIZ, keyFrameSlot, "sticker_text", this.LIZLLL, nLEMatrixLJJL, false);
                                } else {
                                    strLIZ = C1095900eW1.LIZ(nLESegmentStickerLIZ, keyFrameSlot, "sticker_info", this.LIZLLL, nLEMatrixLJJL, false);
                                }
                                Integer numLJIIJ = this.LIZ.LJIIJ(slotId);
                                if (numLJIIJ != null) {
                                    int iIntValue3 = numLJIIJ.intValue();
                                    TransmitHandler transmitHandler = C1098040eZT.a;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("setStickerKeyFrame, filterIndex = ");
                                    sb.append(iIntValue3);
                                    sb.append(", stickerJson = ");
                                    sb.append(strLIZ);
                                    C1098040eZT.LIZJ("NLEKeyframe", StringBuilderCache.release(sb));
                                    int keyFrameParam = LIZ().setKeyFrameParam(iIntValue3, iIntValue, iLIZ, strLIZ);
                                    if (keyFrameParam != 0) {
                                        C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setStickerKeyFrame NLESegmentSticker error from ve : ", Integer.valueOf(keyFrameParam)));
                                    }
                                }
                            }
                        } else {
                            int iLIZ2 = C724860SOr.LIZ(keyFrameSlot.LJIIJJI());
                            NLESegmentAudio segment = NLESegmentAudio.dynamicCast((NLENode) keyFrameSlot.LJJLIIIJILLIZJL());
                            Intrinsics.checkNotNullExpressionValue(segment, "segment");
                            String strLIZ2 = C1095900eW1.LIZ(segment, keyFrameSlot, "audio volume filter", this.LIZLLL, nLEMatrixLJJL, false);
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper2 = this.LIZ;
                            Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
                            Integer numLJIILIIL = defaultNLEIdVEIndexMapper2.LJIILIIL(slotId, new VEAudioVolumeFilterParam(), "audio volume filter");
                            if (numLJIILIIL != null) {
                                int iIntValue4 = numLJIILIIL.intValue();
                                TransmitHandler transmitHandler2 = C1098040eZT.a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("setAudioKeyFrame, filterIndex = ");
                                sb2.append(iIntValue4);
                                sb2.append(", audioJson = ");
                                sb2.append(strLIZ2);
                                C1098040eZT.LIZJ("NLEKeyframe", StringBuilderCache.release(sb2));
                                int keyFrameParam2 = LIZ().setKeyFrameParam(iIntValue4, -1, iLIZ2, strLIZ2);
                                if (keyFrameParam2 != 0) {
                                    C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setAudioKeyFrame NLESegmentAudio error from ve : ", Integer.valueOf(keyFrameParam2)));
                                }
                            }
                        }
                    } else {
                        int iLIZ3 = C724860SOr.LIZ(keyFrameSlot.LJIIJJI());
                        NLESegmentFilter segment2 = NLESegmentFilter.LIZ(keyFrameSlot.LJJLIIIJILLIZJL());
                        Intrinsics.checkNotNullExpressionValue(segment2, "segment");
                        String strLIZLLL = segment2.LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "segment.filterName");
                        String strLIZ3 = C1095900eW1.LIZ(segment2, keyFrameSlot, strLIZLLL, this.LIZLLL, nLEMatrixLJJL, false);
                        DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper3 = this.LIZ;
                        Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
                        Integer numLJIIIZ = defaultNLEIdVEIndexMapper3.LJIIIZ(slotId);
                        if (numLJIIIZ != null) {
                            int iIntValue5 = numLJIIIZ.intValue();
                            TransmitHandler transmitHandler3 = C1098040eZT.a;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("setFilterKeyFrame, filterIndex = ");
                            sb3.append(iIntValue5);
                            sb3.append(", filterJson = ");
                            sb3.append(strLIZ3);
                            C1098040eZT.LIZJ("NLEKeyframe", StringBuilderCache.release(sb3));
                            int keyFrameParam3 = LIZ().setKeyFrameParam(iIntValue5, -1, iLIZ3, strLIZ3);
                            if (keyFrameParam3 != 0) {
                                C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setFilterKeyFrame NLESegmentFilter error from ve : ", Integer.valueOf(keyFrameParam3)));
                            }
                        }
                    }
                } else {
                    DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper4 = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(slotId, "slotId");
                    Integer numLJIIJJI2 = defaultNLEIdVEIndexMapper4.LJIIJJI(slotId);
                    if (numLJIIJJI2 != null) {
                        iIntValue2 = numLJIIJJI2.intValue();
                    }
                    int iLIZ4 = C724860SOr.LIZ(keyFrameSlot.LJIIJJI());
                    NLESegmentVideo videoSegment = NLESegmentVideo.dynamicCast((NLENode) keyFrameSlot.LJJLIIIJILLIZJL());
                    Intrinsics.checkNotNullExpressionValue(videoSegment, "videoSegment");
                    boolean z = false;
                    String strLIZ4 = C1095900eW1.LIZ(videoSegment, keyFrameSlot, "canvas blend", this.LIZLLL, nLEMatrixLJJL, false);
                    Integer numLJIILIIL2 = this.LIZ.LJIILIIL(slotId, new VEVideoTransformFilterParam(), "canvas blend");
                    if (numLJIILIIL2 != null) {
                        int iIntValue6 = numLJIILIIL2.intValue();
                        TransmitHandler transmitHandler4 = C1098040eZT.a;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("setVideoKeyFrame, filterIndex = ");
                        sb4.append(iIntValue6);
                        sb4.append(", videoJson = ");
                        sb4.append(strLIZ4);
                        C1098040eZT.LIZJ("NLEKeyframe", StringBuilderCache.release(sb4));
                        int keyFrameParam4 = LIZ().setKeyFrameParam(iIntValue6, iIntValue2, iLIZ4, strLIZ4);
                        if (keyFrameParam4 != 0) {
                            C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setVideoKeyFrame NLESegmentVideo error from ve : ", Integer.valueOf(keyFrameParam4)));
                        }
                    }
                    ArrayList<NLEChromaChannel> arrayListLJJJLIIL = keyFrameSlot.LJJJLIIL();
                    if (arrayListLJJJLIIL != null) {
                        Iterator<NLEChromaChannel> it4 = arrayListLJJJLIIL.iterator();
                        while (it4.hasNext()) {
                            NLESegmentChromaChannel nLESegmentChromaChannelLJJJI = it4.next().LJJJI();
                            Intrinsics.checkNotNullExpressionValue(nLESegmentChromaChannelLJJJI, "it.segment");
                            nLEMatrixLJJL = nLEMatrixLJJL;
                            z = z;
                            String strLIZ5 = C1095900eW1.LIZ(nLESegmentChromaChannelLJJJI, keyFrameSlot, "chroma", this.LIZLLL, nLEMatrixLJJL, z);
                            Integer numLJIILIIL3 = this.LIZ.LJIILIIL(slotId, new VEAmazingFilterParam(), "chroma");
                            if (numLJIILIIL3 != null) {
                                int iIntValue7 = numLJIILIIL3.intValue();
                                TransmitHandler transmitHandler5 = C1098040eZT.a;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("setChromaKeyFrame, filterIndex = ");
                                sb5.append(iIntValue7);
                                sb5.append(", chromaJson = ");
                                sb5.append(strLIZ5);
                                C1098040eZT.LIZJ("NLEKeyframe", StringBuilderCache.release(sb5));
                                int keyFrameParam5 = LIZ().setKeyFrameParam(iIntValue7, iIntValue2, iLIZ4, strLIZ5);
                                if (keyFrameParam5 != 0) {
                                    C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setChromaKeyFrame NLESegmentVideo error from ve : ", Integer.valueOf(keyFrameParam5)));
                                }
                            }
                        }
                    }
                    ArrayList<NLEMask> arrayListLJJLIIIJJI = keyFrameSlot.LJJLIIIJJI();
                    if (arrayListLJJLIIIJJI != null) {
                        Iterator<NLEMask> it5 = arrayListLJJLIIIJJI.iterator();
                        while (it5.hasNext()) {
                            NLESegmentMask nLESegmentMaskLJJJI = it5.next().LJJJI();
                            Intrinsics.checkNotNullExpressionValue(nLESegmentMaskLJJJI, "it.segment");
                            nLEMatrixLJJL = nLEMatrixLJJL;
                            z = z;
                            String strLIZ6 = C1095900eW1.LIZ(nLESegmentMaskLJJJI, keyFrameSlot, "mask_filter", this.LIZLLL, nLEMatrixLJJL, z);
                            Integer numLJIILIIL4 = this.LIZ.LJIILIIL(slotId, new VEAmazingFilterParam(), "mask_filter");
                            if (numLJIILIIL4 != null) {
                                int iIntValue8 = numLJIILIIL4.intValue();
                                TransmitHandler transmitHandler6 = C1098040eZT.a;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("setMaskKeyFrame, filterIndex = ");
                                sb6.append(iIntValue8);
                                sb6.append(", maskJson = ");
                                sb6.append(strLIZ6);
                                C1098040eZT.LIZJ("NLEKeyframe", StringBuilderCache.release(sb6));
                                int keyFrameParam6 = LIZ().setKeyFrameParam(iIntValue8, iIntValue2, iLIZ4, strLIZ6);
                                if (keyFrameParam6 != 0) {
                                    C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setMaskKeyFrame NLESegmentVideo error from ve : ", Integer.valueOf(keyFrameParam6)));
                                }
                            }
                        }
                    }
                    ArrayList<NLEFilter> arrayListLJJJLZIJ = keyFrameSlot.LJJJLZIJ();
                    if (arrayListLJJJLZIJ != null) {
                        Iterator<NLEFilter> it6 = arrayListLJJJLZIJ.iterator();
                        while (it6.hasNext()) {
                            NLEFilter next2 = it6.next();
                            NLESegmentFilter nLESegmentFilterLJJJJ = next2.LJJJJ();
                            Intrinsics.checkNotNullExpressionValue(nLESegmentFilterLJJJJ, "it.segment");
                            String strLIZLLL2 = next2.LJJJJ().LIZLLL();
                            Intrinsics.checkNotNullExpressionValue(strLIZLLL2, "it.segment.filterName");
                            nLEMatrixLJJL = nLEMatrixLJJL;
                            z = z;
                            String strLIZ7 = C1095900eW1.LIZ(nLESegmentFilterLJJJJ, keyFrameSlot, strLIZLLL2, this.LIZLLL, nLEMatrixLJJL, z);
                            DefaultNLEIdVEIndexMapper defaultNLEIdVEIndexMapper5 = this.LIZ;
                            VEAmazingFilterParam vEAmazingFilterParam = new VEAmazingFilterParam();
                            String strLIZLLL3 = next2.LJJJJ().LIZLLL();
                            Intrinsics.checkNotNullExpressionValue(strLIZLLL3, "it.segment.filterName");
                            Integer numLJIILIIL5 = defaultNLEIdVEIndexMapper5.LJIILIIL(slotId, vEAmazingFilterParam, strLIZLLL3);
                            if (numLJIILIIL5 != null) {
                                int iIntValue9 = numLJIILIIL5.intValue();
                                TransmitHandler transmitHandler7 = C1098040eZT.a;
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("setFilterKeyFrame, filterIndex = ");
                                sb7.append(iIntValue9);
                                sb7.append(", filterJson = ");
                                sb7.append(strLIZ7);
                                C1098040eZT.LIZJ("NLEKeyframe", StringBuilderCache.release(sb7));
                                int keyFrameParam7 = LIZ().setKeyFrameParam(iIntValue9, iIntValue2, iLIZ4, strLIZ7);
                                if (keyFrameParam7 != 0) {
                                    C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setFilterKeyFrame NLESegmentVideo error from ve : ", Integer.valueOf(keyFrameParam7)));
                                }
                            }
                        }
                    }
                    String strLIZ8 = C1095900eW1.LIZ(videoSegment, keyFrameSlot, "audio volume filter", this.LIZLLL, nLEMatrixLJJL, z);
                    Integer numLJIILIIL6 = this.LIZ.LJIILIIL(slotId, new VEAudioVolumeFilterParam(), "audio volume filter");
                    if (numLJIILIIL6 != null) {
                        int iIntValue10 = numLJIILIIL6.intValue();
                        TransmitHandler transmitHandler8 = C1098040eZT.a;
                        C1098040eZT.LIZJ("NLEKeyframe", "setVideoVolumeKeyFrame, filterIndex = " + iIntValue10 + ", videoVolumeJson = " + strLIZ8);
                        int keyFrameParam8 = LIZ().setKeyFrameParam(iIntValue10, iIntValue2, iLIZ4, strLIZ8);
                        if (keyFrameParam8 != 0) {
                            C1098040eZT.LJFF("NLEKeyframe", Intrinsics.stringPlus("setVideoVolumeKeyFrame NLESegmentVideo error from ve : ", Integer.valueOf(keyFrameParam8)));
                        }
                    }
                }
                i = 1;
            }
        }
    }
}

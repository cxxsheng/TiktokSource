package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.publish.ImageSupportDynamicReadTextExtractSoundSwitch;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.TemplateMusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.biz.effect.VolumeAdjustmentOpt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Shx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732740Shx {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJFF(CreationData creationData, InfiniPackData packData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        if (C732750Shy.LIZ()) {
            return LIZLLL(creationData, packData);
        }
        return false;
    }

    public static boolean LIZLLL(CreationData creationData, InfiniPackData packData) {
        double voiceVolume;
        SlideGenericTemplateModel slideGenericTemplateModel;
        TemplateMusicInfo templateMusicInfo;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        if (creationData.getSafeData().getNeedUploadAudioFrame() || packData.getAudioEffectData() != null) {
            return true;
        }
        if (InfiniPackDataReviewerExtKt.LJJI(packData)) {
            if (CreationReviewerExtKt.LLLLLLZ(creationData)) {
                Lazy lazy = ImageSupportDynamicReadTextExtractSoundSwitch.LIZ;
                if (!((Boolean) ImageSupportDynamicReadTextExtractSoundSwitch.LIZ.getValue()).booleanValue() || CreationReviewerExtKt.Z(creationData)) {
                    return false;
                }
            }
            return true;
        }
        if (CreationReviewerExtKt.LL(creationData)) {
            return true;
        }
        if (CreationReviewerExtKt.LLLJ(creationData) || CreationReviewerExtKt.a(creationData) || CreationReviewerExtKt.LLZLL(creationData) || CreationReviewerExtKt.LLJL(creationData) || InfiniPackDataReviewerExtKt.LJJJJJL(packData)) {
            return false;
        }
        if (VolumeAdjustmentOpt.LIZ() && InfiniPackDataReviewerExtKt.LJJIIJ(packData)) {
            InfiniEditEffectData editPageEffectData = packData.getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (templateMusicInfo = slideGenericTemplateModel.getTemplateMusicInfo()) != null) {
                voiceVolume = templateMusicInfo.getOriginVoice();
            }
            return false;
        }
        voiceVolume = creationData.getEditorData().getAudioData().getMusicModel().getVoiceVolume();
        if (voiceVolume > 0.0d) {
            if (creationData.getAdvanceEditorModel().getNeedExtractAudioFrames()) {
                return true;
            }
            String musicFilePath = creationData.getEditorData().getAudioData().getMusicFilePath();
            if (musicFilePath != null && musicFilePath.length() != 0) {
                if (CreationReviewerExtKt.K(creationData, InfiniResourceMode.IMAGE)) {
                    return false;
                }
                if (CreationReviewerExtKt.y(creationData) || packData.hasOriginalSoundFile()) {
                    return true;
                }
                if (InfiniPackDataReviewerExtKt.LJJJJL(packData) && !CreationReviewerExtKt.LLJJIII(creationData)) {
                    return true;
                }
                return false;
            }
            if (VolumeAdjustmentOpt.LIZ() && InfiniPackDataReviewerExtKt.LJJIIJ(packData) && voiceVolume > 0.0d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static int LIZJ(String outFile, CreationData creationData, InfiniPackData packData) {
        String strLJ;
        NLEResourceNode resource;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        if (VolumeAdjustmentOpt.LIZ() && CreationReviewerExtKt.LLIILII(creationData)) {
            NLEModel nLEModel = new NLEModel();
            String nleString = packData.getNleString();
            if (nleString == null) {
                return -100;
            }
            NLEModel nLEModelLJIIIZ = C0SR6.LIZ(nleString).LIZ.LJIIIZ();
            C711630Rp0 c711630Rp0LIZLLL = C709960RmJ.LIZLLL();
            Intrinsics.checkNotNull(nLEModelLJIIIZ);
            List<NLETrackSlot> listLIZ = c711630Rp0LIZLLL.LIZ(nLEModelLJIIIZ);
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it2.hasNext()) {
                    NLETrackSlot next2 = it2.next();
                    if (!listLIZ.contains(next2)) {
                        next.LJL(next2);
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        NLESegment nLESegmentLJJLIIIJILLIZJL = next2.LJJLIIIJILLIZJL();
                        if (nLESegmentLJJLIIIJILLIZJL != null && (resource = nLESegmentLJJLIIIJILLIZJL.getResource()) != null) {
                            strLJ = resource.LJ();
                        } else {
                            strLJ = null;
                        }
                        int iCheckAudioFile = VEUtils.checkAudioFile(strLJ);
                        C0SJA c0sja = C0SJA.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("extractAudio ");
                        sb.append(next2.getUUID());
                        sb.append(' ');
                        sb.append(iCheckAudioFile);
                        sb.append(" cost: ");
                        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
                        if (iCheckAudioFile != 0) {
                            next.LJL(next2);
                        }
                    }
                }
                Intrinsics.checkNotNullExpressionValue(next.LJJLIIIJLLLLLLLZ(), "getSlots(...)");
                if (!r0.isEmpty()) {
                    nLEModel.LJJJI(next);
                }
            }
            return NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEMediaUtil_detachAudioStreamFile__SWIG_0(outFile, NLEModel.LJJJJL(nLEModel), nLEModel)).ordinal();
        }
        C1G59.LJIILIIL(C0GHI.LIZIZ, "OriginalSoundSeparator fallback");
        return LIZIZ(outFile, creationData, packData);
    }

    public static NLEError LIZ(NLEModel curNLEModel, String outFile, CreationData creationData) {
        ArrayList arrayList;
        String strLJ;
        NLEResourceNode resource;
        Intrinsics.checkNotNullParameter(curNLEModel, "curNLEModel");
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        NLEModel nLEModel = new NLEModel();
        if (CreationReviewerExtKt.LLLFF(creationData)) {
            ArrayList<NLETrack> arrayListLJJLIIIJL = curNLEModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (C712020Rpd.LJIILLIIL(nLETrack) == NLETrackType.VIDEO && nLETrack.LJJLIIIJ()) {
                    arrayList.add(next);
                }
            }
        } else {
            ArrayList<NLETrack> arrayListLJJLIIIJL2 = curNLEModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL2, "getTracks(...)");
            arrayList = new ArrayList();
            Iterator<NLETrack> it2 = arrayListLJJLIIIJL2.iterator();
            while (it2.hasNext()) {
                NLETrack next2 = it2.next();
                NLETrack nLETrack2 = next2;
                Intrinsics.checkNotNull(nLETrack2);
                if (C712020Rpd.LJIILLIIL(nLETrack2) == NLETrackType.VIDEO) {
                    arrayList.add(next2);
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            NLETrack nLETrack3 = (NLETrack) it3.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack3.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it4.hasNext()) {
                NLETrackSlot next3 = it4.next();
                long jCurrentTimeMillis = System.currentTimeMillis();
                NLESegment nLESegmentLJJLIIIJILLIZJL = next3.LJJLIIIJILLIZJL();
                if (nLESegmentLJJLIIIJILLIZJL != null && (resource = nLESegmentLJJLIIIJILLIZJL.getResource()) != null) {
                    strLJ = resource.LJ();
                } else {
                    strLJ = null;
                }
                int iCheckAudioFile = VEUtils.checkAudioFile(strLJ);
                C0SJA c0sja = C0SJA.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("extractAudio & checkAudioFile cost: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ToolsLogUtil.d(c0sja, StringBuilderCache.release(sb));
                if (iCheckAudioFile != 0) {
                    nLETrack3.LJL(next3);
                }
            }
            Intrinsics.checkNotNullExpressionValue(nLETrack3.LJJLIIIJLLLLLLLZ(), "getSlots(...)");
            if (!r0.isEmpty()) {
                nLEModel.LJJJI(nLETrack3);
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL3 = curNLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL3, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it5 = arrayListLJJLIIIJL3.iterator();
        while (it5.hasNext()) {
            NLETrack next4 = it5.next();
            NLETrack nLETrack4 = next4;
            Intrinsics.checkNotNull(nLETrack4);
            if (C712020Rpd.LJIILJJIL(nLETrack4)) {
                arrayList2.add(next4);
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            nLEModel.LJJJI((NLETrack) it6.next());
        }
        NLEError nLEErrorSwigToEnum = NLEError.swigToEnum(NLEMediaPublicJniJNI.NLEMediaUtil_detachAudioStreamFile__SWIG_0(outFile, NLEModel.LJJJJL(nLEModel), nLEModel));
        Intrinsics.checkNotNullExpressionValue(nLEErrorSwigToEnum, "detachAudioStreamFile(...)");
        return nLEErrorSwigToEnum;
    }

    public static int LIZIZ(String outFile, CreationData creationData, InfiniPackData packData) {
        boolean z;
        MultiEditVideoRecordData multiEditVideoRecordData;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        if (CreationReviewerExtKt.LLZLLIL(creationData) && Intrinsics.areEqual(creationData.getEditReportModel().getContentType(), UGCMonitor.TYPE_VIDEO)) {
            z = true;
        } else {
            z = false;
        }
        if (z || (CreationReviewerExtKt.LLZLLIL(creationData) && Intrinsics.areEqual(creationData.getEditReportModel().getContentType(), "duet_video"))) {
            MultiEditVideoStatusRecordData multiEditVideoRecordData2 = creationData.getShootModel().getMultiEditVideoRecordData();
            if (multiEditVideoRecordData2 != null && (multiEditVideoRecordData = multiEditVideoRecordData2.curMultiEditVideoRecordData) != null) {
                VERecordData vERecordDataLIZJ = C0S71.LIZJ(multiEditVideoRecordData);
                List<VERecordData.VERecordSegmentData> segmentData = vERecordDataLIZJ.getSegmentData();
                Intrinsics.checkNotNullExpressionValue(segmentData, "getSegmentData(...)");
                for (VERecordData.VERecordSegmentData vERecordSegmentData : segmentData) {
                    String str = vERecordSegmentData.mAudio;
                    if (str == null || str.length() == 0) {
                        String str2 = vERecordSegmentData.mVideo;
                        if (str2 != null && StringsKt__StringsJVMKt.endsWith$default(str2, ".mp4", false, 2, null)) {
                            vERecordSegmentData.mAudio = vERecordSegmentData.mVideo;
                        }
                    }
                }
                Pair<Integer, Integer> playInOutTime = multiEditVideoRecordData.getPlayInOutTime();
                Intrinsics.checkNotNullExpressionValue(playInOutTime, "getPlayInOutTime(...)");
                vERecordDataLIZJ.setTimeRange(((Number) playInOutTime.first).longValue() * 1000, ((Number) playInOutTime.second).longValue() * 1000);
                return VEUtils.getAudioFromRecordData(outFile, vERecordDataLIZJ, 1, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
            }
            return -999;
        }
        String nleString = packData.getNleString();
        if (nleString == null) {
            return -100;
        }
        PackEditor packEditor = C0SR6.LIZ(nleString);
        Intrinsics.checkNotNullParameter(packEditor, "packEditor");
        List<InterfaceC732090Sgu> listLLJ = packEditor.LJIIJ().LLJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLLJ) {
            if (((InterfaceC732090Sgu) obj).getResourceInfo().getSecond().intValue() == 3) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        String[] strArr = new String[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        long[] jArr3 = new long[2];
        float[] fArr = new float[size];
        int size2 = arrayList.size();
        long trimDuration = 0;
        for (int i = 0; i < size2; i++) {
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) arrayList.get(i);
            strArr[i] = interfaceC732090Sgu.getResourceInfo().getFirst();
            if (interfaceC732090Sgu.LJJIJ() != null) {
                ClipTrimDecoration clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ();
                jArr[i] = clipTrimDecorationLJJIJ.getResourceStartTime();
                jArr2[i] = clipTrimDecorationLJJIJ.getResourceEndTime();
                fArr[i] = clipTrimDecorationLJJIJ.getSpeedInTrack();
                trimDuration += clipTrimDecorationLJJIJ.getTrimDuration();
            } else {
                jArr[i] = -1;
                jArr2[i] = -1;
                fArr[i] = 1.0f;
            }
        }
        if (trimDuration <= 0) {
            jArr3[0] = -1;
            jArr3[1] = -1;
        } else {
            jArr3[0] = 0;
            jArr3[1] = trimDuration;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("boundary:");
        sb.append(jArr3[0]);
        sb.append(", ");
        sb.append(jArr3[1]);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return VEUtils.detachAudioFromVideos(outFile, strArr, jArr, jArr2, jArr3[0], jArr3[1], fArr, 1, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
    }

    public static int LJ(String outFile, CreationData creationData, InfiniPackData packData) {
        int i;
        InteractStickerStruct flashMobStickerStruct;
        FlashMobInfoStruct flashMobInfoStruct;
        List<StickerItemModel> list;
        int i2;
        VEEditor vEEditor;
        float voiceVolume;
        InteractStickerStruct flashMobStickerStruct2;
        FlashMobInfoStruct flashMobInfoStruct2;
        List<StickerItemModel> list2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(outFile, "outFile");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(outFile);
        sb.append("_temp");
        final String strRelease = StringBuilderCache.release(sb);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("textReadVoiceExtractor mixReadTextAudio # initAudioPath path:");
        sb2.append(strRelease);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("textReadVoiceExtractor mixReadTextAudio # source.mEncodedAudioOutputFile:");
        sb3.append(outFile);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb3));
        if (FileUtils.LIZJ(outFile)) {
            FileUtils.LJFF(outFile, strRelease);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -999;
        try {
            String creationId = creationData.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            VEEditor vEEditor2 = new VEEditor(C2268221DjV.LIZ().LJJIIJ().LJJIJIIJI(creationId).getPath());
            int iCheckAudioFile = VEUtils.checkAudioFile(strRelease);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("textReadVoiceExtractor VideoUtils.checkAudioFile(initAudioPath): ");
            sb4.append(iCheckAudioFile);
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb4));
            Integer numValueOf = null;
            if (iCheckAudioFile != 0) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                InfoStickerModel infoStickerModel = packData.getStickerData().getInfoStickerModel();
                if (infoStickerModel != null && (list2 = infoStickerModel.stickers) != null) {
                    for (StickerItemModel stickerItemModel : list2) {
                        if (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker()) {
                            SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, SimpleTextStickerData.class);
                            if (simpleTextStickerData != null && !TextUtils.isEmpty(simpleTextStickerData.getAudioTrackFilePath()) && simpleTextStickerData.getHasReadTextAudio()) {
                                arrayList.add(simpleTextStickerData.getAudioTrackFilePath());
                                arrayList2.add(Integer.valueOf(simpleTextStickerData.getStartTime()));
                                arrayList3.add(Integer.valueOf(simpleTextStickerData.getStartTime() + simpleTextStickerData.getAudioTrackDuration()));
                            }
                        }
                    }
                }
                if (CreationReviewerExtKt.LL(creationData) && (flashMobStickerStruct2 = creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct()) != null && (flashMobInfoStruct2 = flashMobStickerStruct2.flashMobInfo) != null && !TextUtils.isEmpty(flashMobInfoStruct2.audioTrackFilePath) && flashMobInfoStruct2.hasReadTextAudio) {
                    arrayList.add(flashMobInfoStruct2.audioTrackFilePath);
                    arrayList2.add(Integer.valueOf(flashMobInfoStruct2.startTime));
                    arrayList3.add(Integer.valueOf(flashMobInfoStruct2.startTime + flashMobInfoStruct2.audioTrackDuration));
                }
                arrayList.size();
                int[] iArr = new int[arrayList.size()];
                int[] iArr2 = new int[arrayList.size()];
                float[] fArr = new float[arrayList.size()];
                int i3 = 0;
                Arrays.fill(iArr, 0);
                Arrays.fill(iArr2, -1);
                Arrays.fill(fArr, 1.0f);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) next;
                    if (i3 == 0) {
                        int iInitOnlyAudio = vEEditor2.initOnlyAudio(new String[]{str}, new int[]{0}, new int[]{-1}, new float[]{1.0f});
                        C0GHI c0ghi2 = C0GHI.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("textReadVoiceExtractor initIndex:");
                        sb5.append(iInitOnlyAudio);
                        C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb5));
                        if (ABManager.getInstance().getBooleanValue(true, "fix_voice_clone", 31744, true)) {
                            voiceVolume = 1.0f;
                        } else {
                            voiceVolume = (float) creationData.getEditorData().getAudioData().getMusicModel().getVoiceVolume();
                        }
                        vEEditor2.setVolume(iInitOnlyAudio, 1, voiceVolume);
                        vEEditor = vEEditor2;
                    } else {
                        int iIntValue = ((Number) arrayList2.get(i3)).intValue();
                        int iIntValue2 = ((Number) arrayList3.get(i3)).intValue();
                        int i5 = iIntValue2 - iIntValue;
                        vEEditor = vEEditor2;
                        int iAddAudioTrack = vEEditor.addAudioTrack(str, 0, i5, iIntValue, iIntValue2, false);
                        C0GHI c0ghi3 = C0GHI.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("textReadVoiceExtractor trackIndex:");
                        sb6.append(iAddAudioTrack);
                        sb6.append(" startTime: ");
                        sb6.append(iIntValue);
                        sb6.append(" duration:");
                        sb6.append(i5);
                        C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb6));
                        vEEditor.setVolume(iAddAudioTrack, 1, 1.0f);
                    }
                    vEEditor2 = vEEditor;
                    i3 = i4;
                }
                i = 1;
            } else {
                vEEditor2.setVolume(vEEditor2.initOnlyAudio(new String[]{strRelease}, new int[]{0}, new int[]{-1}, new float[]{1.0f}), 1, (float) creationData.getEditorData().getAudioData().getMusicModel().getVoiceVolume());
                InfoStickerModel infoStickerModel2 = packData.getStickerData().getInfoStickerModel();
                if (infoStickerModel2 != null && (list = infoStickerModel2.stickers) != null) {
                    for (StickerItemModel stickerItemModel2 : list) {
                        if (stickerItemModel2.isTextSticker() || stickerItemModel2.isTextTemplateSticker()) {
                            SimpleTextStickerData simpleTextStickerData2 = (SimpleTextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel2.extra, SimpleTextStickerData.class);
                            C0GHI c0ghi4 = C0GHI.LIZIZ;
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("textReadVoiceExtractor audioTrackFilePath: ");
                            sb7.append(simpleTextStickerData2.getAudioTrackFilePath());
                            C1G59.LJIILIIL(c0ghi4, StringBuilderCache.release(sb7));
                            if (!TextUtils.isEmpty(simpleTextStickerData2.getAudioTrackFilePath()) && simpleTextStickerData2.getHasReadTextAudio()) {
                                int iAddAudioTrack2 = vEEditor2.addAudioTrack(simpleTextStickerData2.getAudioTrackFilePath(), 0, simpleTextStickerData2.getAudioTrackDuration(), simpleTextStickerData2.getStartTime(), simpleTextStickerData2.getStartTime() + simpleTextStickerData2.getAudioTrackDuration(), false);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("textReadVoiceExtractor startTime: ");
                                sb8.append(simpleTextStickerData2.getStartTime());
                                sb8.append(" duration:");
                                sb8.append(simpleTextStickerData2.getAudioTrackDuration());
                                C1G59.LJIILIIL(c0ghi4, StringBuilderCache.release(sb8));
                                vEEditor2.setVolume(iAddAudioTrack2, 1, 1.0f);
                            }
                        }
                    }
                }
                if (CreationReviewerExtKt.LL(creationData) && (flashMobStickerStruct = creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct()) != null && (flashMobInfoStruct = flashMobStickerStruct.flashMobInfo) != null && !TextUtils.isEmpty(flashMobInfoStruct.audioTrackFilePath) && flashMobInfoStruct.hasReadTextAudio) {
                    String str2 = flashMobInfoStruct.audioTrackFilePath;
                    int i6 = flashMobInfoStruct.audioTrackDuration;
                    int i7 = flashMobInfoStruct.startTime;
                    vEEditor2.setVolume(vEEditor2.addAudioTrack(str2, 0, i6, i7, i7 + i6, false), 1, 1.0f);
                }
                i = 1;
            }
            vEEditor2.setPageMode(i);
            VEAudioEncodeSettings.Builder builder = new VEAudioEncodeSettings.Builder();
            builder.setSampleRate(16000);
            builder.setChannelCount(2);
            builder.setBps(128000);
            VEAudioEncodeSettings vEAudioEncodeSettingsBuild = builder.Build();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            boolean zCompileOnlyAudio = vEEditor2.compileOnlyAudio(outFile, vEAudioEncodeSettingsBuild, new VEListener.VEEditorCompileListener() { // from class: X.0Kt5
                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileProgress(float f) {
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileDone() {
                    intRef.element = 0;
                    countDownLatch.countDown();
                    FileUtils.LJIJI(strRelease);
                }

                @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                public final void onCompileError(int i8, int i9, float f, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    intRef.element = i8;
                    countDownLatch.countDown();
                }
            });
            if (zCompileOnlyAudio) {
                i2 = 0;
            } else {
                i2 = -1;
            }
            UploadFrameMonitorHelper.LJIILLIIL(creationData, i2, "text audio check error");
            if (zCompileOnlyAudio) {
                try {
                    countDownLatch.await(40000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.ut.inf48", "tereavoiext7", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
            VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(outFile);
            if (audioFileInfo != null) {
                InfoStickerModel infoStickerModel3 = packData.getStickerData().getInfoStickerModel();
                if (infoStickerModel3 != null) {
                    infoStickerModel3.mTextAudioLength = audioFileInfo.duration;
                }
                C0GHI c0ghi5 = C0GHI.LIZIZ;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("textReadVoiceExtractor mTextAudioLength:");
                InfoStickerModel infoStickerModel4 = packData.getStickerData().getInfoStickerModel();
                if (infoStickerModel4 != null) {
                    numValueOf = Integer.valueOf(infoStickerModel4.mTextAudioLength);
                }
                sb9.append(numValueOf);
                sb9.append(" pack:");
                sb9.append(packData.getUuid());
                sb9.append(" infoStickerModel:");
                sb9.append(packData.getStickerData().getInfoStickerModel());
                C1G59.LJIILIIL(c0ghi5, StringBuilderCache.release(sb9));
            }
            vEEditor2.destroy();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.ut.inf48", "tereavoiext7", "java/lang/Throwable", ProfileManager.VERSION);
            C0GHI c0ghi6 = C0GHI.LIZIZ;
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("textReadVoiceExtractor mixReadTextAudio failed, cause by: ");
            sb10.append(th.getLocalizedMessage());
            C1G59.LJI(c0ghi6, StringBuilderCache.release(sb10));
        }
        return intRef.element;
    }
}

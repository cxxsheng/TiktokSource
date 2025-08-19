package X;

import Y.AObjectS5S1001000_11;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameExtractorHelper;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Shz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732760Shz {
    public int LIZ = -999;

    public final void LIZ(VideoPublishEditModel videoPublishEditModel) {
        String strAudioPath;
        int iDetachAudioFromVideos;
        int duration;
        char c;
        int i;
        int i2;
        int i3;
        FlashMobInfoStruct flashMobInfoStruct;
        FlashMobInfoStruct flashMobInfoStruct2;
        List<MultiEditVideoSegmentRecordData> list;
        List<MultiEditVideoSegmentRecordData> list2;
        if (UploadFrameExtractorHelper.LJII(videoPublishEditModel)) {
            new File(C1FEY.LJIIJ).mkdirs();
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mixed record fastimport:");
            sb.append(videoPublishEditModel.isFastImport());
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            int i4 = 0;
            if ((!videoPublishEditModel.isMultiVideoEdit() || videoPublishEditModel.isCanvas()) && !videoPublishEditModel.isKtvMode()) {
                if (videoPublishEditModel.isFastImport()) {
                    ArrayList arrayList = new ArrayList();
                    for (int i5 = 0; i5 < videoPublishEditModel.getPreviewInfo().getVideoList().size(); i5++) {
                        EditVideoSegment editVideoSegment = videoPublishEditModel.getPreviewInfo().getVideoList().get(i5);
                        C429380Glp c429380Glp = C429380Glp.LIZ;
                        String videoPath = editVideoSegment.getVideoPath();
                        c429380Glp.getClass();
                        if (!FileAdapterUtils.LJIJ(videoPath, false)) {
                            arrayList.add(editVideoSegment);
                        }
                    }
                    int size = arrayList.size();
                    String[] strArr = new String[size];
                    long[] jArr = new long[size];
                    long[] jArr2 = new long[size];
                    long[] jArr3 = new long[2];
                    float[] fArr = new float[size];
                    long sceneIn = videoPublishEditModel.getPreviewInfo().getSceneIn();
                    long sceneOut = videoPublishEditModel.getPreviewInfo().getSceneOut();
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        EditVideoSegment editVideoSegment2 = (EditVideoSegment) arrayList.get(i6);
                        strArr[i6] = editVideoSegment2.getVideoPath();
                        C0GHI c0ghi2 = C0GHI.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("cut info:");
                        sb2.append(editVideoSegment2.getVideoCutInfo());
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb2.append(editVideoSegment2.getVideoFileInfo());
                        C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb2));
                        if (editVideoSegment2.getVideoCutInfo() != null) {
                            VideoCutInfo videoCutInfo = editVideoSegment2.getVideoCutInfo();
                            jArr[i6] = videoCutInfo.getStart();
                            jArr2[i6] = videoCutInfo.getEnd();
                            fArr[i6] = videoCutInfo.getSpeed();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("start time:");
                            sb3.append(videoCutInfo.getStart());
                            sb3.append(", end time:");
                            sb3.append(videoCutInfo.getEnd());
                            sb3.append(", speed:");
                            sb3.append(videoCutInfo.getSpeed());
                            sb3.append(", duration:");
                            sb3.append(editVideoSegment2.getVideoFileInfo().getDuration());
                            C1G59.LJIILIIL(c0ghi2, StringBuilderCache.release(sb3));
                        } else {
                            jArr[i6] = -1;
                            jArr2[i6] = -1;
                            fArr[i6] = 1.0f;
                        }
                    }
                    if (sceneIn <= 0 && sceneOut <= 0) {
                        c = 0;
                        jArr3[0] = -1;
                        i = 1;
                        jArr3[1] = -1;
                    } else {
                        c = 0;
                        i = 1;
                        jArr3[0] = sceneIn;
                        jArr3[1] = sceneOut;
                    }
                    C0GHI c0ghi3 = C0GHI.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("boundary:");
                    sb4.append(jArr3[c]);
                    sb4.append(", ");
                    sb4.append(jArr3[i]);
                    C1G59.LJIILIIL(c0ghi3, StringBuilderCache.release(sb4));
                    this.LIZ = VEUtils.detachAudioFromVideos(videoPublishEditModel.mEncodedAudioOutputFile, strArr, jArr, jArr2, jArr3[c], jArr3[i], fArr, i, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
                } else if (videoPublishEditModel.isDuetUploadVideo()) {
                    String strFirstPath = videoPublishEditModel.canvasVideoData.firstPath();
                    if (videoPublishEditModel.canvasVideoData.getExtra() != null) {
                        duration = videoPublishEditModel.canvasVideoData.getExtra().getDuration();
                    } else {
                        duration = 0;
                    }
                    if (FileUtils.LIZJ(strFirstPath) && duration > 0) {
                        long j = duration;
                        this.LIZ = VEUtils.detachAudioFromVideos(videoPublishEditModel.mEncodedAudioOutputFile, new String[]{strFirstPath}, new long[]{0}, new long[]{j}, 0L, j, new float[]{1.0f}, 1, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
                    }
                } else if (videoPublishEditModel.isDynamicRecorder() && videoPublishEditModel.isDynamicRecorderNeedUploadAudio()) {
                    File[] fileArrListFiles = C2268221DjV.LIZ().LJJIJL().LIZ(videoPublishEditModel.getEditContextModel().getCreationId(), DraftResourceType.DYNAMIC_RECORD).listFiles();
                    if (fileArrListFiles != null) {
                        int length = fileArrListFiles.length;
                        String[] strArr2 = new String[length];
                        long[] jArr4 = new long[length];
                        long[] jArr5 = new long[length];
                        float[] fArr2 = new float[length];
                        long j2 = 0;
                        while (i4 < length) {
                            File file = fileArrListFiles[i4];
                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(file.getAbsolutePath());
                            strArr2[i4] = file.getAbsolutePath();
                            jArr4[i4] = 0;
                            long j3 = videoFileInfo.duration;
                            jArr5[i4] = j3;
                            fArr2[i4] = 1.0f;
                            j2 += j3;
                            i4++;
                        }
                        try {
                            this.LIZ = VEUtils.detachAudioFromVideos(videoPublishEditModel.mEncodedAudioOutputFile, strArr2, jArr4, jArr5, 0L, j2, fArr2, 1, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
                        } catch (Exception unused) {
                        }
                    }
                } else {
                    if (TextUtils.isEmpty(videoPublishEditModel.audioPath())) {
                        strAudioPath = videoPublishEditModel.videoPath();
                    } else {
                        strAudioPath = videoPublishEditModel.audioPath();
                    }
                    CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
                    if (canvasVideoData != null && canvasVideoData.getExtra() != null) {
                        String strFirstPath2 = videoPublishEditModel.canvasVideoData.firstPath();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("audioTrans mediaFile=");
                        sb5.append(strAudioPath);
                        sb5.append(",tmpPath=");
                        sb5.append(strFirstPath2);
                        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb5));
                        strAudioPath = strFirstPath2;
                    }
                    boolean zLIZJ = FileUtils.LIZJ(strAudioPath);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("audioTrans mediaFileExist=");
                    sb6.append(zLIZJ);
                    sb6.append(",mediaFile=");
                    sb6.append(strAudioPath);
                    C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb6));
                    if (zLIZJ || (strAudioPath != null && strAudioPath.startsWith("http"))) {
                        String[] strArr3 = {strAudioPath};
                        VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(strAudioPath);
                        if (audioFileInfo == null) {
                            iDetachAudioFromVideos = -1;
                        } else {
                            long j4 = audioFileInfo.duration;
                            iDetachAudioFromVideos = VEUtils.detachAudioFromVideos(videoPublishEditModel.mEncodedAudioOutputFile, strArr3, new long[]{0}, new long[]{j4}, 0L, j4, new float[]{1.0f}, 1, 88200, 44100);
                            this.LIZ = iDetachAudioFromVideos;
                        }
                        this.LIZ = iDetachAudioFromVideos;
                    }
                }
            } else {
                VERecordData vERecordDataLIZJ = C0S71.LIZJ(videoPublishEditModel.multiEditVideoRecordData.curMultiEditVideoRecordData);
                Pair<Integer, Integer> playInOutTime = videoPublishEditModel.multiEditVideoRecordData.curMultiEditVideoRecordData.getPlayInOutTime();
                if (playInOutTime != null) {
                    vERecordDataLIZJ.setTimeRange(((Integer) playInOutTime.first).intValue() * 1000, ((Integer) playInOutTime.second).intValue() * 1000);
                }
                if (videoPublishEditModel.getAdvanceEditorModel().isAdvancedEditDraft()) {
                    ArrayList arrayList2 = new ArrayList();
                    MultiEditVideoRecordData multiEditVideoRecordData = videoPublishEditModel.multiEditVideoRecordData.curMultiEditVideoRecordData;
                    if (multiEditVideoRecordData != null && (list2 = multiEditVideoRecordData.segmentDataList) != null) {
                        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : list2) {
                            if (multiEditVideoSegmentRecordData.enable && !multiEditVideoSegmentRecordData.isMute()) {
                                C429380Glp c429380Glp2 = C429380Glp.LIZ;
                                String str = multiEditVideoSegmentRecordData.videoPath;
                                c429380Glp2.getClass();
                                if (!FileAdapterUtils.LJIJ(str, false)) {
                                    arrayList2.add(multiEditVideoSegmentRecordData);
                                }
                            }
                        }
                    }
                    if (!C676810QZw.LIZ(arrayList2)) {
                        String[] strArr4 = new String[arrayList2.size()];
                        long[] jArr6 = new long[arrayList2.size()];
                        long[] jArr7 = new long[arrayList2.size()];
                        long[] jArr8 = {0, 0};
                        float[] fArr3 = new float[arrayList2.size()];
                        if (playInOutTime != null) {
                            ((Integer) playInOutTime.first).intValue();
                            ((Integer) playInOutTime.second).intValue();
                        }
                        int i7 = 0;
                        while (i7 < arrayList2.size()) {
                            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData2 = (MultiEditVideoSegmentRecordData) arrayList2.get(i7);
                            if (FileUtils.LIZJ(multiEditVideoSegmentRecordData2.audioPath)) {
                                strArr4[i7] = multiEditVideoSegmentRecordData2.audioPath;
                            } else if (FileUtils.LIZJ(multiEditVideoSegmentRecordData2.draftAudioPath)) {
                                strArr4[i7] = multiEditVideoSegmentRecordData2.draftAudioPath;
                            } else {
                                strArr4[i7] = multiEditVideoSegmentRecordData2.videoPath;
                            }
                            long j5 = multiEditVideoSegmentRecordData2.startTime;
                            jArr6[i7] = j5;
                            long j6 = multiEditVideoSegmentRecordData2.endTime;
                            jArr7[i7] = j6;
                            fArr3[i7] = multiEditVideoSegmentRecordData2.videoSpeed;
                            jArr8[0] = 0;
                            jArr8[1] = jArr8[1] + (j6 - j5);
                            i7++;
                            i4 = 0;
                        }
                        this.LIZ = VEUtils.detachAudioFromVideos(videoPublishEditModel.mEncodedAudioOutputFile, strArr4, jArr6, jArr7, jArr8[i4], jArr8[1], fArr3, 1, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
                    }
                } else if (!videoPublishEditModel.clipSupportCut() && !videoPublishEditModel.getEditImportModel().getFromCut()) {
                    this.LIZ = VEUtils.getAudioFromRecordData(videoPublishEditModel.mEncodedAudioOutputFile, vERecordDataLIZJ, 1, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    MultiEditVideoRecordData multiEditVideoRecordData2 = videoPublishEditModel.multiEditVideoRecordData.curMultiEditVideoRecordData;
                    if (multiEditVideoRecordData2 != null && (list = multiEditVideoRecordData2.segmentDataList) != null) {
                        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData3 : list) {
                            if (multiEditVideoSegmentRecordData3.enable) {
                                C429380Glp c429380Glp3 = C429380Glp.LIZ;
                                String str2 = multiEditVideoSegmentRecordData3.videoPath;
                                c429380Glp3.getClass();
                                if (!FileAdapterUtils.LJIJ(str2, false)) {
                                    arrayList3.add(multiEditVideoSegmentRecordData3);
                                }
                            }
                        }
                    }
                    if (!C676810QZw.LIZ(arrayList3)) {
                        String[] strArr5 = new String[arrayList3.size()];
                        long[] jArr9 = new long[arrayList3.size()];
                        long[] jArr10 = new long[arrayList3.size()];
                        long[] jArr11 = {0, 0};
                        float[] fArr4 = new float[arrayList3.size()];
                        if (playInOutTime != null) {
                            ((Integer) playInOutTime.first).intValue();
                            ((Integer) playInOutTime.second).intValue();
                        }
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData4 = (MultiEditVideoSegmentRecordData) arrayList3.get(i8);
                            strArr5[i8] = multiEditVideoSegmentRecordData4.videoPath;
                            long j7 = multiEditVideoSegmentRecordData4.startTime;
                            jArr9[i8] = j7;
                            long j8 = multiEditVideoSegmentRecordData4.endTime;
                            jArr10[i8] = j8;
                            fArr4[i8] = multiEditVideoSegmentRecordData4.videoSpeed;
                            jArr11[0] = 0;
                            jArr11[1] = jArr11[1] + (j8 - j7);
                        }
                        this.LIZ = VEUtils.detachAudioFromVideos(videoPublishEditModel.mEncodedAudioOutputFile, strArr5, jArr9, jArr10, jArr11[0], jArr11[1], fArr4, 1, 88200, 44100, VEUtils.CompatibleMode.Skip_invalid);
                    }
                }
            }
            if (videoPublishEditModel.hasReadTextAudio()) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(videoPublishEditModel.mEncodedAudioOutputFile);
                sb7.append("_temp");
                final String strRelease = StringBuilderCache.release(sb7);
                C0GHI c0ghi4 = C0GHI.LIZIZ;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("mixReadTextAudio # initAudioPath path:");
                sb8.append(strRelease);
                C1G59.LJIILIIL(c0ghi4, StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("mixReadTextAudio # source.mEncodedAudioOutputFile:");
                sb9.append(videoPublishEditModel.mEncodedAudioOutputFile);
                C1G59.LJIILIIL(c0ghi4, StringBuilderCache.release(sb9));
                if (FileUtils.LIZJ(videoPublishEditModel.mEncodedAudioOutputFile)) {
                    FileUtils.LJFF(videoPublishEditModel.mEncodedAudioOutputFile, strRelease);
                }
                try {
                    VEEditor vEEditor = new VEEditor(videoPublishEditModel.workDir());
                    int iCheckAudioFile = VEUtils.checkAudioFile(strRelease);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("VideoUtils.checkAudioFile(initAudioPath): ");
                    sb10.append(iCheckAudioFile);
                    C1G59.LJIILIIL(c0ghi4, StringBuilderCache.release(sb10));
                    if (iCheckAudioFile != 0) {
                        ArrayList arrayList4 = new ArrayList();
                        for (StickerItemModel stickerItemModel : videoPublishEditModel.infoStickerModel.stickers) {
                            if (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker()) {
                                SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, SimpleTextStickerData.class);
                                if (simpleTextStickerData != null && !TextUtils.isEmpty(simpleTextStickerData.getAudioTrackFilePath()) && simpleTextStickerData.getHasReadTextAudio()) {
                                    arrayList4.add(simpleTextStickerData.getAudioTrackFilePath());
                                }
                            }
                        }
                        if (videoPublishEditModel.hasFlashMobReadAudio() && (flashMobInfoStruct2 = videoPublishEditModel.getFlashMobStruct().flashMobInfo) != null && !TextUtils.isEmpty(flashMobInfoStruct2.getAudioTrackFilePath()) && flashMobInfoStruct2.getHasReadTextAudio()) {
                            arrayList4.add(flashMobInfoStruct2.getAudioTrackFilePath());
                        }
                        String[] strArr6 = new String[arrayList4.size()];
                        int[] iArr = new int[arrayList4.size()];
                        int[] iArr2 = new int[arrayList4.size()];
                        float[] fArr5 = new float[arrayList4.size()];
                        Arrays.fill(iArr, 0);
                        Arrays.fill(iArr2, -1);
                        Arrays.fill(fArr5, 1.0f);
                        vEEditor.initOnlyAudio((String[]) arrayList4.toArray(strArr6), iArr, iArr2, fArr5);
                        vEEditor.setVolume(0, 1, 1.0f);
                        i3 = 1;
                        i2 = 0;
                    } else {
                        i2 = 0;
                        vEEditor.setVolume(vEEditor.initOnlyAudio(new String[]{strRelease}, new int[]{0}, new int[]{-1}, new float[]{1.0f}), 1, videoPublishEditModel.voiceVolume);
                        for (StickerItemModel stickerItemModel2 : videoPublishEditModel.infoStickerModel.stickers) {
                            if (stickerItemModel2.isTextSticker() || stickerItemModel2.isTextTemplateSticker()) {
                                SimpleTextStickerData simpleTextStickerData2 = (SimpleTextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel2.extra, SimpleTextStickerData.class);
                                if (simpleTextStickerData2 != null && !TextUtils.isEmpty(simpleTextStickerData2.getAudioTrackFilePath()) && simpleTextStickerData2.getHasReadTextAudio()) {
                                    vEEditor.setVolume(vEEditor.addAudioTrack(simpleTextStickerData2.getAudioTrackFilePath(), 0, simpleTextStickerData2.getAudioTrackDuration(), simpleTextStickerData2.getStartTime(), simpleTextStickerData2.getStartTime() + simpleTextStickerData2.getAudioTrackDuration(), false), 1, 1.0f);
                                }
                            }
                        }
                        if (videoPublishEditModel.hasFlashMobReadAudio() && (flashMobInfoStruct = videoPublishEditModel.getFlashMobStruct().flashMobInfo) != null && !TextUtils.isEmpty(flashMobInfoStruct.getAudioTrackFilePath()) && flashMobInfoStruct.getHasReadTextAudio()) {
                            vEEditor.setVolume(vEEditor.addAudioTrack(flashMobInfoStruct.getAudioTrackFilePath(), 0, flashMobInfoStruct.getAudioTrackDuration(), flashMobInfoStruct.getStartTime(), flashMobInfoStruct.getStartTime() + flashMobInfoStruct.getAudioTrackDuration(), false), 1, 1.0f);
                        }
                        i3 = 1;
                    }
                    vEEditor.setPageMode(i3);
                    VEAudioEncodeSettings.Builder builder = new VEAudioEncodeSettings.Builder();
                    builder.setSampleRate(16000);
                    builder.setChannelCount(2);
                    builder.setBps(128000);
                    VEAudioEncodeSettings vEAudioEncodeSettingsBuild = builder.Build();
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    boolean zCompileOnlyAudio = vEEditor.compileOnlyAudio(videoPublishEditModel.mEncodedAudioOutputFile, vEAudioEncodeSettingsBuild, new VEListener.VEEditorCompileListener() { // from class: X.0Si0
                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileProgress(float f) {
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileDone() {
                            this.LIZJ.LIZ = 0;
                            countDownLatch.countDown();
                            FileUtils.LJIJI(strRelease);
                        }

                        @Override // com.ss.android.vesdk.VEListener.VEEditorCompileListener
                        public final void onCompileError(int i9, int i10, float f, String str3) {
                            countDownLatch.countDown();
                        }
                    });
                    if (!zCompileOnlyAudio) {
                        i2 = -1;
                    }
                    UploadFrameMonitorHelper.LJII(videoPublishEditModel, i2, "text audio check error");
                    if (zCompileOnlyAudio) {
                        try {
                            countDownLatch.await(40000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    VEUtils.VEAudioFileInfo audioFileInfo2 = VEUtils.getAudioFileInfo(videoPublishEditModel.mEncodedAudioOutputFile);
                    if (audioFileInfo2 != null) {
                        videoPublishEditModel.infoStickerModel.mTextAudioLength = audioFileInfo2.duration;
                    }
                    vEEditor.destroy();
                } catch (Throwable th) {
                    C0GHI c0ghi5 = C0GHI.LIZIZ;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("mixReadTextAudio failed, cause by: ");
                    sb11.append(th.getLocalizedMessage());
                    C1G59.LJI(c0ghi5, StringBuilderCache.release(sb11));
                }
            }
            int iCheckAudioFile2 = VEUtils.checkAudioFile(videoPublishEditModel.mEncodedAudioOutputFile);
            String str3 = "mixResult-999encodeResult = " + this.LIZ + " checkResult = " + iCheckAudioFile2 + " path = " + videoPublishEditModel.mEncodedAudioOutputFile;
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("OriginalSoundSeparator errorDesc=");
            sb12.append(str3);
            c545560LLb.LJIIJ(StringBuilderCache.release(sb12));
            CreativeMonitorExperiment.LJIIJ("aweme_movie_publish_log", new AObjectS5S1001000_11(iCheckAudioFile2, str3, 1));
            UploadFrameMonitorHelper.LJII(videoPublishEditModel, this.LIZ, str3);
        }
    }
}

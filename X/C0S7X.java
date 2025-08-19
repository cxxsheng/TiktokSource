package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0S7X, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S7X {
    public static final String LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("multi_edit");
        sb.append(str);
        LIZ = StringBuilderCache.release(sb);
    }

    public static String LIZLLL() {
        String str = LIZ;
        if (!FileUtils.LIZJ(str)) {
            new File(str).mkdirs();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(System.currentTimeMillis());
        sb.append("_cover_img.png");
        return StringBuilderCache.release(sb);
    }

    public static MultiEditVideoRecordData LIZ(MultiEditVideoRecordData multiEditVideoRecordData, MultiEditVideoRecordData multiEditVideoRecordData2) {
        if (multiEditVideoRecordData2 == null || C676810QZw.LIZ(multiEditVideoRecordData2.segmentDataList) || C676810QZw.LIZ(multiEditVideoRecordData.segmentDataList)) {
            return multiEditVideoRecordData;
        }
        multiEditVideoRecordData.copyData(multiEditVideoRecordData2);
        if (multiEditVideoRecordData2.isFromAdvancedEdit()) {
            return multiEditVideoRecordData;
        }
        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : multiEditVideoRecordData2.segmentDataList) {
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData2 : multiEditVideoRecordData.segmentDataList) {
                if (multiEditVideoSegmentRecordData != null && !TextUtils.isEmpty(multiEditVideoSegmentRecordData.videoPath) && Intrinsics.areEqual(multiEditVideoSegmentRecordData.videoPath, multiEditVideoSegmentRecordData2.videoPath)) {
                    multiEditVideoSegmentRecordData2.copyData(multiEditVideoSegmentRecordData);
                }
            }
        }
        return multiEditVideoRecordData;
    }

    public static MultiEditVideoRecordData LIZIZ(MultiEditVideoRecordData multiEditVideoRecordData, MultiEditVideoRecordData multiEditVideoRecordData2) {
        if (multiEditVideoRecordData == null) {
            return new MultiEditVideoRecordData();
        }
        if (multiEditVideoRecordData2 == null) {
            MultiEditVideoRecordData multiEditVideoRecordDataCloneData = multiEditVideoRecordData.cloneData();
            Intrinsics.checkNotNullExpressionValue(multiEditVideoRecordDataCloneData, "cloneData(...)");
            return multiEditVideoRecordDataCloneData;
        }
        multiEditVideoRecordData2.concatVideo = multiEditVideoRecordData.concatVideo;
        multiEditVideoRecordData2.concatAudio = multiEditVideoRecordData.concatAudio;
        multiEditVideoRecordData2.useMusic = multiEditVideoRecordData.useMusic;
        multiEditVideoRecordData2.micMuted = multiEditVideoRecordData.micMuted;
        multiEditVideoRecordData2.startTime = multiEditVideoRecordData.startTime;
        multiEditVideoRecordData2.endTime = multiEditVideoRecordData.endTime;
        multiEditVideoRecordData2.leftSlideX = multiEditVideoRecordData.leftSlideX;
        multiEditVideoRecordData2.rightSlideX = multiEditVideoRecordData.rightSlideX;
        multiEditVideoRecordData2.setCurRecordingDir(multiEditVideoRecordData.getCurRecordingDir());
        multiEditVideoRecordData2.segmentDataList = new ArrayList();
        Iterator<MultiEditVideoSegmentRecordData> it = multiEditVideoRecordData.segmentDataList.iterator();
        while (it.hasNext()) {
            multiEditVideoRecordData2.segmentDataList.add(it.next().cloneData());
        }
        multiEditVideoRecordData2.musicPath = multiEditVideoRecordData.musicPath;
        multiEditVideoRecordData2.originVolume = multiEditVideoRecordData.originVolume;
        multiEditVideoRecordData2.musicVolume = multiEditVideoRecordData.musicVolume;
        multiEditVideoRecordData2.hasRetake = multiEditVideoRecordData.hasRetake;
        multiEditVideoRecordData2.musicTrimIn = multiEditVideoRecordData.musicTrimIn;
        multiEditVideoRecordData2.musicDuration = multiEditVideoRecordData.musicDuration;
        multiEditVideoRecordData2.preVideoDuration = multiEditVideoRecordData.preVideoDuration;
        multiEditVideoRecordData2.coverPath = multiEditVideoRecordData.coverPath;
        return multiEditVideoRecordData2;
    }

    public static void LJ(MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData, String str, String str2) {
        if (multiEditVideoSegmentRecordData == null) {
            return;
        }
        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.draftAudioPath)) {
            String draftAudioPath = multiEditVideoSegmentRecordData.draftAudioPath;
            Intrinsics.checkNotNullExpressionValue(draftAudioPath, "draftAudioPath");
            multiEditVideoSegmentRecordData.audioPath = StringsKt__StringsJVMKt.replace$default(draftAudioPath, str, str2, false, 4, (Object) null);
        }
        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.draftVideoPath)) {
            String draftVideoPath = multiEditVideoSegmentRecordData.draftVideoPath;
            Intrinsics.checkNotNullExpressionValue(draftVideoPath, "draftVideoPath");
            multiEditVideoSegmentRecordData.videoPath = StringsKt__StringsJVMKt.replace$default(draftVideoPath, str, str2, false, 4, (Object) null);
        }
    }

    public static void LIZJ(MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData, String srcDir, String destDir, Function2 function2) {
        Intrinsics.checkNotNullParameter(srcDir, "srcDir");
        Intrinsics.checkNotNullParameter(destDir, "destDir");
        if (multiEditVideoSegmentRecordData == null) {
            return;
        }
        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.audioPath)) {
            String audioPath = multiEditVideoSegmentRecordData.audioPath;
            Intrinsics.checkNotNullExpressionValue(audioPath, "audioPath");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(audioPath, srcDir, destDir, false, 4, (Object) null);
            String audioPath2 = multiEditVideoSegmentRecordData.audioPath;
            Intrinsics.checkNotNullExpressionValue(audioPath2, "audioPath");
            function2.invoke(audioPath2, strReplace$default);
            multiEditVideoSegmentRecordData.draftAudioPath = strReplace$default;
        }
        if (!TextUtils.isEmpty(multiEditVideoSegmentRecordData.videoPath)) {
            String videoPath = multiEditVideoSegmentRecordData.videoPath;
            Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
            String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(videoPath, srcDir, destDir, false, 4, (Object) null);
            String videoPath2 = multiEditVideoSegmentRecordData.videoPath;
            Intrinsics.checkNotNullExpressionValue(videoPath2, "videoPath");
            function2.invoke(videoPath2, strReplace$default2);
            multiEditVideoSegmentRecordData.draftVideoPath = strReplace$default2;
        }
    }
}

package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.cut.model.StickPointVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MusicSyncData;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VETimelineParams;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S71, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S71 {
    public static final void LJII(List<? extends MultiEditVideoSegmentRecordData> list) {
        if (list == null) {
            return;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((MultiEditVideoSegmentRecordData) obj).videoKey = i;
            i = i2;
        }
    }

    public static final VETimelineParams LIZLLL(MultiEditVideoRecordData multiEditVideoRecordData) {
        Intrinsics.checkNotNullParameter(multiEditVideoRecordData, "<this>");
        int size = multiEditVideoRecordData.segmentDataList.size();
        String[] strArr = new String[size];
        double[] dArr = new double[size];
        ROTATE_DEGREE[] rotate_degreeArr = new ROTATE_DEGREE[size];
        boolean[] zArr = new boolean[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            zArr[i2] = true;
        }
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData.segmentDataList;
        Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
        for (Object obj : segmentDataList) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) obj;
            strArr[i] = multiEditVideoSegmentRecordData.videoPath;
            dArr[i] = multiEditVideoSegmentRecordData.videoSpeed;
            rotate_degreeArr[i] = C1ANI.LIZJ(multiEditVideoSegmentRecordData.rotate);
            zArr[i] = multiEditVideoSegmentRecordData.enable;
            iArr[i] = (int) multiEditVideoSegmentRecordData.startTime;
            iArr2[i] = (int) multiEditVideoSegmentRecordData.endTime;
            i = i3;
        }
        VETimelineParams vETimelineParams = new VETimelineParams(strArr);
        vETimelineParams.speed = dArr;
        vETimelineParams.rotate = rotate_degreeArr;
        vETimelineParams.enable = zArr;
        vETimelineParams.vTrimIn = iArr;
        vETimelineParams.vTrimOut = iArr2;
        return vETimelineParams;
    }

    public static final VERecordData LIZJ(MultiEditVideoRecordData multiEditVideoRecordData) {
        boolean z;
        Intrinsics.checkNotNullParameter(multiEditVideoRecordData, "<this>");
        ArrayList arrayList = new ArrayList();
        List<MultiEditVideoSegmentRecordData> list = multiEditVideoRecordData.segmentDataList;
        if (list != null && !list.isEmpty()) {
            List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : segmentDataList) {
                if (((MultiEditVideoSegmentRecordData) obj).enable) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = (MultiEditVideoSegmentRecordData) it.next();
                Intrinsics.checkNotNull(multiEditVideoSegmentRecordData);
                if (!multiEditVideoRecordData.fromCut && !multiEditVideoRecordData.notSwapAudioAndVideoSpeed) {
                    z = false;
                } else {
                    z = true;
                }
                boolean z2 = multiEditVideoRecordData.needRemoveDraftPathCompare;
                Intrinsics.checkNotNullParameter(multiEditVideoSegmentRecordData, "<this>");
                String strLJFF = LJFF(multiEditVideoSegmentRecordData.videoPath, multiEditVideoSegmentRecordData.draftVideoPath, z2);
                String strLJFF2 = LJFF(multiEditVideoSegmentRecordData.audioPath, multiEditVideoSegmentRecordData.draftAudioPath, z2);
                if (!z) {
                    float f = multiEditVideoSegmentRecordData.videoSpeed;
                    if (f != 1.0f) {
                        multiEditVideoSegmentRecordData.audioSpeed = f;
                        multiEditVideoSegmentRecordData.videoSpeed = 1.0f;
                    }
                }
                long j = 1000;
                VERecordData.VERecordSegmentData vERecordSegmentData = new VERecordData.VERecordSegmentData(strLJFF, multiEditVideoSegmentRecordData.videoLength, strLJFF2, multiEditVideoSegmentRecordData.audioLength, multiEditVideoSegmentRecordData.audioSpeed, multiEditVideoSegmentRecordData.startTime * j, multiEditVideoSegmentRecordData.endTime * j, multiEditVideoSegmentRecordData.enable);
                vERecordSegmentData.mRotate = C1ANI.LIZJ(multiEditVideoSegmentRecordData.rotate);
                vERecordSegmentData.mVideoSpeed = multiEditVideoSegmentRecordData.videoSpeed;
                vERecordSegmentData.mWithNoSpeedBoth = multiEditVideoSegmentRecordData.withNoSpeedBoth;
                arrayList.add(vERecordSegmentData);
            }
        }
        VERecordData vERecordData = new VERecordData(arrayList, multiEditVideoRecordData.useMusic);
        vERecordData.concatVideo = multiEditVideoRecordData.concatVideo;
        vERecordData.concatAudio = multiEditVideoRecordData.concatAudio;
        return vERecordData;
    }

    public static final List<VideoSegment> LJ(MultiEditVideoRecordData multiEditVideoRecordData) {
        Intrinsics.checkNotNullParameter(multiEditVideoRecordData, "<this>");
        List<MultiEditVideoSegmentRecordData> list = multiEditVideoRecordData.segmentDataList;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            List<MultiEditVideoSegmentRecordData> segmentDataList = multiEditVideoRecordData.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : segmentDataList) {
                Intrinsics.checkNotNull(multiEditVideoSegmentRecordData);
                Intrinsics.checkNotNullParameter(multiEditVideoSegmentRecordData, "<this>");
                long j = 1000;
                VideoSegment videoSegment = new VideoSegment(multiEditVideoSegmentRecordData.videoPath, multiEditVideoSegmentRecordData.width, multiEditVideoSegmentRecordData.height, (int) (multiEditVideoSegmentRecordData.videoLength / j));
                videoSegment.LJIIJJI(multiEditVideoSegmentRecordData.videoSpeed);
                videoSegment.k = multiEditVideoSegmentRecordData.rotate;
                videoSegment.LJIIL(multiEditVideoSegmentRecordData.startTime);
                videoSegment.LJIIJ(multiEditVideoSegmentRecordData.endTime);
                videoSegment.j = !multiEditVideoSegmentRecordData.enable;
                int i = multiEditVideoSegmentRecordData.videoKey;
                videoSegment.a = i;
                MusicSyncData musicSyncData = multiEditVideoSegmentRecordData.musicSyncData;
                if (musicSyncData != null) {
                    videoSegment.p = new StickPointVideoSegment(i, musicSyncData.getVideoStart(), multiEditVideoSegmentRecordData.musicSyncData.getVideoEnd() - multiEditVideoSegmentRecordData.musicSyncData.getVideoStart(), multiEditVideoSegmentRecordData.videoLength / j);
                }
                arrayList.add(videoSegment);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final MultiEditVideoRecordData LIZIZ(List<? extends EditVideoSegment> list) {
        int rotate;
        long start;
        long duration;
        float speed;
        long duration2;
        if (list == null) {
            return null;
        }
        MultiEditVideoRecordData multiEditVideoRecordData = new MultiEditVideoRecordData();
        multiEditVideoRecordData.useMusic = true;
        multiEditVideoRecordData.concatAudio = "";
        multiEditVideoRecordData.concatVideo = "";
        multiEditVideoRecordData.setCurRecordingDir("");
        multiEditVideoRecordData.startTime = 0L;
        multiEditVideoRecordData.segmentDataList = new ArrayList(list.size());
        Iterator<? extends EditVideoSegment> it = list.iterator();
        while (true) {
            rotate = 0;
            if (!it.hasNext()) {
                break;
            }
            EditVideoSegment videoSegment = it.next();
            List<MultiEditVideoSegmentRecordData> list2 = multiEditVideoRecordData.segmentDataList;
            Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
            MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = new MultiEditVideoSegmentRecordData();
            multiEditVideoSegmentRecordData.videoPath = videoSegment.getVideoPath();
            VideoCutInfo videoCutInfo = videoSegment.getVideoCutInfo();
            if (videoCutInfo != null) {
                start = videoCutInfo.getStart();
            } else {
                start = 0;
            }
            multiEditVideoSegmentRecordData.startTime = start;
            VideoCutInfo videoCutInfo2 = videoSegment.getVideoCutInfo();
            if (videoCutInfo2 != null) {
                duration = videoCutInfo2.getEnd();
            } else {
                duration = videoSegment.getVideoFileInfo().getDuration();
            }
            multiEditVideoSegmentRecordData.endTime = duration;
            if (TextUtils.isEmpty(multiEditVideoSegmentRecordData.draftVideoPath)) {
                multiEditVideoSegmentRecordData.draftVideoPath = videoSegment.getVideoPath();
            }
            multiEditVideoSegmentRecordData.videoLength = videoSegment.getVideoFileInfo().getDuration() * 1000;
            VideoCutInfo videoCutInfo3 = videoSegment.getVideoCutInfo();
            if (videoCutInfo3 != null) {
                speed = videoCutInfo3.getSpeed();
            } else {
                speed = 1.0f;
            }
            multiEditVideoSegmentRecordData.videoSpeed = speed;
            VideoCutInfo videoCutInfo4 = videoSegment.getVideoCutInfo();
            if (videoCutInfo4 != null) {
                rotate = videoCutInfo4.getRotate();
            }
            multiEditVideoSegmentRecordData.rotate = rotate;
            multiEditVideoSegmentRecordData.width = videoSegment.getVideoFileInfo().getWidth();
            multiEditVideoSegmentRecordData.height = videoSegment.getVideoFileInfo().getHeight();
            multiEditVideoSegmentRecordData.isImage = videoSegment.isImage();
            list2.add(multiEditVideoSegmentRecordData);
            long j = multiEditVideoRecordData.endTime;
            VideoCutInfo videoCutInfo5 = videoSegment.getVideoCutInfo();
            if (videoCutInfo5 != null) {
                duration2 = videoCutInfo5.getEnd() - videoCutInfo5.getStart();
            } else {
                duration2 = videoSegment.getVideoFileInfo().getDuration();
            }
            multiEditVideoRecordData.endTime = j + duration2;
        }
        List<MultiEditVideoSegmentRecordData> list3 = multiEditVideoRecordData.segmentDataList;
        if (list3 != null) {
            for (Object obj : list3) {
                int i = rotate + 1;
                if (rotate < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((MultiEditVideoSegmentRecordData) obj).videoKey = rotate;
                rotate = i;
            }
        }
        multiEditVideoRecordData.micMuted = true;
        return multiEditVideoRecordData;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData LIZ(com.ss.android.ugc.asve.wrap.model.IRecordData r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "dir"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData r8 = new com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData
            r8.<init>()
            java.lang.Boolean r0 = r10.getUseMusic()
            if (r0 == 0) goto Ldb
            boolean r0 = r0.booleanValue()
        L14:
            r8.useMusic = r0
            java.lang.String r0 = r10.getConcatAudio()
            r8.concatAudio = r0
            java.lang.String r0 = r10.getConcatVideo()
            r8.concatVideo = r0
            r0 = 0
            r8.startTime = r0
            java.util.List r2 = r10.getSegmentList()
            r9 = 1
            if (r2 == 0) goto Lde
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lde
            java.util.ArrayList r1 = new java.util.ArrayList
            int r0 = r2.size()
            r1.<init>(r0)
            r8.segmentDataList = r1
            java.util.Iterator r10 = r2.iterator()
        L42:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lde
            java.lang.Object r7 = r10.next()
            com.ss.android.ugc.asve.wrap.model.IRecordSegmentData r7 = (com.ss.android.ugc.asve.wrap.model.IRecordSegmentData) r7
            java.util.List<com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData> r6 = r8.segmentDataList
            r5 = 1000(0x3e8, float:1.401E-42)
            if (r7 != 0) goto L64
            r4 = 0
        L55:
            r6.add(r4)
            long r0 = r8.endTime
            long r6 = r7.getVideoLength()
            long r2 = (long) r5
            long r6 = r6 / r2
            long r0 = r0 + r6
            r8.endTime = r0
            goto L42
        L64:
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData r4 = new com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData
            r4.<init>()
            java.lang.String r0 = r7.getVideoPath()
            r4.videoPath = r0
            java.lang.String r0 = r7.getAudioPath()
            r4.audioPath = r0
            long r0 = r7.getTrimIn()
            long r2 = (long) r5
            long r0 = r0 / r2
            r4.startTime = r0
            long r0 = r7.getTrimOut()
            long r0 = r0 / r2
            r4.endTime = r0
            java.lang.String r0 = r4.draftVideoPath
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L92
            java.lang.String r0 = r7.getVideoPath()
            r4.draftVideoPath = r0
        L92:
            java.lang.String r0 = r4.draftAudioPath
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto La0
            java.lang.String r0 = r7.getAudioPath()
            r4.draftAudioPath = r0
        La0:
            long r0 = r7.getVideoLength()
            r4.videoLength = r0
            long r0 = r7.getAudioLength()
            r4.audioLength = r0
            float r0 = r7.getVideoSpeed()
            r4.videoSpeed = r0
            float r0 = r7.getAudioSpeed()
            r4.audioSpeed = r0
            com.ss.android.vesdk.ROTATE_DEGREE r0 = r7.getRotate()
            if (r0 == 0) goto Ld9
            int[] r1 = X.C717300Ry9.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r9) goto Ld6
            r0 = 2
            if (r1 == r0) goto Ld3
            r0 = 3
            if (r1 != r0) goto Ld9
            r0 = 270(0x10e, float:3.78E-43)
        Ld0:
            r4.rotate = r0
            goto L55
        Ld3:
            r0 = 180(0xb4, float:2.52E-43)
            goto Ld0
        Ld6:
            r0 = 90
            goto Ld0
        Ld9:
            r0 = 0
            goto Ld0
        Ldb:
            r0 = 0
            goto L14
        Lde:
            r8.setCurRecordingDir(r11)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0S71.LIZ(com.ss.android.ugc.asve.wrap.model.IRecordData, java.lang.String):com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData");
    }

    public static final String LJFF(String str, String str2, boolean z) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record path:");
        sb.append(str);
        sb.append(", draft path:");
        sb.append(str2);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        if (!FileUtils.LIZJ(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("draft video path:");
            sb2.append(str2);
            C1G59.LJI(c1776250wDM, StringBuilderCache.release(sb2));
            return str;
        }
        if (z) {
            return str2;
        }
        long length = new File(str2).length();
        long length2 = new File(str).length();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("record length:");
        sb3.append(length2);
        sb3.append(", draft length");
        sb3.append(length);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb3));
        if (length2 < length) {
            return str2;
        }
        return str;
    }

    public static final void LJI(MultiEditVideoRecordData multiEditVideoRecordData, long j, long j2) {
        Intrinsics.checkNotNullParameter(multiEditVideoRecordData, "<this>");
        if (j2 <= j) {
            return;
        }
        long j3 = 0;
        for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : multiEditVideoRecordData.segmentDataList) {
            long j4 = multiEditVideoSegmentRecordData.endTime;
            long j5 = multiEditVideoSegmentRecordData.startTime;
            float f = multiEditVideoSegmentRecordData.videoSpeed;
            long j6 = (long) ((j4 - j5) / f);
            if (j3 < j || j3 + j6 > j2) {
                if (j3 + j6 > j && j3 < j2) {
                    long j7 = ((long) ((j - j3) * f)) + j5;
                    long j8 = ((long) ((j2 - j3) * f)) + j5;
                    if (j7 > j5) {
                        j5 = j7;
                    }
                    multiEditVideoSegmentRecordData.startTime = j5;
                    if (j8 <= j4) {
                        j4 = j8;
                    }
                    multiEditVideoSegmentRecordData.endTime = j4;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("offset: ");
                    sb.append(j7);
                    sb.append(" endOffset: ");
                    sb.append(j8);
                    sb.append(". start time: ");
                    sb.append(multiEditVideoSegmentRecordData.startTime);
                    sb.append(", end time: ");
                    sb.append(multiEditVideoSegmentRecordData.endTime);
                    StringBuilderCache.release(sb);
                } else {
                    multiEditVideoSegmentRecordData.enable = false;
                }
            }
            j3 += j6;
        }
    }
}

package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETimeEffect;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEAVExtraKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754930Tce {
    public final List<EditVideoSegment> LIZ;
    public final int LIZIZ;
    public final NLETimeEffect LIZJ;
    public final CanvasVideoData LIZLLL;
    public int LJ;
    public long LJFF;

    public final boolean LIZJ() {
        boolean z;
        List<CanvasSegment> sourceInfo;
        CanvasVideoData canvasVideoData = this.LIZLLL;
        if (canvasVideoData != null && (sourceInfo = canvasVideoData.getSourceInfo()) != null && !sourceInfo.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final NLETrackSlot LIZIZ() {
        float transX;
        float transY;
        float scaleFactor = 1.0f;
        float rotate = 0.0f;
        if (LIZJ()) {
            CanvasVideoData canvasVideoData = this.LIZLLL;
            Intrinsics.checkNotNull(canvasVideoData);
            long j = this.LJFF;
            int i = this.LJ;
            Intrinsics.checkNotNullParameter(canvasVideoData, "<this>");
            NLETrackSlot nLETrackSlot = new NLETrackSlot();
            List<CanvasFilterParam> transformInfo = canvasVideoData.getTransformInfo();
            boolean z = false;
            if (transformInfo != null && !transformInfo.isEmpty()) {
                List<CanvasFilterParam> transformInfo2 = canvasVideoData.getTransformInfo();
                Intrinsics.checkNotNull(transformInfo2);
                if (transformInfo2.size() > i) {
                    z = true;
                }
            }
            C754990Tck.LJI(j, nLETrackSlot);
            if (z) {
                List<CanvasFilterParam> transformInfo3 = canvasVideoData.getTransformInfo();
                Intrinsics.checkNotNull(transformInfo3);
                transX = transformInfo3.get(i).getTransX();
            } else {
                transX = 0.0f;
            }
            nLETrackSlot.LJJIL(transX);
            if (z) {
                List<CanvasFilterParam> transformInfo4 = canvasVideoData.getTransformInfo();
                Intrinsics.checkNotNull(transformInfo4);
                transY = transformInfo4.get(i).getTransY();
            } else {
                transY = 0.0f;
            }
            nLETrackSlot.LJJIZ(transY);
            if (z) {
                List<CanvasFilterParam> transformInfo5 = canvasVideoData.getTransformInfo();
                Intrinsics.checkNotNull(transformInfo5);
                rotate = transformInfo5.get(i).getDegree();
            }
            nLETrackSlot.LJJIJIL(-rotate);
            if (z) {
                List<CanvasFilterParam> transformInfo6 = canvasVideoData.getTransformInfo();
                Intrinsics.checkNotNull(transformInfo6);
                scaleFactor = transformInfo6.get(i).getScaleFactor();
            }
            nLETrackSlot.LJJIJL(scaleFactor);
            nLETrackSlot.LJLIIL(LIZ());
            return nLETrackSlot;
        }
        EditVideoSegment editVideoSegment = this.LIZ.get(this.LJ);
        long j2 = this.LJFF;
        Intrinsics.checkNotNullParameter(editVideoSegment, "<this>");
        NLETrackSlot nLETrackSlot2 = new NLETrackSlot();
        C754990Tck.LJI(j2, nLETrackSlot2);
        nLETrackSlot2.LJJIL(0.0f);
        nLETrackSlot2.LJJIZ(0.0f);
        VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
        if (videoCutInfo != null) {
            rotate = videoCutInfo.getRotate();
        }
        nLETrackSlot2.LJJIJIL(-rotate);
        nLETrackSlot2.LJJIJL(1.0f);
        nLETrackSlot2.LJLIIL(LIZ());
        return nLETrackSlot2;
    }

    public final NLESegmentVideo LIZ() {
        NLEResType nLEResType;
        List<CanvasSegment> sourceInfo;
        if (LIZJ()) {
            NLESegmentVideo nLESegmentVideoLIZJ = NLEAVExtraKt.LIZJ(this.LIZ.get(0), this.LIZLLL);
            NLEResourceAV nLEResourceAV = new NLEResourceAV();
            nLEResourceAV.LJIIJJI(this.LIZ.get(0).getVideoFileInfo().getDuration() * 1000);
            nLEResourceAV.LJIJ(NLEResType.IMAGE);
            CanvasVideoData canvasVideoData = this.LIZLLL;
            if (canvasVideoData != null) {
                sourceInfo = canvasVideoData.getSourceInfo();
            } else {
                sourceInfo = null;
            }
            Intrinsics.checkNotNull(sourceInfo);
            nLEResourceAV.LJIILJJIL(sourceInfo.get(this.LJ).getSourcePath());
            nLEResourceAV.LJJIIJ(true);
            nLEResourceAV.LJIILIIL(this.LIZ.get(0).getVideoFileInfo().getHeight());
            nLEResourceAV.LJIJI(this.LIZ.get(0).getVideoFileInfo().getWidth());
            nLESegmentVideoLIZJ.setAVFile(nLEResourceAV);
            return nLESegmentVideoLIZJ;
        }
        NLESegmentVideo nLESegmentVideoLIZJ2 = NLEAVExtraKt.LIZJ(this.LIZ.get(this.LJ), this.LIZLLL);
        NLEResourceAV nLEResourceAV2 = new NLEResourceAV();
        nLEResourceAV2.LJIIJJI(this.LIZ.get(this.LJ).getVideoFileInfo().getDuration() * 1000);
        if (this.LIZ.get(this.LJ).isImage()) {
            nLEResType = NLEResType.IMAGE;
        } else {
            nLEResType = NLEResType.VIDEO;
        }
        nLEResourceAV2.LJIJ(nLEResType);
        String muxPath = this.LIZ.get(this.LJ).getMuxPath();
        Intrinsics.checkNotNull(muxPath);
        nLEResourceAV2.LJIILJJIL(muxPath);
        nLEResourceAV2.LJJIIJ(true);
        nLEResourceAV2.LJIILIIL(this.LIZ.get(this.LJ).getVideoFileInfo().getHeight());
        nLEResourceAV2.LJIJI(this.LIZ.get(this.LJ).getVideoFileInfo().getWidth());
        nLESegmentVideoLIZJ2.setAVFile(nLEResourceAV2);
        return nLESegmentVideoLIZJ2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C754930Tce(List<? extends EditVideoSegment> videoList, int i, NLETimeEffect nLETimeEffect, CanvasVideoData canvasVideoData) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        this.LIZ = videoList;
        this.LIZIZ = i;
        this.LIZJ = nLETimeEffect;
        this.LIZLLL = canvasVideoData;
        if (!videoList.isEmpty()) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}

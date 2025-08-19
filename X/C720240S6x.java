package X;

import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.clipparam.VEClipSourceParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720240S6x implements C1ALD {
    public static final /* synthetic */ int LJ = 0;
    public final C0S1H LIZ;
    public VETimelineParams LIZIZ;
    public int LIZJ;
    public VideoSegment LIZLLL;

    @Override // X.C1ALD
    public final void destroy() {
    }

    @Override // X.C1ALD
    public final void LIZIZ(int i, int i2) {
        this.LIZ.LJJJZ(i, i2);
    }

    @Override // X.C1ALD
    public final void LJFF(int i, int i2) {
        this.LIZ.LJJIIZI(i, i2);
    }

    @Override // X.C1ALD
    public final void LJIIJ(float f, int i) {
        VETimelineParams vETimelineParams = this.LIZIZ;
        vETimelineParams.speed[i] = f;
        this.LIZ.LLFF(vETimelineParams);
    }

    @Override // X.C1ALD
    public final void LJIIJJI(List<? extends VideoSegment> list, int i) {
        if (!((ArrayList) list).isEmpty()) {
            C720260S6z.LIZ(this.LIZIZ, list);
        }
    }

    public C720240S6x(C0S1H veEditor, VETimelineParams timelineParam) {
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(timelineParam, "timelineParam");
        this.LIZ = veEditor;
        this.LIZIZ = timelineParam;
    }

    @Override // X.C1ALD
    public final void LIZLLL(List<? extends VideoSegment> list, boolean z) {
        C720260S6z.LIZLLL(this.LIZIZ, list);
        this.LIZ.LLFF(this.LIZIZ);
        this.LIZ.LJJJJZ(0, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_LastSeek);
        LJI(0.0f, 1.0f, 1.0f, 0, 0);
    }

    @Override // X.C1ALD
    public final boolean LJ(float f, int i) {
        if (this.LIZ.LJJZZIII(i, C1ANI.LIZJ((int) f)) == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1ALD
    public final void LJIIIIZZ(int i, VideoSegment segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        this.LIZLLL = segment;
        this.LIZJ = i;
        int i2 = segment.k;
        segment.k = 0;
        C720260S6z.LIZJ(this.LIZIZ, i, segment);
        this.LIZ.LJJJ(this.LIZIZ, (int) segment.LJIIIIZZ(), (int) segment.LJ());
        segment.k = i2;
        LJI(i2, segment.l, segment.f12381m, 0, 0);
    }

    @Override // X.C1ALD
    public final void LIZ(List<? extends VideoSegment> list, boolean z) {
        int iLJIIIIZZ;
        int iLJ;
        VideoSegment videoSegment;
        VideoSegment videoSegment2;
        C720260S6z.LIZLLL(this.LIZIZ, list);
        if (z && (this.LIZ instanceof ASVEEditor)) {
            VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
            vEClipTimelineParam.speed = RecordingSpeed.NORMAL.value();
            if (list != null && (videoSegment2 = list.get(0)) != null) {
                iLJIIIIZZ = (int) videoSegment2.LJIIIIZZ();
            } else {
                iLJIIIIZZ = 0;
            }
            vEClipTimelineParam.trimIn = iLJIIIIZZ;
            if (list != null && (videoSegment = list.get(0)) != null) {
                iLJ = (int) videoSegment.LJ();
            } else {
                iLJ = 0;
            }
            vEClipTimelineParam.trimOut = iLJ;
            ((ASVEEditor) this.LIZ).LJLLI(0, new int[]{0}, new VEClipTimelineParam[]{vEClipTimelineParam});
            return;
        }
        this.LIZ.LLFF(this.LIZIZ);
    }

    @Override // X.C1ALD
    public final void LIZJ(C1ANJ settings, VEListener.VEEditorCompileListener listener) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(listener, "listener");
        VEVideoEncodeSettings vEVideoEncodeSettingsLIZIZ = C1ANI.LIZIZ(settings);
        List<VideoSegment> list = settings.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(EditPageModelExtension.LJIIIIZZ((VideoSegment) it.next()));
        }
        C1ANI.LIZ(this.LIZ, arrayList);
        this.LIZ.LJLLILLLL(settings.LIZIZ, settings.LIZJ, vEVideoEncodeSettingsLIZIZ, listener);
    }

    @Override // X.C1ALD
    public final void LJII(int i, List list) {
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            ArrayList arrayList3 = new ArrayList(size);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VideoSegment videoSegment = (VideoSegment) it.next();
                VEClipSourceParam vEClipSourceParam = new VEClipSourceParam();
                vEClipSourceParam.clipFilePath = videoSegment.LJI(false);
                vEClipSourceParam.clipWidth = videoSegment.g;
                vEClipSourceParam.clipHeight = videoSegment.h;
                arrayList2.add(vEClipSourceParam);
                VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
                vEClipTimelineParam.speed = RecordingSpeed.NORMAL.value();
                vEClipTimelineParam.trimIn = 0;
                vEClipTimelineParam.trimOut = (int) videoSegment.c;
                arrayList3.add(vEClipTimelineParam);
            }
            this.LIZ.LJLIIL(i - arrayList.size(), arrayList2, arrayList3);
            C715310Ruw.LJ("", new ALambdaS848S0100000_17(this, 170));
        }
    }

    @Override // X.C1ALD
    public final void LJIIIZ(boolean z, boolean z2, List<? extends VideoSegment> list) {
        VideoSegment videoSegment = this.LIZLLL;
        if (videoSegment != null) {
            this.LIZIZ.speed[this.LIZJ] = videoSegment.LJII();
            this.LIZIZ.vTrimIn[this.LIZJ] = (int) videoSegment.LJIIIIZZ();
            this.LIZIZ.vTrimOut[this.LIZJ] = (int) videoSegment.LJ();
            this.LIZIZ.rotate[this.LIZJ] = C1ANI.LIZJ(videoSegment.k);
            if (list != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    this.LIZIZ.enable[i] = !((VideoSegment) obj).j;
                    i = i2;
                }
            }
            this.LIZ.LLFF(this.LIZIZ);
            LJI(0.0f, 1.0f, 1.0f, 0, 0);
        }
    }

    @Override // X.C1ALD
    public final void LJIIL(int i, int i2, List<? extends VideoSegment> videoList) {
        List<? extends VideoSegment> list;
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        int size = videoList.size();
        String[] strArr = new String[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        float[] fArr = new float[size];
        int[] iArr3 = new int[size];
        if (!videoList.isEmpty()) {
            list = videoList;
        } else {
            list = null;
        }
        int i3 = 0;
        if (list != null) {
            int i4 = 0;
            for (Object obj : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoSegment videoSegment = (VideoSegment) obj;
                strArr[i4] = videoSegment.LJI(false);
                iArr[i4] = (int) videoSegment.LJIIIIZZ();
                iArr2[i4] = (int) videoSegment.LJ();
                fArr[i4] = videoSegment.LJII();
                iArr3[i4] = videoSegment.k;
                i4 = i5;
            }
        }
        VETimelineParams vETimelineParams = new VETimelineParams(strArr);
        C720260S6z.LJ(vETimelineParams, videoList, iArr, iArr2, fArr, iArr3);
        this.LIZIZ = vETimelineParams;
        for (Object obj2 : videoList) {
            int i6 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            this.LIZIZ.videoFileIndex[i3] = ((VideoSegment) obj2).a;
            i3 = i6;
        }
    }

    @Override // X.C1ALD
    public final boolean LJI(float f, float f2, float f3, int i, int i2) {
        this.LIZ.LJJIIZ(f2, f3, f, i, i2);
        return true;
    }
}

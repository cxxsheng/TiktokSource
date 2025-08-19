package X;

import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sa7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727880Sa7 implements InterfaceC752300TWf {
    public final VEEditorResManager LIZ;
    public final int LIZIZ;
    public final EditPreviewInfo LIZJ;
    public ASVEEditor LIZLLL;
    public final TaskCompletionSource<Boolean> LJ;

    @Override // X.InterfaceC752300TWf
    public final String[] LIZ() {
        return this.LIZ.mReverseVideoPath;
    }

    @Override // X.InterfaceC752300TWf
    public final String[] LIZJ() {
        return this.LIZ.mVideoPaths;
    }

    @Override // X.InterfaceC752300TWf
    public final String[] LIZLLL() {
        return this.LIZ.mReverseAudioPaths;
    }

    @Override // X.InterfaceC752300TWf
    public final boolean LIZIZ() {
        if (this.LIZ.mReverseVideoPath != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC752300TWf
    public final Task<Boolean> prepare() {
        int[] iArr;
        ASVEEditor aSVEEditor;
        if (this.LIZ.mReverseVideoPath != null) {
            this.LJ.trySetResult(Boolean.TRUE);
        } else if (this.LIZLLL == null) {
            int i = 0;
            if (this.LIZJ.getSceneIn() <= 0 && this.LIZJ.getSceneOut() <= 0) {
                iArr = new int[]{0, this.LIZIZ};
            } else {
                iArr = new int[]{(int) this.LIZJ.getSceneIn(), (int) this.LIZJ.getSceneOut()};
            }
            int i2 = iArr[0];
            int i3 = iArr[1];
            VESize vESizeCalcTargetRes = VEUtils.calcTargetRes(this.LIZJ.getTotalVideoWidth(), this.LIZJ.getTotalVideoHeight(), C717310RyA.LIZ(this.LIZJ), this.LIZJ.getPreviewWidth());
            VEEditorResManager resManager = this.LIZ;
            String[] strArr = new String[this.LIZJ.getVideoList().size()];
            int i4 = 0;
            for (Object obj : this.LIZJ.getVideoList()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                strArr[i4] = ((EditVideoSegment) obj).getVideoPath();
                i4 = i5;
            }
            VETimelineParams vETimelineParams = new VETimelineParams(strArr);
            for (Object obj2 : this.LIZJ.getVideoList()) {
                int i6 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoCutInfo videoCutInfo = ((EditVideoSegment) obj2).getVideoCutInfo();
                if (videoCutInfo != null) {
                    vETimelineParams.vTrimIn[i] = (int) videoCutInfo.getStart();
                    vETimelineParams.vTrimOut[i] = (int) videoCutInfo.getEnd();
                    vETimelineParams.speed[i] = videoCutInfo.getSpeed();
                    vETimelineParams.rotate[i] = C1ANI.LIZJ(videoCutInfo.getRotate());
                }
                i = i6;
            }
            int i7 = vESizeCalcTargetRes.width;
            int i8 = vESizeCalcTargetRes.height;
            InterfaceC1755670vgA interfaceC1755670vgA = new InterfaceC1755670vgA() { // from class: X.0SaB
                @Override // X.InterfaceC1755670vgA
                public final void LIZ(double d) {
                }

                @Override // X.InterfaceC1755670vgA
                public final void LIZIZ(int i9) {
                    boolean z;
                    C727880Sa7 c727880Sa7 = this.LIZ;
                    if (i9 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c727880Sa7.getClass();
                    c727880Sa7.LJ.trySetResult(Boolean.valueOf(z));
                }
            };
            Intrinsics.checkNotNullParameter(resManager, "resManager");
            VEEditor vEEditorGenReverseVideo = VEEditor.genReverseVideo(resManager, vETimelineParams, i7, i8, i2, i3, interfaceC1755670vgA);
            if (vEEditorGenReverseVideo != null) {
                aSVEEditor = new ASVEEditor(vEEditorGenReverseVideo);
            } else {
                aSVEEditor = null;
            }
            this.LIZLLL = aSVEEditor;
        }
        Task<Boolean> task = this.LJ.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        return task;
    }

    public C727880Sa7(VEEditorResManager resManager, int i, EditPreviewInfo editPreviewInfo) {
        Intrinsics.checkNotNullParameter(resManager, "resManager");
        Intrinsics.checkNotNullParameter(editPreviewInfo, "editPreviewInfo");
        this.LIZ = resManager;
        this.LIZIZ = i;
        this.LIZJ = editPreviewInfo;
        this.LJ = new TaskCompletionSource<>();
    }
}

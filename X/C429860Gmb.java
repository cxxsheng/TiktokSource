package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429860Gmb implements InterfaceC426440Gh5 {
    public final HashMap<String, String> LIZ = new HashMap<>();

    @Override // X.InterfaceC426440Gh5
    public final Map<String, String> LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZ(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZLLL(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426440Gh5
    public final Set<String> LIZIZ(C426320Ggt<VideoPublishEditModel> params) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        String[] strArr = new String[1];
        File fileLJFF = LJFF(params);
        if (fileLJFF != null) {
            strLIZ = C427920GjT.LIZ(fileLJFF);
        } else {
            strLIZ = null;
        }
        strArr[0] = strLIZ;
        return SetsKt__SetsKt.hashSetOf(strArr);
    }

    public final File LJFF(C426320Ggt<VideoPublishEditModel> c426320Ggt) {
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        String animPath;
        AwemeDraft awemeDraft = c426320Ggt.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        CanvasVideoData canvasVideoDataLJIJJ = awemeDraft.LJIJJ();
        if (canvasVideoDataLJIJJ != null && (transformInfo = canvasVideoDataLJIJJ.getTransformInfo()) != null && (canvasFilterParam = transformInfo.get(0)) != null && (animPath = canvasFilterParam.getAnimPath()) != null) {
            return new File(animPath);
        }
        return null;
    }

    @Override // X.InterfaceC426440Gh5
    public final void LJ(C426320Ggt<VideoPublishEditModel> params) {
        List<CanvasFilterParam> transformInfo;
        CanvasFilterParam canvasFilterParam;
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeDraft awemeDraft = params.LIZIZ;
        Intrinsics.checkNotNull(awemeDraft);
        DraftPathService draftPathServiceLJ = C2268221DjV.LIZ().LJLL().LJ(awemeDraft.LJJIII());
        File fileLJFF = LJFF(params);
        if (fileLJFF != null) {
            File fileLJIIJ = draftPathServiceLJ.LJIIJ(fileLJFF, DraftResourceType.CANVAS_NEW_STYLE);
            CanvasVideoData canvasVideoDataLJIJJ = awemeDraft.LJIJJ();
            if (canvasVideoDataLJIJJ != null && (transformInfo = canvasVideoDataLJIJJ.getTransformInfo()) != null && (canvasFilterParam = transformInfo.get(0)) != null) {
                canvasFilterParam.setAnimPath(fileLJIIJ.getAbsolutePath());
            }
            this.LIZ.put(fileLJFF.getPath(), fileLJIIJ.getAbsolutePath());
        }
    }
}

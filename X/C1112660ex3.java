package X;

import com.bytedance.ies.cutsame.cut_android.NLEPrepareListener;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.PrepareListener;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsameconsumer.templatemodel.CanvasConfig;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.cutsameconsumer.templatemodel.TextSegment;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ex3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1112660ex3 implements NLEPrepareListener, PrepareListener {
    public TemplateSource LIZ;
    public NLETemplateSource LIZIZ;
    public TemplateModel LIZJ;
    public NLETemplateModel LIZLLL;

    public void LIZIZ(int i, int i2, String aspectRatio) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
    }

    public void LIZJ(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
    }

    public void LIZLLL(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
    }

    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
    public void onError(int i, String str) {
        throw null;
    }

    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
    public void onProgress(float f, String str) {
    }

    public TemplateSource LIZ() {
        return this.LIZ;
    }

    public void LJ(NLETemplateModel nLETemplateModel) {
        this.LIZLLL = nLETemplateModel;
    }

    public void LJFF(NLETemplateSource nLETemplateSource) {
        this.LIZIZ = nLETemplateSource;
    }

    public void LJI(TemplateModel templateModel) {
        this.LIZJ = templateModel;
    }

    public void LJII(TemplateSource templateSource) {
        this.LIZ = templateSource;
    }

    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
    public void onSuccess(NLETemplateModel nLETemplateModel) {
        ArrayList<MediaItem> arrayListLIZ;
        ArrayList<TextItem> arrayListLIZIZ = null;
        if (nLETemplateModel != null) {
            arrayListLIZ = C1095240eUx.LIZ(nLETemplateModel);
            arrayListLIZIZ = C1095240eUx.LIZIZ(nLETemplateModel);
        } else {
            arrayListLIZ = null;
        }
        LIZLLL(arrayListLIZ, arrayListLIZIZ);
    }

    @Override // com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
    public void onPreSuccess(NLETemplateModel nLETemplateModel) {
        ArrayList<MediaItem> arrayListLIZ;
        int iLIZJ;
        LJ(nLETemplateModel);
        ArrayList<TextItem> arrayListLIZIZ = null;
        if (nLETemplateModel != null) {
            arrayListLIZ = C1095240eUx.LIZ(nLETemplateModel);
            arrayListLIZIZ = C1095240eUx.LIZIZ(nLETemplateModel);
        } else {
            arrayListLIZ = null;
        }
        LIZJ(arrayListLIZ, arrayListLIZIZ);
        int iLIZIZ = 0;
        if (nLETemplateModel != null) {
            iLIZJ = (int) nLETemplateModel.LJLIL().LIZJ();
            iLIZIZ = (int) nLETemplateModel.LJLIL().LIZIZ();
        } else {
            iLIZJ = 0;
        }
        LIZIZ(iLIZJ, iLIZIZ, "original");
    }

    @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
    public void onSuccess(TemplateModel templateModel) {
        TemplateSource templateSourceLIZ = LIZ();
        if (templateSourceLIZ == null) {
            return;
        }
        List<VideoSegment> listLLJJIJIIJIL = templateSourceLIZ.LLJJIJIIJIL();
        Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
        ArrayList<MediaItem> arrayListLIZLLL = C1113650eye.LIZLLL(listLLJJIJIIJIL);
        List<TextSegment> listLLJJIJI = templateSourceLIZ.LLJJIJI();
        Intrinsics.checkNotNullExpressionValue(listLLJJIJI, "getTextSegments(...)");
        LIZLLL(arrayListLIZLLL, C1113650eye.LIZJ(listLLJJIJI));
    }

    @Override // com.bytedance.ies.cutsame.cut_android.PrepareListener
    public void onPreSuccess(TemplateModel templateModel) {
        String strLIZIZ;
        int widthNative;
        CanvasConfig canvasConfigLIZ;
        CanvasConfig canvasConfigLIZ2;
        LJI(templateModel);
        TemplateSource templateSourceLIZ = LIZ();
        if (templateSourceLIZ == null) {
            return;
        }
        List<VideoSegment> listLLJJIJIIJIL = templateSourceLIZ.LLJJIJIIJIL();
        Intrinsics.checkNotNullExpressionValue(listLLJJIJIIJIL, "getVideoSegment(...)");
        ArrayList<MediaItem> arrayListLIZLLL = C1113650eye.LIZLLL(listLLJJIJIIJIL);
        List<TextSegment> listLLJJIJI = templateSourceLIZ.LLJJIJI();
        Intrinsics.checkNotNullExpressionValue(listLLJJIJI, "getTextSegments(...)");
        LIZJ(arrayListLIZLLL, C1113650eye.LIZJ(listLLJJIJI));
        if (templateModel == null || (canvasConfigLIZ2 = templateModel.LIZ()) == null || (strLIZIZ = canvasConfigLIZ2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        int heightNative = 0;
        if (templateModel != null && (canvasConfigLIZ = templateModel.LIZ()) != null) {
            canvasConfigLIZ.LIZ();
            widthNative = (int) CanvasConfig.getWidthNative(canvasConfigLIZ.LIZ);
        } else {
            widthNative = 0;
            if (templateModel != null) {
            }
            LIZIZ(widthNative, heightNative, strLIZIZ);
        }
        CanvasConfig canvasConfigLIZ3 = templateModel.LIZ();
        if (canvasConfigLIZ3 != null) {
            canvasConfigLIZ3.LIZ();
            heightNative = (int) CanvasConfig.getHeightNative(canvasConfigLIZ3.LIZ);
        }
        LIZIZ(widthNative, heightNative, strLIZIZ);
    }
}

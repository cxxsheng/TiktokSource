package X;

import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackBrushData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760300TlJ {
    public static final boolean LIZIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getNativeTextData() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (!LJ(infiniPackData) && !C2268221DjV.LIZ().LJIIL().LIZLLL(infiniPackData)) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
        if (infiniPackData.getAiImageExpandData().getStatus() == 1 && infiniPackData.getAiImageExpandData().getRecoveryData() != null) {
            return true;
        }
        return false;
    }

    public static final int LIZ(InfiniPackData data, CreationData creationData, PackEditorRuntime editor) {
        boolean z;
        String effectListString;
        SlideGenericTemplateModel slideGenericTemplateModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(editor, "editor");
        int canvasWidthOnSurface = data.getSyntheticData().getCanvasWidthOnSurface();
        int canvasHeightOnSurface = data.getSyntheticData().getCanvasHeightOnSurface();
        List<InterfaceC732090Sgu> listLLJ = editor.LJIIJ().LLJ();
        boolean z2 = false;
        if ((listLLJ instanceof Collection) && listLLJ.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = listLLJ.iterator();
            while (it.hasNext()) {
                if (C760310TlK.LIZ(((InterfaceC732090Sgu) it.next()).LJJJ())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        int originalHeightOnSurface = data.getSyntheticData().getOriginalHeightOnSurface();
        int originalWidthOnSurface = data.getSyntheticData().getOriginalWidthOnSurface();
        if (originalHeightOnSurface > canvasHeightOnSurface) {
            if (InfiniPackDataReviewerExtKt.LJIILJJIL(data)) {
                return 1;
            }
            return 2;
        }
        if ((originalHeightOnSurface == canvasHeightOnSurface && canvasWidthOnSurface == originalWidthOnSurface) || InfiniPackDataReviewerExtKt.LJJIJIIJI(data) || C760680Tlv.LIZIZ(editor.LJIIJ().LLII(0L).LJIL())) {
            return 1;
        }
        InfiniEditEffectData editPageEffectData = data.getEditPageEffectData();
        Boolean boolValueOf = null;
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            effectListString = editPageSlideEffectMobModel.getEffectListString();
        } else {
            effectListString = null;
        }
        if (!StringUtils.isEmpty(effectListString) && !InfiniPackDataReviewerExtKt.LJJJIL(data)) {
            return 1;
        }
        InfiniEditEffectData editPageEffectData2 = data.getEditPageEffectData();
        if ((editPageEffectData2 != null && (slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate()) || !editor.LJIIJ().LLII(0L).LJIIJ().isEmpty()) {
            return 1;
        }
        if (creationData != null) {
            boolValueOf = Boolean.valueOf(TextUtils.equals(creationData.getEditDuetModel().getDuetLayoutLogMode(), "3"));
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            return 1;
        }
        float f = (canvasHeightOnSurface - originalHeightOnSurface) / 2.0f;
        float f2 = originalHeightOnSurface;
        boolean zLIZLLL = LIZLLL(data, f, f + f2, canvasHeightOnSurface);
        InfiniPackBrushData brushData = data.getBrushData();
        if ((brushData.getBrushStickerTop() != -1.0f && Math.abs((brushData.getBrushStickerTop() * canvasHeightOnSurface) / 2) > f2 / 2.0f) || (brushData.getBrushStickerBottom() != -1.0f && Math.abs((brushData.getBrushStickerBottom() * canvasHeightOnSurface) / 2) > f2 / 2.0f)) {
            z2 = true;
        }
        if (zLIZLLL || z2) {
            return 1;
        }
        if (!z) {
            return 2;
        }
        return 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r9, float r10, float r11, int r12) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C760300TlJ.LIZLLL(com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData, float, float, int):boolean");
    }
}

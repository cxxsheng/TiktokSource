package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateEditor;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CutSameRestoreNleDataHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.CutSameRestoreTemplateHandler;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Tep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756280Tep {
    public static InterfaceC426510GhC LIZ(AwemeDraft draft) {
        String strLJLILLLLZI;
        NLEModel nLEModelLJIIIZ;
        NLEModel nLEModelLJIIIZ2;
        InfiniProjectData infiniProjectData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (draft.LLJILLL()) {
            InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = draft.LJJLIIIIJ();
            if ((infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) && (infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ) != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null) {
                strLJLILLLLZI = infiniPackData.getNleString();
            }
            return new CutSameRestoreTemplateHandler();
        }
        strLJLILLLLZI = draft.LJLILLLLZI();
        if (strLJLILLLLZI != null && !StringsKt__StringsKt.isBlank(strLJLILLLLZI)) {
            NLEEditor nLEEditorLIZ = C0SRG.LIZ();
            NLEError nLEErrorLJIILIIL = nLEEditorLIZ.LJIILIIL(strLJLILLLLZI);
            NLEError nLEError = NLEError.SUCCESS;
            if (nLEErrorLJIILIIL != nLEError || (nLEModelLJIIIZ2 = nLEEditorLIZ.LJIIIZ()) == null || nLEModelLJIIIZ2.LJJJLL() == null) {
                nLEEditorLIZ = new NLETemplateEditor();
                if (nLEEditorLIZ.LJIILIIL(strLJLILLLLZI) != nLEError || (nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ()) == null || nLEModelLJIIIZ.LJJJLL() == null || nLEEditorLIZ == null) {
                    C1G59.LJI(C0GFS.LIZIZ, "CutSame use CutSameRestoreTemplateHandler");
                    return new CutSameRestoreTemplateHandler();
                }
            }
            C1G59.LJI(C0GFS.LIZIZ, "CutSame use CutSameRestoreNleDataHandler");
            return new CutSameRestoreNleDataHandler(nLEEditorLIZ);
        }
        return new CutSameRestoreTemplateHandler();
    }
}

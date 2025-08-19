package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.renderinfo.InfiniRenderInfoComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760580Tll {
    public static final boolean LJI(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        return InfiniPackDataReviewerExtKt.LJJJJLL(interfaceC741680SwN.getData());
    }

    public static final boolean LJII(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return false;
        }
        return InfiniPackDataReviewerExtKt.LJJLIIIJ(interfaceC741680SwN.getData());
    }

    public static final boolean LJIIIIZZ(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        return InfiniPackDataReviewerExtKt.LJJLIIIJJI(interfaceC741680SwN.getData());
    }

    public static final boolean LJIILJJIL(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return false;
        }
        return InfiniPackDataReviewerExtKt.LJFF(interfaceC741680SwN.getData());
    }

    public static final boolean LJIILL(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return false;
        }
        return C760300TlJ.LJ(interfaceC741680SwN.getData());
    }

    public static final AICreationEditModel LIZ(InterfaceC741680SwN interfaceC741680SwN) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        InfiniPackData data = interfaceC741680SwN.getData();
        Intrinsics.checkNotNullParameter(data, "<this>");
        InfiniEditEffectData editPageEffectData = data.getEditPageEffectData();
        if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            return editPageSlideEffectMobModel.getAiCreationEditModel();
        }
        return null;
    }

    public static final String LIZIZ(InterfaceC741680SwN interfaceC741680SwN) {
        String categoryId;
        if (interfaceC741680SwN == null) {
            return null;
        }
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL = LJIIL(interfaceC741680SwN);
        if (slideGenericTemplateModelLJIIL != null && (categoryId = slideGenericTemplateModelLJIIL.getCategoryId()) != null) {
            return categoryId;
        }
        SlideGenericTemplateModel slideGenericTemplateModelLJIIL2 = LJIIL(interfaceC741680SwN);
        if (slideGenericTemplateModelLJIIL2 == null) {
            return null;
        }
        return slideGenericTemplateModelLJIIL2.getLastSelectCategoryId();
    }

    public static final boolean LIZLLL(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        if (interfaceC741680SwN.getEditor().LIZ.LJIIIZ().LJJJJI("brush_track_key", "brush_track_tag") != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIZ(InterfaceC741680SwN interfaceC741680SwN) {
        String preprocessingImageTemplate;
        if (interfaceC741680SwN == null) {
            return false;
        }
        InfiniEditEffectData editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData();
        if (editPageEffectData != null) {
            preprocessingImageTemplate = editPageEffectData.getPreprocessingImageTemplate();
        } else {
            preprocessingImageTemplate = null;
        }
        return StringExtKt.isNotNullOrEmpty(preprocessingImageTemplate);
    }

    public static final SlideGenericTemplateModel LJIIL(InterfaceC741680SwN interfaceC741680SwN) {
        InfiniEditEffectData editPageEffectData;
        if (interfaceC741680SwN == null || (editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData()) == null) {
            return null;
        }
        return editPageEffectData.getSlideGenericTemplateModel();
    }

    public static final boolean LJIILIIL(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null || interfaceC741680SwN.getData().getAiEnhanceData().getRecoveryData() == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r2 != null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZJ(X.InterfaceC741680SwN r2) {
        /*
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r2 = LJIIL(r2)
            r1 = 0
            if (r2 == 0) goto L27
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r2.getEffect()
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.sticker.template.GenericTemplate r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.toGenericTemplate(r0)
            if (r0 == 0) goto L20
            com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel r0 = r0.getGenericTemplateModel()
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getTemplate_id()
            if (r0 == 0) goto L20
            return r0
        L20:
            if (r2 == 0) goto L27
        L22:
            java.lang.String r1 = r2.getLastSelectTemplateId()
            return r1
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C760580Tll.LIZJ(X.0SwN):java.lang.String");
    }

    public static final boolean LJIIJ(InterfaceC741680SwN interfaceC741680SwN) {
        if (interfaceC741680SwN == null) {
            return false;
        }
        InfiniRenderInfoComponent.j.getClass();
        return InfiniRenderInfoComponent.f13455m.contains(interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo().getStyle());
    }

    public static final GenericTemplate LJIILLIIL(InterfaceC741680SwN interfaceC741680SwN) {
        InfiniPackData data;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Effect effect;
        if (interfaceC741680SwN == null || (data = interfaceC741680SwN.getData()) == null || (editPageEffectData = data.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || (effect = slideGenericTemplateModel.getEffect()) == null) {
            return null;
        }
        return GenericTemplateExtKt.toGenericTemplate(effect);
    }

    public static final boolean LJ(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        List<InterfaceC732090Sgu> listLLJ = interfaceC741680SwN.getEditor().LJIIJ().LLJ();
        if (!(listLLJ instanceof Collection) || !listLLJ.isEmpty()) {
            Iterator<T> it = listLLJ.iterator();
            while (it.hasNext()) {
                if (((InterfaceC732090Sgu) it.next()).LJII().hasPreMvp()) {
                    return true;
                }
            }
        }
        if (interfaceC741680SwN.getEditor().LJIILIIL().LJZI()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIJJI(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        if (interfaceC741680SwN.getEditor().LJIIJ().LLJ().size() > 1) {
            return true;
        }
        if (!interfaceC741680SwN.getEditor().LJIIJ().LLJ().isEmpty() && interfaceC741680SwN.getEditor().LJIIJ().LLII(0L).getResourceInfo().getSecond().intValue() == 3) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(InterfaceC741680SwN interfaceC741680SwN) {
        boolean z;
        InfiniEditEffectData editPageEffectData;
        boolean z2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        boolean zAreEqual;
        InfiniEditEffectData editPageEffectData2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        Effect effect2;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel3;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel4;
        Effect effect3;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel5;
        Effect effect4;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        InfiniPackData data = interfaceC741680SwN.getData();
        Intrinsics.checkNotNullParameter(data, "<this>");
        InfiniEditEffectData editPageEffectData3 = data.getEditPageEffectData();
        if (editPageEffectData3 != null && (editPageSlideEffectMobModel5 = editPageEffectData3.getEditPageSlideEffectMobModel()) != null && (effect4 = editPageSlideEffectMobModel5.getEffect()) != null && C418540GMn.LJJJJIZL(effect4)) {
            z = true;
        } else {
            z = false;
        }
        InfiniEditEffectData editPageEffectData4 = data.getEditPageEffectData();
        if ((editPageEffectData4 != null && (editPageSlideEffectMobModel4 = editPageEffectData4.getEditPageSlideEffectMobModel()) != null && (effect3 = editPageSlideEffectMobModel4.getEffect()) != null && C418540GMn.LJJIJLIJ(effect3)) || ((editPageEffectData = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel.getEffect()) != null && C418540GMn.LJJJIL(effect))) {
            z2 = true;
        } else {
            z2 = false;
        }
        InfiniEditEffectData editPageEffectData5 = data.getEditPageEffectData();
        if (editPageEffectData5 != null && (editPageSlideEffectMobModel3 = editPageEffectData5.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel3.getAiCreationEditModel()) != null && (ugcLoraData = aiCreationEditModel.getUgcLoraData()) != null) {
            zAreEqual = Intrinsics.areEqual(ugcLoraData.isLoraUGC(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (z || ((z2 && (editPageEffectData2 = data.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (effect2 = editPageSlideEffectMobModel2.getEffect()) != null && C418540GMn.LJJIIJ(effect2)) || zAreEqual)) {
            return true;
        }
        return false;
    }
}

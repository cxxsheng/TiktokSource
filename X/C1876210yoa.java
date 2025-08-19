package X;

import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.property.OpenTemplateFollowEffectOptimize;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876210yoa {
    public static final void LIZ(GenericTemplate genericTemplate, NPPreset nPPreset) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        Intrinsics.checkNotNullParameter(genericTemplate, "genericTemplate");
        if (OpenTemplateFollowEffectOptimize.LIZ() && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            Integer numValueOf = Integer.valueOf((int) genericTemplateModel.getType());
            int index = GenericTemplateType.Vimo.getIndex();
            if (numValueOf == null || index != numValueOf.intValue()) {
                int index2 = GenericTemplateType.PixelPlastic.getIndex();
                if (numValueOf == null || index2 != numValueOf.intValue()) {
                    return;
                }
            }
            CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
            String template_id2 = null;
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            } else {
                template_id = null;
            }
            if (StringExtKt.isNotNullOrEmpty(template_id) && nPPreset != null && nPPreset.getContentModel() != null) {
                CKGenericTemplateModel genericTemplateModel3 = genericTemplate.getGenericTemplateModel();
                if (genericTemplateModel3 != null) {
                    template_id2 = genericTemplateModel3.getTemplate_id();
                }
                NLEModel contentModel = nPPreset.getContentModel();
                NLEMediaPublicJniJNI.NLEMediaUtil_createMediaResource(template_id2, NLEModel.LJJJJL(contentModel), contentModel);
            }
        }
    }
}

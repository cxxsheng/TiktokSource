package X;

import com.bytedance.creationkit.jni.NPDynamicSlotType;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.property.MvAbilityRecategorization;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.pixelplastic.MaterialConfig;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U83, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U83 {
    public static final boolean LJ(CKGenericTemplateModel cKGenericTemplateModel) {
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        return ExtensionKt.LIZ(cKGenericTemplateModel).contains("IT2VT");
    }

    public static final boolean LJFF(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!LIZJ(effect) && !LIZLLL(effect)) {
            return false;
        }
        return true;
    }

    public static final boolean LJII(CKGenericTemplateModel cKGenericTemplateModel) {
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        List<String> listLIZ = ExtensionKt.LIZ(cKGenericTemplateModel);
        if (!(listLIZ instanceof Collection) || !listLIZ.isEmpty()) {
            for (Object obj : listLIZ) {
                if (Intrinsics.areEqual(obj, "C_I") || Intrinsics.areEqual(obj, "C_II")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZ(GenericTemplate genericTemplate) {
        CKGenericTemplateModel genericTemplateModel;
        List<PixelRequireMaterial> listLIZJ;
        Intrinsics.checkNotNullParameter(genericTemplate, "<this>");
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(genericTemplate);
        if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null && (listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(genericTemplateModel, false)) != null && !listLIZJ.isEmpty() && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                if (((PixelRequireMaterial) it.next()).getAsyncAIEffect()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZIZ(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        List<PixelRequireMaterial> listLIZJ;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(genericTemplateModel, false)) != null && !listLIZJ.isEmpty() && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                if (((PixelRequireMaterial) it.next()).getPrepare()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZJ(Effect effect) {
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        List<PixelRequireMaterial> listLJIILL;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(effect) && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (listLJIILL = ExtensionKt.LJIILL(genericTemplateModel)) != null && !listLJIILL.isEmpty() && (!(listLJIILL instanceof Collection) || !listLJIILL.isEmpty())) {
            for (PixelRequireMaterial pixelRequireMaterial : listLJIILL) {
                if (pixelRequireMaterial.getPrepare() && pixelRequireMaterial.isKoutu()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZLLL(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        List<PixelRequireMaterial> listLIZJ;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(genericTemplateModel, false)) != null && !listLIZJ.isEmpty() && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                if (((PixelRequireMaterial) it.next()).isAigc()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJI(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        List<PixelRequireMaterial> listLIZJ;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(genericTemplateModel, false)) != null && !listLIZJ.isEmpty() && (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty())) {
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                MaterialConfig materialConfig = ((PixelRequireMaterial) it.next()).getMaterialConfig();
                if (materialConfig != null) {
                    Integer slotType = materialConfig.getSlotType();
                    int iOrdinal = NPDynamicSlotType.Image.ordinal();
                    if (slotType != null && slotType.intValue() == iOrdinal) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final String LJIIIIZZ(CKGenericTemplateModel cKGenericTemplateModel) {
        String strLJIIIZ;
        Lazy lazy = MvAbilityRecategorization.LIZ;
        if (((Boolean) MvAbilityRecategorization.LIZ.getValue()).booleanValue()) {
            if (cKGenericTemplateModel == null || ((cKGenericTemplateModel.getType() != GenericTemplateType.Vimo.getIndex() && cKGenericTemplateModel.getType() != GenericTemplateType.PixelPlastic.getIndex() && cKGenericTemplateModel.getType() != GenericTemplateType.PixelImageTemplate.getIndex()) || (strLJIIIZ = ExtensionKt.LJIIIZ(cKGenericTemplateModel)) == null)) {
                return "";
            }
            return strLJIIIZ;
        }
        if (cKGenericTemplateModel == null) {
            return "null-1";
        }
        if (cKGenericTemplateModel.getType() != GenericTemplateType.Vimo.getIndex() && cKGenericTemplateModel.getType() != GenericTemplateType.PixelPlastic.getIndex()) {
            return "null-2";
        }
        List<PixelRequireMaterial> listLIZJ = PixelPlasticPackComposer2NLEModelKt.LIZJ(cKGenericTemplateModel, false);
        if (listLIZJ != null) {
            if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
                Iterator<T> it = listLIZJ.iterator();
                while (it.hasNext()) {
                    if (((PixelRequireMaterial) it.next()).isAigc()) {
                        return "aigc-t";
                    }
                }
            }
            if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
                return "normal-t";
            }
            Iterator<T> it2 = listLIZJ.iterator();
            while (it2.hasNext()) {
                if (((PixelRequireMaterial) it2.next()).getPrepare()) {
                    if ((listLIZJ instanceof Collection) && listLIZJ.isEmpty()) {
                        return "prepare-other";
                    }
                    Iterator<T> it3 = listLIZJ.iterator();
                    while (it3.hasNext()) {
                        if (((PixelRequireMaterial) it3.next()).isKoutu()) {
                            return "koutu-t";
                        }
                    }
                    return "prepare-other";
                }
            }
            return "normal-t";
        }
        return "normal-t";
    }
}

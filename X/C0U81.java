package X;

import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotUtil;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.property.EnableReadNleFeatureCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0U81, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U81 {
    public static final boolean LIZLLL(Effect effect) {
        if (LJI(effect) > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(Effect effect) {
        List<String> listLJFF;
        Set set;
        if (!LIZLLL(effect) || (listLJFF = LJFF(effect)) == null || (set = CollectionsKt___CollectionsKt.toSet(listLJFF)) == null || set.size() <= 1) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(CKGenericTemplateModel cKGenericTemplateModel) {
        String strLIZIZ;
        if (cKGenericTemplateModel != null && C759160TjT.LIZLLL(Boolean.valueOf(GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(cKGenericTemplateModel))) && (strLIZIZ = C1879550yty.LIZIZ(cKGenericTemplateModel)) != null) {
            ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ);
            if (dynamicSlotInfosFromSummary.size() > 1 && dynamicSlotInfosFromSummary.size() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZ(Effect effect) {
        Boolean boolValueOf;
        CKGenericTemplateModel genericTemplateModel;
        String strLIZIZ;
        CKGenericTemplateModel genericTemplateModel2;
        List<String> listLIZ;
        if (effect == null) {
            return false;
        }
        if (((Boolean) EnableReadNleFeatureCache.LIZ.getValue()).booleanValue()) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel2 = genericTemplate.getGenericTemplateModel()) == null || (listLIZ = ExtensionKt.LIZ(genericTemplateModel2)) == null || !listLIZ.contains("TEMPLATE_PRE_AIGC")) {
                return false;
            }
            return true;
        }
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        Boolean boolValueOf2 = null;
        if (genericTemplate2 != null) {
            boolValueOf = Boolean.valueOf(GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate2));
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            return false;
        }
        GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate3 != null && (genericTemplateModel = genericTemplate3.getGenericTemplateModel()) != null && (strLIZIZ = C1879550yty.LIZIZ(genericTemplateModel)) != null) {
            boolValueOf2 = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "TEMPLATE_PRE_AIGC", false, 2, (Object) null));
        }
        return C759160TjT.LIZLLL(boolValueOf2);
    }

    public static final boolean LIZIZ(GenericTemplate genericTemplate) {
        Boolean boolValueOf;
        CKGenericTemplateModel genericTemplateModel;
        String strLIZIZ;
        CKGenericTemplateModel genericTemplateModel2;
        List<String> listLIZ;
        if (((Boolean) EnableReadNleFeatureCache.LIZ.getValue()).booleanValue()) {
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(genericTemplate);
            if (genericTemplate2 == null || (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) == null || (listLIZ = ExtensionKt.LIZ(genericTemplateModel2)) == null || !listLIZ.contains("AI_MATTING")) {
                return false;
            }
            return true;
        }
        GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(genericTemplate);
        Boolean boolValueOf2 = null;
        if (genericTemplate3 != null) {
            boolValueOf = Boolean.valueOf(GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate3));
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf)) {
            return false;
        }
        GenericTemplate genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(genericTemplate);
        if (genericTemplate4 != null && (genericTemplateModel = genericTemplate4.getGenericTemplateModel()) != null && (strLIZIZ = C1879550yty.LIZIZ(genericTemplateModel)) != null) {
            boolValueOf2 = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "AI_MATTING", false, 2, (Object) null));
        }
        return C759160TjT.LIZLLL(boolValueOf2);
    }

    public static final List<String> LJFF(Effect effect) {
        Boolean boolValueOf;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String strLIZIZ;
        if (effect == null || !GenericTemplateExtKt.isGenericTemplate(effect)) {
            return null;
        }
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate2 != null) {
            boolValueOf = Boolean.valueOf(GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate2));
        } else {
            boolValueOf = null;
        }
        if (!C759160TjT.LIZLLL(boolValueOf) || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (strLIZIZ = C1879550yty.LIZIZ(genericTemplateModel)) == null) {
            return null;
        }
        ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ);
        Intrinsics.checkNotNull(dynamicSlotInfosFromSummary);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dynamicSlotInfosFromSummary, 10));
        Iterator<NPDynamicSlotInfo> it = dynamicSlotInfosFromSummary.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getReproductionId());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (StringExtKt.isNotNullOrEmpty((String) next)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public static final int LJI(Effect effect) {
        Boolean boolValueOf;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String strLIZIZ;
        if (effect == null || !GenericTemplateExtKt.isGenericTemplate(effect)) {
            return 0;
        }
        GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate2 != null) {
            boolValueOf = Boolean.valueOf(GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate2));
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf) && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (strLIZIZ = C1879550yty.LIZIZ(genericTemplateModel)) != null) {
            ArrayList<NPDynamicSlotInfo> dynamicSlotInfosFromSummary = NPDynamicSlotUtil.getDynamicSlotInfosFromSummary(strLIZIZ);
            if (dynamicSlotInfosFromSummary.size() > 1) {
                return dynamicSlotInfosFromSummary.size();
            }
        }
        return 0;
    }
}

package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Go9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430820Go9 {
    public static final <T extends SlipEffect> Map<String, T> LIZ(List<? extends T> list) {
        String template_id;
        Intrinsics.checkNotNullParameter(list, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            SlipEffect slipEffect = (SlipEffect) it.next();
            if (GenericTemplateExtKt.isGenericTemplate(C2306291F9c.LIZ(slipEffect))) {
                Effect effectLIZ = C2306291F9c.LIZ(slipEffect);
                Intrinsics.checkNotNull(effectLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.template.GenericTemplate");
                CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) effectLIZ).getGenericTemplateModel();
                if (genericTemplateModel != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
                    linkedHashMap.put(template_id, slipEffect);
                }
            } else {
                linkedHashMap.put(C2306291F9c.LIZ(slipEffect).getEffectId(), slipEffect);
            }
        }
        return linkedHashMap;
    }
}

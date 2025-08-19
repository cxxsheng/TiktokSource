package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765280TtL {
    public static final String LIZ(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (template_id = genericTemplateModel.getTemplate_id()) == null) {
            return effect.getEffectId();
        }
        return template_id;
    }

    public static final String LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJII(C699860RQn.LJII(LIZIZ(effect), "statistic"), "tool_vesrion");
    }

    public static final String LIZIZ(Effect effect) {
        CKGenericTemplateModel genericTemplateModel;
        Map<String, Object> business_data;
        Object obj;
        String string;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
        if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (business_data = genericTemplateModel.getBusiness_data()) == null || (obj = business_data.get("sdk_extra")) == null || (string = obj.toString()) == null) {
            return effect.getSdkExtra();
        }
        return string;
    }
}

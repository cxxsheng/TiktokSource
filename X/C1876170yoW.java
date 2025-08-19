package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876170yoW {
    public static final String LIZ(GenericTemplate genericTemplate) {
        String template_id;
        String title;
        Intrinsics.checkNotNullParameter(genericTemplate, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("templateId=");
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        Long lValueOf = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append(" title=");
        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            title = genericTemplateModel2.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        sb.append(" type=");
        CKGenericTemplateModel genericTemplateModel3 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel3 != null) {
            lValueOf = Long.valueOf(genericTemplateModel3.getType());
        }
        sb.append(lValueOf);
        return StringBuilderCache.release(sb);
    }
}

package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772620UCj {
    public static final boolean LIZ(InterfaceC1373650lk0 interfaceC1373650lk0, GenericTemplate template) {
        String template_id;
        Intrinsics.checkNotNullParameter(interfaceC1373650lk0, "<this>");
        Intrinsics.checkNotNullParameter(template, "template");
        String id = interfaceC1373650lk0.getId();
        CKGenericTemplateModel genericTemplateModel = template.getGenericTemplateModel();
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        return Intrinsics.areEqual(id, template_id);
    }
}

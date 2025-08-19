package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771150U6s {
    public static final String LIZIZ(GenericTemplate genericTemplate) {
        String template_id;
        Intrinsics.checkNotNullParameter(genericTemplate, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[id:");
        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
        String title = null;
        if (genericTemplateModel != null) {
            template_id = genericTemplateModel.getTemplate_id();
        } else {
            template_id = null;
        }
        sb.append(template_id);
        sb.append(", name:");
        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
        if (genericTemplateModel2 != null) {
            title = genericTemplateModel2.getTitle();
        }
        sb.append(title);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static final boolean LIZJ(C771410U7s c771410U7s) {
        C771160U6t c771160U6t;
        Intrinsics.checkNotNullParameter(c771410U7s, "<this>");
        C771160U6t c771160U6t2 = c771410U7s.LJ;
        Boolean boolValueOf = null;
        if (c771160U6t2 != null) {
            boolValueOf = Boolean.valueOf(c771160U6t2.LJ);
        }
        if (!C759160TjT.LIZLLL(boolValueOf) || (c771160U6t = c771410U7s.LJ) == null) {
            return false;
        }
        InterfaceC741680SwN interfaceC741680SwN = c771160U6t.LIZ;
        InterfaceC741680SwN interfaceC741680SwN2 = c771160U6t.LJFF;
        if (interfaceC741680SwN == null || C760580Tll.LJII(interfaceC741680SwN) || interfaceC741680SwN2 == null) {
            return false;
        }
        return true;
    }

    public static final void LIZ(InterfaceC771450U7w interfaceC771450U7w, String functionName, C0U6Y applyScene, String str) {
        Intrinsics.checkNotNullParameter(interfaceC771450U7w, "<this>");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(applyScene, "applyScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(applyScene.getName());
        sb.append(' ');
        sb.append(interfaceC771450U7w.getScene().LIZ);
        sb.append(' ');
        sb.append(functionName);
        sb.append(' ');
        sb.append(str);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
    }
}

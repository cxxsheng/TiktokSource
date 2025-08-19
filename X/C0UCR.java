package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCR {
    public static final InterfaceC1373650lk0 LIZ(SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "<this>");
        if (GenericTemplateExtKt.isTemplateTypeOfGeneric(C2306291F9c.LIZ(slipEffect))) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
            Intrinsics.checkNotNull(genericTemplate);
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            Intrinsics.checkNotNull(genericTemplateModel);
            return new C0UCT(genericTemplateModel);
        }
        if (slipEffect instanceof C772600UCh) {
            return new C772660UCn(((C772600UCh) slipEffect).LIZ);
        }
        return C772700UCr.LIZ;
    }

    public static final SlipEffect LIZIZ(InterfaceC1373650lk0 interfaceC1373650lk0, String source) {
        Intrinsics.checkNotNullParameter(interfaceC1373650lk0, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        if (interfaceC1373650lk0 instanceof C772660UCn) {
            C772660UCn c772660UCn = (C772660UCn) interfaceC1373650lk0;
            String str = c772660UCn.LIZ;
            c772660UCn.getClass();
            return new C772600UCh(str, C772110UAk.LIZ());
        }
        if (interfaceC1373650lk0 instanceof C0UCT) {
            return new SlipEffect.SlipHotEffect(new GenericTemplate(((C0UCT) interfaceC1373650lk0).LIZ), source);
        }
        return C0UAZ.LIZ;
    }
}

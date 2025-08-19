package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707210Rhs extends C707220Rht {
    public final C707310Ri2 LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C707220Rht
    public final Effect LIZJ(SlideDataProcessSession<SlipEffect> session) {
        Effect effectInvoke;
        C0RVB c0rvbStickerChanges;
        MutableLiveData mutableLiveDataLIZIZ;
        Intrinsics.checkNotNullParameter(session, "session");
        InterfaceC700130RRo interfaceC700130RRo = this.LIZ;
        if (interfaceC700130RRo == null || (c0rvbStickerChanges = interfaceC700130RRo.stickerChanges()) == null || (mutableLiveDataLIZIZ = c0rvbStickerChanges.LIZIZ()) == null || (effectInvoke = (Effect) mutableLiveDataLIZIZ.getValue()) == null) {
            effectInvoke = this.LIZIZ.invoke();
        }
        if (session.LIZ.LIZIZ.LIZLLL.invoke().booleanValue() && effectInvoke == null) {
            return this.LIZLLL.LIZLLL.getFirst();
        }
        return effectInvoke;
    }

    @Override // X.C707220Rht
    public final boolean LIZIZ(SlipEffect.SlipHotEffect hotEffect, Effect currentEffect) {
        String parentId;
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        CKGenericTemplateModel genericTemplateModel2;
        Intrinsics.checkNotNullParameter(hotEffect, "hotEffect");
        Intrinsics.checkNotNullParameter(currentEffect, "currentEffect");
        if (Intrinsics.areEqual(C2306291F9c.LIZ(hotEffect), currentEffect) || ((parentId = currentEffect.getParentId()) != null && parentId.length() != 0 && Intrinsics.areEqual(currentEffect.getParentId(), hotEffect.LIZ.getEffectId()))) {
            return true;
        }
        if (GenericTemplateExtKt.isGenericTemplate(hotEffect.LIZ) && GenericTemplateExtKt.isGenericTemplate(currentEffect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(hotEffect.LIZ);
            String template_id2 = null;
            if (genericTemplate != null && genericTemplate.getGenericTemplateModel() != null) {
                GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(hotEffect.LIZ);
                if (genericTemplate2 != null && (genericTemplateModel2 = genericTemplate2.getGenericTemplateModel()) != null) {
                    template_id = genericTemplateModel2.getTemplate_id();
                } else {
                    template_id = null;
                }
                GenericTemplate genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(currentEffect);
                if (genericTemplate3 != null && (genericTemplateModel = genericTemplate3.getGenericTemplateModel()) != null) {
                    template_id2 = genericTemplateModel.getTemplate_id();
                }
                if (Intrinsics.areEqual(template_id, template_id2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C707210Rhs(InterfaceC700130RRo interfaceC700130RRo, C707310Ri2 slideDataManager, Function0<? extends Effect> getCurrentEffect) {
        super(interfaceC700130RRo, getCurrentEffect, slideDataManager);
        Intrinsics.checkNotNullParameter(slideDataManager, "slideDataManager");
        Intrinsics.checkNotNullParameter(getCurrentEffect, "getCurrentEffect");
        this.LIZLLL = slideDataManager;
    }
}

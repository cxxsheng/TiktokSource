package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rkp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C709040Rkp implements InterfaceC707270Rhy<SlipEffect> {
    public final EditInsertPropConfig LIZ;
    public final C707310Ri2 LIZIZ;

    @Override // X.InterfaceC707270Rhy
    public final int getPriority() {
        return C707490RiK.LIZ();
    }

    public C709040Rkp(EditInsertPropConfig editInsertPropConfig, C707310Ri2 infiniSlideDataManager) {
        Intrinsics.checkNotNullParameter(infiniSlideDataManager, "infiniSlideDataManager");
        this.LIZ = editInsertPropConfig;
        this.LIZIZ = infiniSlideDataManager;
    }

    @Override // X.InterfaceC707270Rhy
    public final C707430RiE LIZ(SlideDataProcessSession session, C707230Rhu chain) {
        String effectId;
        CKGenericTemplateModel genericTemplateModel;
        Function0<SlipEffect> function0;
        SlipEffect slipEffectInvoke;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        SlipEffect.SlipHotEffect slipHotEffect = this.LIZIZ.LJIIIZ;
        if (slipHotEffect != null) {
            Effect effectLIZ = C2306291F9c.LIZ(slipHotEffect);
            ArrayList arrayList = new ArrayList();
            EditInsertPropConfig editInsertPropConfig = this.LIZ;
            if (editInsertPropConfig != null) {
                if (editInsertPropConfig.getPropId().length() > 0) {
                    arrayList.add(editInsertPropConfig.getPropId());
                }
                List<String> inheritPropList = editInsertPropConfig.getInheritPropList();
                if (inheritPropList != null && !inheritPropList.isEmpty()) {
                    List<String> inheritPropList2 = editInsertPropConfig.getInheritPropList();
                    Intrinsics.checkNotNull(inheritPropList2);
                    arrayList.addAll(inheritPropList2);
                }
            }
            C2301161EvX c2301161EvX = session.LIZ.LIZLLL;
            if (c2301161EvX != null && (function0 = c2301161EvX.LJFF) != null && (slipEffectInvoke = function0.invoke()) != null && GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(slipEffectInvoke)).length() > 0) {
                arrayList.add(GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(slipEffectInvoke)));
            }
            if (GenericTemplateExtKt.isGenericTemplate(effectLIZ)) {
                GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effectLIZ);
                if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                    effectId = "";
                }
            } else {
                effectId = effectLIZ.getEffectId();
            }
            if (!arrayList.contains(effectId)) {
                session.LJII.add(slipHotEffect);
            }
        }
        return chain.LIZ(session);
    }
}

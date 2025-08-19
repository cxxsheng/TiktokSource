package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ri2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707310Ri2 extends C708980Rkj {
    public final C2301191Eva LJIILIIL;
    public final IActionConfig LJIILJJIL;
    public List<SlipEffect> LJIILL;
    public SlipEffect LJIILLIIL;
    public SlipEffect LJIIZILJ;
    public CommonUiState LJIJ;

    @Override // X.C708980Rkj
    public final C2301191Eva LIZJ() {
        return this.LJIILIIL;
    }

    public final boolean LJII() {
        if (this.LJIILLIIL != null) {
            return true;
        }
        List<SlipEffect> list = this.LJIILL;
        if ((list != null && !list.isEmpty()) || this.LJIIZILJ != null) {
            return true;
        }
        return false;
    }

    @Override // X.C708980Rkj
    public final void LIZLLL(C431710Gpa effectModel) {
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0RWK c0rwkLJIIJ;
        String template_id;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(effectModel, "effectModel");
        final Effect effect = effectModel.LIZ;
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
            InterfaceC700130RRo interfaceC700130RRo = this.LJIIJ;
            if (interfaceC700130RRo != null && interfaceC700130RRo.isGenericTemplateReady(genericTemplate2)) {
                this.LJI.add(effect);
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GenericTemplate, preload is Successes: ");
                if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                    template_id = genericTemplateModel.getTemplate_id();
                } else {
                    template_id = null;
                }
                sb.append(template_id);
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
                return;
            }
            InterfaceC700130RRo interfaceC700130RRo2 = this.LJIIJ;
            if (interfaceC700130RRo2 == null) {
                return;
            }
            interfaceC700130RRo2.LJJIL(genericTemplate2, new IFetchEffectListener() { // from class: X.0Ri3
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    String template_id2;
                    GenericTemplate genericTemplate3;
                    CKGenericTemplateModel genericTemplateModel2;
                    if (GenericTemplateExtKt.isGenericTemplate(effect2)) {
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GenericTemplate, preload onStart: ");
                        if (effect2 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) != null) {
                            template_id2 = genericTemplateModel2.getTemplate_id();
                        } else {
                            template_id2 = null;
                        }
                        sb2.append(template_id2);
                        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    if (GenericTemplateExtKt.isGenericTemplate(effect3)) {
                        this.LIZ.LJFF.remove(effect3);
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GenericTemplate, preload on Success ");
                        sb2.append(effect3);
                        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    String template_id2;
                    GenericTemplate genericTemplate3;
                    CKGenericTemplateModel genericTemplateModel2;
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (GenericTemplateExtKt.isGenericTemplate(effect2)) {
                        this.LIZ.LJFF.remove(effect2);
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GenericTemplate, preload onFail: ");
                        if (effect2 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) != null) {
                            template_id2 = genericTemplateModel2.getTemplate_id();
                        } else {
                            template_id2 = null;
                        }
                        sb2.append(template_id2);
                        sb2.append(' ');
                        sb2.append(e.getMsg());
                        interfaceC699930RQuLJFF2.e(StringBuilderCache.release(sb2));
                    }
                }
            });
            return;
        }
        InterfaceC700130RRo interfaceC700130RRo3 = this.LJIIJ;
        if (interfaceC700130RRo3 != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo3.LJJIJIIJIL()) != null && (c0rwkLJIIJ = iStickerRepositoryLJJIJIIJIL.LJIIJ()) != null && c0rwkLJIIJ.LIZIZ(effect, true)) {
            this.LJI.add(effect);
            return;
        }
        InterfaceC700130RRo interfaceC700130RRo4 = this.LJIIJ;
        if (interfaceC700130RRo4 == null) {
            return;
        }
        interfaceC700130RRo4.fetchEffect(effect, new IFetchEffectListener() { // from class: X.0Ri1
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                String name;
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Effect, preload onStart: ");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                String name;
                Effect effect3 = effect2;
                C707310Ri2 c707310Ri2 = this.LIZ;
                if (c707310Ri2.LJIILIIL.LIZ.LJIIJJI) {
                    ThreadExtensionKt.LIZIZ(new ALambdaS541S0200000_16(c707310Ri2, effect, 104));
                }
                this.LIZ.LJIILJJIL.onEffectDownloadFinish(effect);
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Effect, preload on Success ");
                if (effect3 != null) {
                    name = effect3.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                String name;
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Effect, preload onFail: ");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                sb2.append("  ");
                sb2.append(e.getMsg());
                interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C707310Ri2(C2301191Eva slideConfig, IActionConfig actionConfig) {
        super(slideConfig, actionConfig);
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        this.LJIILIIL = slideConfig;
        this.LJIILJJIL = actionConfig;
        this.LJIILL = new ArrayList();
        this.LJIJ = CommonUiState.NONE;
    }
}

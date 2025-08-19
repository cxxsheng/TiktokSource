package X;

import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolsUtilKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.template.TemplateExtensionKt;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1F9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306301F9d extends EditSlideScene {
    public final IActionConfig H1;
    public final C0RVP L1;
    public final Lazy P1;
    public View T1;
    public boolean V1;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene, com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final int LLJLLL() {
        return R.layout.__res_0x7f0d271c;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene
    public final void showOrHidePreprocessFailedView(boolean z) {
        super.showOrHidePreprocessFailedView(z);
        if (z) {
            LLLLLLZZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene, com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLILZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LLLILZ(view);
        this.T1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dv0);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0GLR
    public final void setCurrentChooseEffect(SlipEffect slipEffect) {
        String effectId;
        String effectId2;
        Effect effectLIZ;
        Effect effectLIZ2;
        super.setCurrentChooseEffect(slipEffect);
        if (this.V1) {
            Set<String> downloadTaskStateCache = getDownloadTaskStateCache();
            if (slipEffect != null && (effectLIZ2 = C2306291F9c.LIZ(slipEffect)) != null) {
                effectId = effectLIZ2.getEffectId();
            } else {
                effectId = null;
            }
            if (CollectionsKt___CollectionsKt.contains(downloadTaskStateCache, effectId)) {
                this.V1 = false;
                if (slipEffect == null || (effectLIZ = C2306291F9c.LIZ(slipEffect)) == null || (effectId2 = effectLIZ.getEffectId()) == null) {
                    effectId2 = "";
                }
                removeDownloadTaskStateCache(effectId2);
            }
        }
        LLLLLLZZ(true);
    }

    public final void LLLLLLZZ(boolean z) {
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate;
        SlipEffect slipEffect = this.p;
        if (slipEffect instanceof SlipEffect.SlipHotEffect) {
            Effect effect = ((SlipEffect.SlipHotEffect) slipEffect).LIZ;
            if ((effect instanceof GenericTemplate) && (genericTemplate = (GenericTemplate) effect) != null) {
                genericTemplateModel = genericTemplate.getGenericTemplateModel();
            } else {
                genericTemplateModel = null;
            }
            Lazy lazy = TemplateExtensionKt.LIZ;
            String strLJIIIZ = ExtensionKt.LJIIIZ(genericTemplateModel);
            if (strLJIIIZ != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIIIZ, (CharSequence) "AI_AVATAR", false, 2, (Object) null)) {
                ToolsUtilKt.LJI("OneClickFilmSlideScene shield edit");
            } else if (((Boolean) this.P1.getValue()).booleanValue() && z) {
                View view = this.T1;
                if (view == null) {
                    return;
                }
                view.setVisibility(0);
                return;
            }
        }
        View view2 = this.T1;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene, com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0RVP
    public final void onSuccess(Effect effect, Bundle bundle) {
        super.onSuccess(effect, bundle);
        LLLLLLZZ(true);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene, com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void showOrHideProgressView(boolean z, boolean z2) {
        super.showOrHideProgressView(z, z2);
        LLLLLLZZ(!z);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.EditSlideScene, com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene
    public final void LLLILZJ(int i, SlipEffect data) {
        View view;
        String modelId;
        Effect effectLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LLLILZJ(i, data);
        if ((data instanceof SlipEffect.SlipHotEffect) && ((Boolean) this.P1.getValue()).booleanValue() && (view = this.T1) != null && view.getVisibility() == 0) {
            String modelId2 = GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(data));
            SlipEffect slipEffect = this.p;
            if (slipEffect != null && (effectLIZ = C2306291F9c.LIZ(slipEffect)) != null) {
                modelId = GenericEffectPanelModelKt.getModelId(effectLIZ);
            } else {
                modelId = null;
            }
            if (Intrinsics.areEqual(modelId2, modelId)) {
                this.H1.n(i, data);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.refactor.BaseSlideScene, X.C0RVP
    public final void onProgress(Effect effect, int i, Bundle bundle) {
        super.onProgress(effect, i, bundle);
        LLLLLLZZ(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2306301F9d(C0UCO actionConfig, C2301191Eva slideConfig, C772690UCq stickerDownloadDelegate) {
        super(actionConfig, slideConfig, stickerDownloadDelegate);
        Intrinsics.checkNotNullParameter(actionConfig, "actionConfig");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(stickerDownloadDelegate, "stickerDownloadDelegate");
        this.H1 = actionConfig;
        this.L1 = stickerDownloadDelegate;
        this.P1 = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(819));
        this.V1 = true;
    }
}

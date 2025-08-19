package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.TemplateEditPanelEnterFrom;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.OneClickFilmSlideComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCO implements IActionConfig {
    public final /* synthetic */ OneClickFilmSlideComponent a;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJIII(String str) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final C2301291Evk LJJLJLI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLLILLLL(float f, float f2) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLILZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJILJILJ(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLJJIII() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLJLLIL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLLII(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZJ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLJL(SlipEffect slipEffect) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLIL() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void d(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void l(Effect effect) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void s(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void startMonitorFps(String str) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJ() {
        this.a.F0().LJJ();
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void cancelEffect() {
        this.a.bi1(C0UAZ.LIZ, 0, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJI() {
        OneClickFilmSlideComponent oneClickFilmSlideComponent = this.a;
        InterfaceC740850Sv2 interfaceC740850Sv2 = (InterfaceC740850Sv2) oneClickFilmSlideComponent.j.getValue(oneClickFilmSlideComponent, OneClickFilmSlideComponent.x2[6]);
        if (interfaceC740850Sv2 != null) {
            interfaceC740850Sv2.c9("click_more");
        }
    }

    public C0UCO(OneClickFilmSlideComponent oneClickFilmSlideComponent) {
        this.a = oneClickFilmSlideComponent;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLIIL(String clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        this.a.bC("cancel", true, true);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJJJJ(int i, SlipEffect slipEffect) {
        IActionConfig.DefaultImpls.onSlotMaskViewClick(this, i, slipEffect);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLIZLLLIL(Long l, String str) {
        IActionConfig.DefaultImpls.mobApplyStepTime(this, str, l);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void n(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a.bL(i, data, null, TemplateEditPanelEnterFrom.ONE_CLICK_FILM_SLIDE);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLIILIL(int i, SlipEffect slipEffect) {
        CKGenericTemplateModel genericTemplateModel;
        String template_id;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        String str = "";
        if ((slipEffect instanceof C772600UCh) && ((LinkedHashMap) this.a.K).get("beatMusic") == null) {
            this.a.K.put("beatMusic", Boolean.TRUE);
            C0UCX c0ucxHZ0 = this.a.hZ0();
            String str2 = ((C772600UCh) slipEffect).LIZ;
            String shootWay = this.a.getCreationData().getEditReportModel().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            c0ucxHZ0.LJIIL(str2, shootWay);
        }
        if (!(slipEffect instanceof C0QNC)) {
            return;
        }
        GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipEffect));
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null && (template_id = genericTemplateModel.getTemplate_id()) != null) {
            str = template_id;
        }
        if (((LinkedHashMap) this.a.K).get(str) != null) {
            return;
        }
        this.a.K.put(str, Boolean.TRUE);
        this.a.hZ0().LJI(C0UCR.LIZ(slipEffect), i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJI(List<? extends Effect> list, List<String> list2, List<Integer> list3) {
        IActionConfig.DefaultImpls.mobPropSkip(this, list, list2, list3);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLFFF(SlipBottomStatus slipBottomStatus, String str, boolean z) {
        IActionConfig.DefaultImpls.LIZLLL(slipBottomStatus, str);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a(String str, int i, Effect effect) {
        IActionConfig.DefaultImpls.LIZIZ(effect, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean LLZLL(SlipEffect slipEffect, Effect effect, C0RVP c0rvp, ApplyEffectConfig config) {
        int position;
        List<InterfaceC1373650lk0> list;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        Intrinsics.checkNotNullParameter(config, "config");
        OneClickFilmSlideComponent oneClickFilmSlideComponent = this.a;
        if (!oneClickFilmSlideComponent.H0) {
            oneClickFilmSlideComponent.H0 = config.LJI;
        }
        C772670UCo c772670UCo = (C772670UCo) oneClickFilmSlideComponent.F0().getDataSource().getValue();
        if (c772670UCo != null && (list = c772670UCo.LIZ) != null && list.contains(C772700UCr.LIZ)) {
            position = config.getPosition();
        } else {
            position = config.getPosition() - 1;
        }
        this.a.bi1(slipEffect, position, null);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLZI(boolean z, View view, float f, int i, int i2) {
        IActionConfig.DefaultImpls.showBubbleView(this, z, view, f, i, i2);
    }
}

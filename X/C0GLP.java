package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipAIResultType;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLP, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLP implements IActionConfig {
    public final /* synthetic */ C0GLO a;

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJI() {
    }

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
    public final void a(String tab, int i, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void a0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void cancelEffect() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void d(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final boolean h0(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void l(Effect effect) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void onEffectDownloadFinish(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void s(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void startMonitorFps(String str) {
    }

    public C0GLP(C0GLO c0glo) {
        this.a = c0glo;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLILZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJLIIL(String clickMethod) {
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        this.a.Cc(-1, "", false, false);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLIZLLLIL(Long l, String str) {
        IActionConfig.DefaultImpls.mobApplyStepTime(this, str, l);
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void n(int i, SlipEffect data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LJJJJJ(int i, SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0GLO c0glo = this.a;
        if (jCurrentTimeMillis - c0glo.y <= 500) {
            return;
        }
        c0glo.y = jCurrentTimeMillis;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLIILIL(int i, SlipEffect slipEffect) {
        boolean z;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        if ((slipEffect instanceof SlipEffect.SlipAIResult) && !this.a.w.contains(Integer.valueOf(i)) && !this.a.s.isEmpty()) {
            int i2 = i - 1;
            boolean z2 = true;
            if (this.a.s.get(i2).getType() == SlipAIResultType.PLUS) {
                z = true;
            } else {
                z = false;
            }
            if (this.a.s.get(i2).getType() != SlipAIResultType.ORIGINAL) {
                z2 = false;
            }
            if (!z && !z2) {
                this.a.w.add(Integer.valueOf(i));
                InfiniAIStickerMobExtKt.LIZLLL(this.a.getCreationData(), i, false, ((SlipEffect.SlipAIResult) slipEffect).getEffect().getEffect_id());
            }
        }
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
    public final boolean LLZLL(SlipEffect slipEffect, Effect effect, C0RVP c0rvp, ApplyEffectConfig config) {
        int position;
        boolean z;
        int iIntValue;
        String effect_id;
        Effect effect2;
        Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!(slipEffect instanceof SlipEffect.SlipAIResult) || (position = config.getPosition() - 1) < 0) {
            return true;
        }
        if (this.a.s.get(position).getType() == SlipAIResultType.PLUS) {
            z = true;
            this.a.getClass();
            if (!AigcUgcFusionMainConfig.LIZ()) {
                C0GLO c0glo = this.a;
                c0glo.t0().uN0((InterfaceC741680SwN) c0glo.g.getValue(), "ai_creation");
                C2249161Ctr c2249161CtrLJI = C2268221DjV.LIZ().LJI();
                Activity activityLJ = C2274291DtI.LJ(c0glo);
                Bundle bundle = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle, "enter_from", "video_edit_page_tray");
                FragmentBundleDataDelegateKt.put(bundle, "force_dark", Boolean.TRUE);
                FragmentBundleDataDelegateKt.put(bundle, "aigc_create_way", "video_edit_page_tray");
                FragmentBundleDataDelegateKt.put(bundle, "shoot_way", c0glo.getCreationData().getEditReportModel().getShootWay());
                FragmentBundleDataDelegateKt.put(bundle, "shoot_enter_from", c0glo.getCreationData().getEditReportModel().getShootEnterFrom());
                Boolean bool = Boolean.FALSE;
                FragmentBundleDataDelegateKt.put(bundle, "filter_multiple_styles", bool);
                FragmentBundleDataDelegateKt.put(bundle, "filter_new_pipelines", bool);
                c2249161CtrLJI.LIZ(activityLJ, bundle);
            }
            return true;
        }
        z = false;
        C0GLO c0glo2 = this.a;
        if (!c0glo2.r) {
            c0glo2.k.LJI(new Pair<>(Integer.valueOf(config.getPosition() - 1), Boolean.TRUE));
            this.a.p = position;
        } else {
            c0glo2.r = false;
            c0glo2.p = position;
        }
        if (!z) {
            CreationData creationData = this.a.getCreationData();
            int position2 = config.getPosition();
            Integer num = this.a.f1567t.get(Integer.valueOf(position));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            InfiniAIStickerMobExtKt.LIZIZ(creationData, position2, iIntValue, ((SlipEffect.SlipAIResult) slipEffect).getEffect().getEffect_id(), false);
            CreationData creationData2 = this.a.getCreationData();
            int position3 = config.getPosition();
            SlipEffect.SlipAIResult slipAIResult = (SlipEffect.SlipAIResult) CollectionsKt___CollectionsKt.getOrNull(this.a.s, position);
            if (slipAIResult != null && (effect2 = slipAIResult.getEffect()) != null) {
                effect_id = effect2.getEffect_id();
            } else {
                effect_id = null;
            }
            InfiniAIStickerMobExtKt.LJ(creationData2, effect_id, position3, false, true);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sticker.slideslip.config.IActionConfig
    public final void LLLLZI(boolean z, View view, float f, int i, int i2) {
        IActionConfig.DefaultImpls.showBubbleView(this, z, view, f, i, i2);
    }
}

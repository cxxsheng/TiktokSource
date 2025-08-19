package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectHideModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectPinModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.model.MatchDonateResult;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389011IXg implements ToolsDetailService {
    public static final C2389011IXg LIZIZ = new C2389011IXg();
    public final /* synthetic */ ToolsDetailService LIZ;

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LIZIZ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.LIZ.LIZIZ(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1336340klp LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJ(String effectId, String awemeId, boolean z, InterfaceC414700G7t callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJ(effectId, awemeId, z, callback);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJFF(String str) {
        return this.LIZ.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJI(Bundle bundle) {
        return this.LIZ.LJI(bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final Object LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIIJ(InterfaceC21598119Xs interfaceC21598119Xs) {
        return this.LIZ.LJIIJ(interfaceC21598119Xs);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1326460kVt LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIIL(InterfaceC21598119Xs interfaceC21598119Xs) {
        return this.LIZ.LJIIL(interfaceC21598119Xs);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final Object LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIILJJIL(Context context, String str) {
        return this.LIZ.LJIILJJIL(context, str);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJIILL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.LIZ.LJIILL(bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final Dialog LJIILLIIL(AbsActivity activity, String str, MatchDonateResult matchDonateResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIILLIIL(activity, str, matchDonateResult);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final BaseFeedsAnchor LJIIZILJ(ViewGroup parent, Activity activity, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIZILJ(parent, activity, str);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIJ(Aweme aweme, String str) {
        return this.LIZ.LJIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final View LJIJI(View view) {
        return this.LIZ.LJIJI(view);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJIJJLI(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.LIZ.LJIJJLI(bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJIL(InterfaceC21598119Xs interfaceC21598119Xs, int i) {
        this.LIZ.LJIL(interfaceC21598119Xs, i);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final BaseFeedsAnchor LJJ(ViewGroup parent, Activity activity, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJJ(parent, activity, str);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return this.LIZ.LJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJJIFFI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return this.LIZ.LJJIFFI(user);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final List<String> LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJJIII(String effectId, boolean z, LPPEffectPinModule callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJJIII(effectId, z, callback);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJJIIJ(String effectId, boolean z, LPPEffectHideModule callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJJIIJ(effectId, z, callback);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJJIIJZLJL(C0LMC panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        return this.LIZ.LJJIIJZLJL(panel);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJJIIZ(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJJIIZ(feedParam, bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJJIIZI(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJJIIZI(feedParam, bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void setListModelForMemoryStation(AbstractC1023460cdB<?, ?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ.setListModelForMemoryStation(model);
    }

    public C2389011IXg() {
        ToolsDetailService toolsDetailServiceLJJIJIIJI = ToolsDetailServiceImpl.LJJIJIIJI();
        Intrinsics.checkNotNull(toolsDetailServiceLJJIJIIJI);
        this.LIZ = toolsDetailServiceLJJIJIIJI;
    }
}

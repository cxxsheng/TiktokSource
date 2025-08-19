package X;

import Y.ACListenerS46S0100000_9;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.AICreationGifCover;
import com.ss.android.ugc.aweme.rv.IPageItemViewHolder;
import com.ss.android.ugc.aweme.rv.IRVFetcher;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.gamora.recorder.aicreation.AICategory;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423540GcP implements IPageItemViewHolder {
    public final AICategory LIZ;
    public final IRVFetcher<AICategory, C0GWP> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final RecyclerView LJFF;
    public final C423560GcR LJI;
    public final DmtStatusView LJII;
    public final C1223780hqH LJIIIIZZ;
    public final List<Integer> LJIIIZ;
    public final List<Integer> LJIIJ;
    public final C423550GcQ LJIIJJI;

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final RecyclerView getRecyclerView() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void triggerMob() {
        this.LJIIIIZZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void clearShownCards() {
        ((ArrayList) this.LJIIIZ).clear();
        ((ArrayList) this.LJIIJ).clear();
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void tryStartCoverAnimation() {
        int childCount = this.LJFF.getChildCount();
        for (int i = 0; i < childCount; i++) {
            Object childViewHolder = this.LJFF.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJFF, i));
            if (childViewHolder instanceof InterfaceC423780Gcn) {
                this.LJI.LLLLLL(((InterfaceC423780Gcn) childViewHolder).getCoverView());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void tryStopCoverAnimation() {
        int childCount = this.LJFF.getChildCount();
        for (int i = 0; i < childCount; i++) {
            Object childViewHolder = this.LJFF.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJFF, i));
            if (childViewHolder instanceof InterfaceC423780Gcn) {
                C423560GcR c423560GcR = this.LJI;
                SmartImageView coverView = ((InterfaceC423780Gcn) childViewHolder).getCoverView();
                c423560GcR.getClass();
                Intrinsics.checkNotNullParameter(coverView, "coverView");
                if (AICreationGifCover.LIZ()) {
                    coverView.setUserVisibleHint(false);
                    coverView.stopAnimation();
                }
            }
        }
    }

    public final void LIZ(boolean z) {
        if (z) {
            this.LJFF.setVisibility(8);
            this.LJII.reset(false);
            this.LJII.showError(true);
        } else {
            this.LJFF.setVisibility(0);
            this.LJII.reset(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IPageItemViewHolder
    public final void onScreenWidthChanged(int i) {
        C423560GcR c423560GcR = this.LJI;
        Context context = this.LJFF.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c423560GcR.getClass();
        int iLIZ = (i - ((int) C04AB.LIZ(context, 8.0f))) / 2;
        c423560GcR.n = iLIZ;
        c423560GcR.o = (int) (((iLIZ / 3.0f) * 4.0f) + C04AB.LIZ(context, 44.0f));
        c423560GcR.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0GcQ] */
    public C423540GcP(View pagerView, AICategory category, InterfaceC420160GSt aiCreationActionListener, IRVFetcher<? super AICategory, C0GWP> fetcher, String str, String str2, String str3, String enterFrom, Integer num) {
        AbstractC423750Gck abstractC423750Gck;
        Intrinsics.checkNotNullParameter(pagerView, "pagerView");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(aiCreationActionListener, "aiCreationActionListener");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = category;
        this.LIZIZ = fetcher;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.wl9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = recyclerView;
        Context context = pagerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C423560GcR c423560GcR = new C423560GcR(context, category, aiCreationActionListener, str2, enterFrom, str, num, str3);
        this.LJI = c423560GcR;
        this.LJII = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.uje);
        this.LJIIIIZZ = new C1223780hqH();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new InterfaceC1223800hqJ() { // from class: X.0GcQ
            @Override // X.InterfaceC1223800hqJ
            public final void LIZIZ(int i) {
                ((ArrayList) this.LIZ.LJIIIZ).remove(Integer.valueOf(i));
                ((ArrayList) this.LIZ.LJIIJ).remove(Integer.valueOf(i));
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZ(int i, boolean z) {
                C423680Gcd c423680GcdLLLLLIL;
                if (!((ArrayList) this.LIZ.LJIIIZ).contains(Integer.valueOf(i)) && z && (c423680GcdLLLLLIL = this.LIZ.LJI.LLLLLIL(i)) != null && !C423690Gce.LIZ(c423680GcdLLLLLIL)) {
                    C423540GcP c423540GcP = this.LIZ;
                    String str4 = c423540GcP.LIZJ;
                    String str5 = c423540GcP.LIZLLL;
                    String str6 = c423540GcP.LJ;
                    String mobName = c423540GcP.LIZ.getMobName();
                    long used_count = c423680GcdLLLLLIL.LIZ.getUsed_count();
                    int i2 = i + 1;
                    String effect_id = c423680GcdLLLLLIL.LIZ.getEffect_id();
                    String effect_source_id = c423680GcdLLLLLIL.LIZ.getEffect_source_id();
                    if (effect_source_id == null) {
                        effect_source_id = c423680GcdLLLLLIL.LIZ.getEffect_id();
                    }
                    AIGCMobUtils.LJJLJ(str4, str5, str6, mobName, effect_id, used_count, i2, effect_source_id, C418540GMn.LJIIJ(c423680GcdLLLLLIL.LIZ), "aigc_create_page", null, C418540GMn.LJIJJLI(c423680GcdLLLLLIL.LIZ), null, null);
                    ((ArrayList) this.LIZ.LJIIIZ).add(Integer.valueOf(i));
                }
            }

            @Override // X.InterfaceC1223800hqJ
            public final void LIZJ(int i, boolean z) {
                C423680Gcd c423680GcdLLLLLIL;
                if (((ArrayList) this.LIZ.LJIIJ).contains(Integer.valueOf(i)) || !z || (c423680GcdLLLLLIL = this.LIZ.LJI.LLLLLIL(i)) == null) {
                    return;
                }
                if (C423690Gce.LIZ(c423680GcdLLLLLIL)) {
                    CreativeMonitorExperiment.LJII("aigc_activity_card_show", AFLambdaS362S0000000_9.get$arr$(602));
                } else {
                    C423540GcP c423540GcP = this.LIZ;
                    final String str4 = c423540GcP.LIZJ;
                    final String str5 = c423540GcP.LIZLLL;
                    final String str6 = c423540GcP.LJ;
                    final String mobName = c423540GcP.LIZ.getMobName();
                    final long used_count = c423680GcdLLLLLIL.LIZ.getUsed_count();
                    final int i2 = i + 1;
                    final String effect_id = c423680GcdLLLLLIL.LIZ.getEffect_id();
                    final String effect_source_id = c423680GcdLLLLLIL.LIZ.getEffect_source_id();
                    if (effect_source_id == null) {
                        effect_source_id = c423680GcdLLLLLIL.LIZ.getEffect_id();
                    }
                    CreativeMonitorExperiment.LJII("show_aigc_effect_shoot_button", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils$mobShowAIGCEffectShootButton$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("shoot_enter_from", str4);
                            creativeMobEvent.appendParam("shoot_way", str5);
                            creativeMobEvent.appendParam("creation_id", str6);
                            creativeMobEvent.appendParam("tab_name", mobName);
                            creativeMobEvent.appendParam("used_cnt", used_count);
                            creativeMobEvent.appendParam("impr_position", i2);
                            creativeMobEvent.appendParam("prop_id", effect_id);
                            creativeMobEvent.appendParam("original_prop_id", effect_source_id);
                            return Unit.INSTANCE;
                        }
                    });
                }
                ((ArrayList) this.LIZ.LJIIJ).add(Integer.valueOf(i));
            }
        };
        c423560GcR.u = new ALambdaS840S0100000_9(this, 528);
        c423560GcR.v = new ALambdaS893S0100000_9(this, 1095);
        c423560GcR.w = new ALambdaS893S0100000_9(this, 1096);
        recyclerView.setAdapter(c423560GcR);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        if ((!c423560GcR.LLLLL().isEmpty()) && (c423560GcR.LLLLL().get(0) instanceof C423670Gcc)) {
            abstractC423750Gck = c423560GcR.LLLLL().get(0);
        } else {
            abstractC423750Gck = null;
        }
        List<AbstractC423750Gck> listLLLLL = c423560GcR.LLLLL();
        if (listLLLLL instanceof ArrayList) {
            ((ArrayList) listLLLLL).clear();
        } else if (listLLLLL instanceof CopyOnWriteArrayList) {
            ((CopyOnWriteArrayList) listLLLLL).clear();
        }
        AbstractC423750Gck abstractC423750Gck2 = abstractC423750Gck;
        if (abstractC423750Gck2 != null) {
            C423560GcR.LLLLIL(c423560GcR.LLLLL(), abstractC423750Gck2);
        }
        int i = c423560GcR.c;
        for (int i2 = 0; i2 < i; i2++) {
            C423560GcR.LLLLIL(c423560GcR.LLLLL(), C423770Gcm.LIZ);
        }
        c423560GcR.notifyDataSetChanged();
        this.LJIIIIZZ.LIZJ(this.LJFF, this.LJIIJJI);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this.LJII.getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS46S0100000_9(this, 58));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = this.LJII;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        LIZ(false);
        this.LIZIZ.LIZ(this.LIZ, this.LJI, false, null, null);
    }
}

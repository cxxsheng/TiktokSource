package com.bytedance.android.livesdk.interactivity.comment.newinput.provider;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C1472090oIm;
import X.C1583600rCd;
import X.C1621630sBy;
import X.C1674706aM;
import X.InterfaceC1582650rB6;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1584420rDx;
import X.InterfaceC1702406ep;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS21S0100000_32;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.ResCacheOpt;
import com.bytedance.android.livesdk.interactivity.api.base.utils.InteractivityOpt;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatShowMode;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.presenter.FrequentChatPresenter;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.util.FrequentChatABHelper;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class FrequentCommentSectionProvider implements InterfaceC1582650rB6<FrequentChatController, Object> {
    public final InputSectionType LIZ = InputSectionType.FREQUENT_CHAT;
    public AbstractC1582200rAN LIZIZ;
    public FrequentChatController LIZJ;
    public View LIZLLL;

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZJ;
    }

    public final class FrequentChatController extends AbstractC1581920r9v implements InterfaceC1584420rDx {
        public final RecyclerView c;
        public final TextView d;
        public final View e;
        public final View f;
        public final View g;
        public final FrequentChatPresenter h;
        public final CardView i;
        public final View j;
        public final TextView k;
        public final TextView l;

        /* renamed from: m, reason: collision with root package name */
        public final TextView f6612m;
        public final /* synthetic */ FrequentCommentSectionProvider n;

        public final void LJIIIIZZ() {
            if (this.c.computeVerticalScrollOffset() > 0) {
                this.i.setCardElevation(20.0f);
                this.i.setCardBackgroundColor(InteractivityOpt.LIZIZ(R.color.white, AFLambdaS326S0000000_28.get$arr$(15)));
            } else {
                this.i.setCardElevation(0.0f);
                this.i.setCardBackgroundColor(InteractivityOpt.LIZIZ(R.color.__res_0x7f061d82, AFLambdaS326S0000000_28.get$arr$(16)));
            }
        }

        @Override // X.InterfaceC1584420rDx
        public final void b7() {
            this.d.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f113328, String.valueOf(this.h.LJJJJLI()), String.valueOf(this.h.j)));
            LJIIIIZZ();
        }

        @Override // X.InterfaceC1584420rDx
        public final void yN() {
            UtilityKotlinExtentionsKt.LJIJI(this.c);
            UtilityKotlinExtentionsKt.LJIJI(this.i);
            UtilityKotlinExtentionsKt.LJIJI(this.c);
            UtilityKotlinExtentionsKt.LJIL(this.f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS40S0100000_2(this, 746));
        }

        @Override // X.InterfaceC1584420rDx
        public final void I7() {
            int iLIZ;
            this.h.LJJJJZ(FrequentChatShowMode.READ);
            b7();
            UtilityKotlinExtentionsKt.LJIL(this.i);
            LayoutParamExtensionsKt.LJIIJ(this.c, -2);
            UtilityKotlinExtentionsKt.LJIL(this.c);
            UtilityKotlinExtentionsKt.LJIJI(this.f);
            UtilityKotlinExtentionsKt.LJIJI(this.f6612m);
            UtilityKotlinExtentionsKt.LJIL(this.k);
            UtilityKotlinExtentionsKt.LJIL(this.l);
            if (this.h.LJJJJLI() > 0) {
                UtilityKotlinExtentionsKt.LJIJI(this.e);
            } else {
                UtilityKotlinExtentionsKt.LJIL(this.e);
            }
            if (this.h.LJJJJLI() == 0) {
                iLIZ = ResCacheOpt.LIZ(R.color.__res_0x7f061d5c, AFLambdaS326S0000000_28.get$arr$(13));
            } else {
                iLIZ = ResCacheOpt.LIZ(R.color.__res_0x7f061d51, AFLambdaS326S0000000_28.get$arr$(14));
            }
            this.k.setTextColor(iLIZ);
            this.l.setTextColor(iLIZ);
            if (this.h.LJJJJLI() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, new ACListenerS40S0100000_2(this, 753));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS40S0100000_2(this, 754));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, null);
            }
        }

        public final void LJII(FrequentChatShowMode frequentChatShowMode) {
            if (frequentChatShowMode == FrequentChatShowMode.READ) {
                this.h.LJJJJZI();
                return;
            }
            if (frequentChatShowMode == FrequentChatShowMode.SORT) {
                LayoutParamExtensionsKt.LJIIJ(this.c, -1);
            }
            UtilityKotlinExtentionsKt.LJIJI(this.l);
            UtilityKotlinExtentionsKt.LJIJI(this.k);
            UtilityKotlinExtentionsKt.LJIL(this.f6612m);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f6612m, new ACListenerS40S0100000_2(this, 752));
            this.h.LJJJJZ(frequentChatShowMode);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FrequentChatController(FrequentCommentSectionProvider frequentCommentSectionProvider, View view, AbstractC1582200rAN panelBridge) {
            super(view, panelBridge);
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
            this.n = frequentCommentSectionProvider;
            this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jkq);
            this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jkt);
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jkp);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jkm);
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.jku);
            this.h = new FrequentChatPresenter();
            this.i = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jko);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jkn);
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.jkr);
            this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.jks);
            this.f6612m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.hgr);
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
        FrequentChatController frequentChatController = this.LIZJ;
        if (frequentChatController != null) {
            FrequentChatPresenter frequentChatPresenter = frequentChatController.h;
            int size = ((ArrayList) frequentChatPresenter.c).size();
            frequentChatPresenter.b.clear();
            ((ArrayList) frequentChatPresenter.c).clear();
            frequentChatPresenter.d.notifyItemRangeRemoved(0, size);
            UtilityKotlinExtentionsKt.LJIJI(frequentChatController.i);
            UtilityKotlinExtentionsKt.LJIJI(frequentChatController.c);
            UtilityKotlinExtentionsKt.LJIJI(frequentChatController.e);
            UtilityKotlinExtentionsKt.LJIJI(frequentChatController.f);
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        FrequentChatController frequentChatController = this.LIZJ;
        if (frequentChatController != null) {
            FrequentChatPresenter frequentChatPresenter = frequentChatController.h;
            int size = ((ArrayList) frequentChatPresenter.c).size();
            frequentChatPresenter.b.clear();
            ((ArrayList) frequentChatPresenter.c).clear();
            frequentChatPresenter.d.notifyItemRangeRemoved(0, size);
            FrequentChatPresenter frequentChatPresenter2 = frequentChatController.h;
            RecyclerView view = frequentChatController.c;
            frequentChatPresenter2.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            frequentChatPresenter2.e.attachToRecyclerView(null);
            view.setAdapter(null);
            frequentChatController.h.detachView();
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        View view = this.LIZLLL;
        if (view != null) {
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            int iLJJJIL = 0;
            if (abstractC1582200rAN != null && abstractC1582200rAN.LJJJIL() == 0) {
                iLJJJIL = InputPanelSectionContainer.f6609m;
            } else {
                AbstractC1582200rAN abstractC1582200rAN2 = this.LIZIZ;
                if (abstractC1582200rAN2 != null) {
                    iLJJJIL = abstractC1582200rAN2.LJJJIL();
                }
            }
            LayoutParamExtensionsKt.LJIIJ(view, iLJJJIL);
        }
        FrequentChatController frequentChatController = this.LIZJ;
        if (frequentChatController != null) {
            frequentChatController.h.LJJJJLL();
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        DataCenter dataCenterLJJIJLIJ;
        C1583600rCd value;
        InterfaceC1702406ep<C1583600rCd> interfaceC1702406epZu;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        Context contextLJJIJL = null;
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZIZ = panelBridge;
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d4260, (ViewGroup) null);
        this.LIZLLL = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        FrequentChatController frequentChatController = new FrequentChatController(this, viewInflate, panelBridge);
        frequentChatController.h.attachView(frequentChatController);
        FrequentChatPresenter frequentChatPresenter = frequentChatController.h;
        RecyclerView view = frequentChatController.c;
        frequentChatPresenter.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        frequentChatPresenter.e.attachToRecyclerView(view);
        view.setAdapter(frequentChatPresenter.d);
        AbstractC1582200rAN abstractC1582200rAN = frequentChatController.n.LIZIZ;
        if (abstractC1582200rAN != null) {
            dataCenterLJJIJLIJ = abstractC1582200rAN.LJJIJLIJ();
        } else {
            dataCenterLJJIJLIJ = null;
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenterLJJIJLIJ, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epZu = interfaceC1583400rCJLIZ.Zu()) != null) {
            value = interfaceC1702406epZu.getValue();
        } else {
            value = null;
        }
        String strLJJIII = FrequentChatABHelper.LIZ().introTitle;
        if (strLJJIII == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119796);
        }
        String text = FrequentChatABHelper.LIZ().anchorAndAdminIntroText;
        if (text == null) {
            text = C1621630sBy.LJJIIJ(R.string.__res_0x7f119795, C1621630sBy.LJJIII(R.string.__res_0x7f119794));
            Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
        }
        if (value != null) {
            String str = value.LIZ;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                strLJJIII = value.LIZ;
            }
            String str2 = value.LIZIZ;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                text = value.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(text, "text");
            }
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frequentChatController.e, R.id.title)).setText(strLJJIII);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frequentChatController.e, R.id.fw__res_0x7f0a2a5a)).setText(text);
        RecyclerView recyclerView = frequentChatController.c;
        AbstractC1582200rAN abstractC1582200rAN2 = frequentChatController.n.LIZIZ;
        if (abstractC1582200rAN2 != null) {
            contextLJJIJL = abstractC1582200rAN2.LJJIJL();
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(contextLJJIJL, 1, false));
        RecyclerView.ItemAnimator itemAnimator = frequentChatController.c.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setMoveDuration(100L);
            itemAnimator.setAddDuration(0L);
            itemAnimator.setChangeDuration(0L);
            itemAnimator.setRemoveDuration(0L);
        }
        frequentChatController.c.addItemDecoration(new C1472090oIm(1, C1621630sBy.LIZJ(12.0f), true));
        frequentChatController.c.addOnScrollListener(new ASListenerS21S0100000_32(frequentChatController, 1));
        this.LIZJ = frequentChatController;
        return viewInflate;
    }
}

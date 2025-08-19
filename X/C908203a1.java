package X;

import android.view.View;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C908203a1 extends AbstractC1025460cgP {
    public final InterfaceC972203kL b;
    public String c;
    public String d;
    public final C971803kH e;
    public final C971703kG f;
    public final C971903kI g;

    @Override // X.AbstractC1025460cgP
    public final void LIZJ() {
        if (BaseMainPageExperimentHelper.LIZ()) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.zM0(this.g, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.zM0(this.f, "root");
                return;
            }
            return;
        }
        C1BN0 mPFTabChangeAbility3 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility3 == null) {
            return;
        }
        mPFTabChangeAbility3.zM0(this.e, "root");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.03kH] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.03kG] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.03kI] */
    public C908203a1(InterfaceC972203kL storyFlowContext) {
        String strCurrentSelectTab;
        String str;
        super(storyFlowContext);
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        this.b = storyFlowContext;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentSelectTab = null;
        }
        this.c = strCurrentSelectTab;
        if (BaseMainPageExperimentHelper.LIZ()) {
            str = "homepage_home";
        } else {
            str = "homepage_familiar";
        }
        this.d = str;
        System.currentTimeMillis();
        this.e = new InterfaceC1234520i7b() { // from class: X.03kH
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                InterfaceC973003kT interfaceC973003kTLIZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                if (!Intrinsics.areEqual(tabId, this.a.d)) {
                    if (Intrinsics.areEqual(this.a.d, "homepage_familiar")) {
                        C908203a1 c908203a1 = this.a;
                        System.currentTimeMillis();
                        c908203a1.getClass();
                        C972003kJ.LIZJ.LIZ = System.currentTimeMillis();
                    } else if (Intrinsics.areEqual(tabId, "homepage_familiar") && C972003kJ.LIZJ.LIZ() && (interfaceC973003kTLIZ = this.a.b.LIZ()) != null) {
                        interfaceC973003kTLIZ.PN0();
                    }
                }
                this.a.d = tabId;
            }
        };
        this.f = new InterfaceC1234520i7b() { // from class: X.03kG
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                InterfaceC973003kT interfaceC973003kTLIZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                if (!Intrinsics.areEqual(tabId, this.a.d)) {
                    if (Intrinsics.areEqual(this.a.d, "homepage_home") && Intrinsics.areEqual(this.a.c, "homepage_familiar")) {
                        C908203a1 c908203a1 = this.a;
                        System.currentTimeMillis();
                        c908203a1.getClass();
                        C972003kJ.LIZJ.LIZ = System.currentTimeMillis();
                    } else if (Intrinsics.areEqual(tabId, "homepage_home") && Intrinsics.areEqual(this.a.c, "homepage_familiar") && C972003kJ.LIZJ.LIZ() && (interfaceC973003kTLIZ = this.a.b.LIZ()) != null) {
                        interfaceC973003kTLIZ.PN0();
                    }
                }
                this.a.d = tabId;
            }
        };
        this.g = new InterfaceC1234520i7b() { // from class: X.03kI
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                InterfaceC973003kT interfaceC973003kTLIZ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                if (!Intrinsics.areEqual(tabId, this.a.c)) {
                    if (Intrinsics.areEqual(this.a.c, "homepage_familiar")) {
                        C908203a1 c908203a1 = this.a;
                        System.currentTimeMillis();
                        c908203a1.getClass();
                        C972003kJ.LIZJ.LIZ = System.currentTimeMillis();
                    } else if (Intrinsics.areEqual(tabId, "homepage_familiar") && C972003kJ.LIZJ.LIZ() && (interfaceC973003kTLIZ = this.a.b.LIZ()) != null) {
                        interfaceC973003kTLIZ.PN0();
                    }
                }
                this.a.c = tabId;
            }
        };
    }

    @Override // X.AbstractC1025460cgP
    public final void LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (BaseMainPageExperimentHelper.LIZ()) {
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(this.g, "homepage_home");
            }
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.yV(this.f, "root");
                return;
            }
            return;
        }
        C1BN0 mPFTabChangeAbility3 = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility3 == null) {
            return;
        }
        mPFTabChangeAbility3.yV(this.e, "root");
    }
}

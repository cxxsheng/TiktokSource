package X;

import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.search.MixFlowParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1353760lDv extends C1351240l9r {
    public final boolean T;
    public final FeedParam U;
    public int V;
    public InterfaceC1351250l9s W;

    /* renamed from: X, reason: collision with root package name */
    public InterfaceC1351250l9s f3262X;

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/ui/SearchMultiTypeDetailPageFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchMultiTypeDetailPageFragment";
    }

    public abstract List<Aweme> kW(InterfaceC1351250l9s interfaceC1351250l9s);

    public abstract MixFlowParam lW();

    public abstract int mW();

    public void pW(int i, boolean z) {
    }

    public AbstractC1353760lDv() {
        boolean z;
        if (C562600LvD.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        this.T = z;
        this.U = new FeedParam();
        this.V = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void rW() {
        C1351770lAi c1351770lAi;
        int iIntValue;
        InterfaceC1351250l9s interfaceC1351250l9s = this.B;
        if ((interfaceC1351250l9s instanceof C1351770lAi) && (c1351770lAi = (C1351770lAi) interfaceC1351250l9s) != null) {
            Integer num = (Integer) ((QPlayVM) ViewModelProviders.of(this).get(QPlayVM.class)).y.getValue();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (c1351770lAi.LIZJ(iIntValue) && !c1351770lAi.LIZJ(iIntValue + 1)) {
                pW(iIntValue, true);
            } else {
                pW(iIntValue, false);
            }
        }
    }

    public void oW() {
        Object viewModel;
        C0LMC c0lmc;
        InterfaceC1969607gp interfaceC1969607gp;
        FeedParam param;
        this.q.setFrom("from_search_mix");
        this.q.setEventType("general_search");
        this.q.setPreviousPage(this.U.getEventType());
        C0LMC c0lmc2 = this.u;
        if (c0lmc2 != null && (param = c0lmc2.getParam()) != null) {
            param.setFrom("from_search_mix");
            param.setEventType("general_search");
            param.setPreviousPage(this.U.getEventType());
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0YWG.LIZ(contextRequireContext).Yk1("slide_type", "artificial_to_natural");
        C0LMC c0lmc3 = this.u;
        if (c0lmc3 != null && (interfaceC1969607gp = c0lmc3.mPlayerController) != null) {
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp;
            playerControllerV2.c = "general_search";
            C19891112lO c19891112lO = playerControllerV2.i;
            c19891112lO.getClass();
            c19891112lO.LIZ = "general_search";
        }
        InterfaceC1351250l9s interfaceC1351250l9s = this.f3262X;
        if (interfaceC1351250l9s != null && (viewModel = interfaceC1351250l9s.getViewModel()) != null && (c0lmc = this.u) != null) {
            c0lmc.setViewModel(viewModel);
        }
    }

    public void jW() {
        Object viewModel;
        C0LMC c0lmc;
        InterfaceC1969607gp interfaceC1969607gp;
        FeedParam param;
        this.q.setFrom(this.U.getFrom());
        this.q.setEventType(this.U.getEventType());
        this.q.setPreviousPage(this.U.getPreviousPage());
        C0LMC c0lmc2 = this.u;
        if (c0lmc2 != null && (param = c0lmc2.getParam()) != null) {
            param.setFrom(this.U.getFrom());
            param.setEventType(this.U.getEventType());
            param.setPreviousPage(this.U.getPreviousPage());
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0YWG.LIZ(contextRequireContext).Yk1("slide_type", "artificial_to_own");
        C0LMC c0lmc3 = this.u;
        if (c0lmc3 != null && (interfaceC1969607gp = c0lmc3.mPlayerController) != null) {
            String eventType = this.U.getEventType();
            PlayerControllerV2 playerControllerV2 = (PlayerControllerV2) interfaceC1969607gp;
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            playerControllerV2.c = eventType;
            C19891112lO c19891112lO = playerControllerV2.i;
            c19891112lO.getClass();
            c19891112lO.LIZ = eventType;
        }
        InterfaceC1351250l9s interfaceC1351250l9s = this.W;
        if (interfaceC1351250l9s != null && (viewModel = interfaceC1351250l9s.getViewModel()) != null && (c0lmc = this.u) != null) {
            c0lmc.setViewModel(viewModel);
        }
    }

    public InterfaceC1351250l9s hW(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        InterfaceC1351250l9s interfaceC1351250l9sZV = super.zV(abstractC1023460cdB);
        Intrinsics.checkNotNullExpressionValue(interfaceC1351250l9sZV, "createOperator(...)");
        return interfaceC1351250l9sZV;
    }

    public final boolean nW(int i) {
        if (!this.T) {
            return true;
        }
        InterfaceC1351250l9s interfaceC1351250l9s = this.B;
        Intrinsics.checkNotNull(interfaceC1351250l9s, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ui.SearchMultiTypeDetailOperator");
        return ((C1351770lAi) interfaceC1351250l9s).LIZJ(i);
    }

    @Override // X.C1351240l9r
    public final InterfaceC1351250l9s zV(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        AbstractC1023460cdB<?, ?> abstractC1023460cdB2 = C562600LvD.LIZJ;
        if (abstractC1023460cdB2 != null) {
            C562600LvD.LIZJ = null;
            InterfaceC1351250l9s interfaceC1351250l9sLLIL = C1IUN.LIZJ.LLIL(abstractC1023460cdB2);
            if (interfaceC1351250l9sLLIL != null) {
                this.f3262X = interfaceC1351250l9sLLIL;
                InterfaceC1351250l9s interfaceC1351250l9sHW = hW(abstractC1023460cdB);
                this.W = interfaceC1351250l9sHW;
                return new C1351770lAi(lW(), new MixFlowParam("general_search", "from_search_mix"), mW(), interfaceC1351250l9sHW, interfaceC1351250l9sLLIL, kW(interfaceC1351250l9sHW));
            }
        }
        return hW(abstractC1023460cdB);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FeedParam feedParam = this.q;
        this.U.setEventType(feedParam.getEventType());
        this.U.setPreviousPage(feedParam.getPreviousPage());
        this.U.setFrom(feedParam.getFrom());
        this.U.setHotEnterMethod(feedParam.getHotEnterMethod());
        super.onViewCreated(view, bundle);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0lDw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1353760lDv abstractC1353760lDv = this.a;
                if (abstractC1353760lDv.isAdded()) {
                    ((QPlayVM) ViewModelProviders.of(abstractC1353760lDv).get(QPlayVM.class)).y.observe(abstractC1353760lDv, new AObjectS166S0100000_29(abstractC1353760lDv, 114), true);
                }
            }
        });
    }
}

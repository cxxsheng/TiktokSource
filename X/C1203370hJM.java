package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.assistpanel.AssistantPanel;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.creationassistant.CreationAssistantPanel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiModuleShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import defpackage.a3;
import defpackage.d2;
import defpackage.e2;
import defpackage.q2;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203370hJM implements ActionStrategy {
    public final FragmentActivity LIZ;
    public CreationAssistantPanel LIZIZ;
    public final C1203190hJ4 LIZJ;

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
    public final ActionStrategy.ActionType getActionType() {
        return ActionStrategy.ActionType.CreationAssistant;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hJ4] */
    public C1203370hJM(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZJ = new C1FYU() { // from class: X.0hJ4
            public final C840410WrE LIZ = new C840410WrE(0);

            @Override // X.C1FYU
            public final void LIZJ() {
            }

            @Override // X.C1FYU
            public final void LIZLLL(float f) {
            }

            @Override // X.C1FYU
            public final int LJ() {
                return 0;
            }

            @Override // X.C1FYU
            public final C840410WrE getUiConfig() {
                return this.LIZ;
            }

            @Override // X.C1FYU
            public final View LIZIZ() {
                CreationAssistantPanel creationAssistantPanel = this.LIZIZ.LIZIZ;
                Intrinsics.checkNotNull(creationAssistantPanel);
                return creationAssistantPanel;
            }

            @Override // X.C1FYU
            public final void LIZ() {
                InputMode value;
                String enterFrom;
                C1202560hI3 c1202560hI3;
                EnterMobParams enterMobParams;
                Pair<Integer, a3> pairLLLLIL;
                List<C1203220hJ7> listLIZJ;
                SearchAIInputEditBar searchAIInputEditBar;
                MutableLiveData<Boolean> mutableLiveData;
                MutableLiveData<Boolean> mutableLiveData2;
                SearchAiViewModel viewModel;
                SearchAIInputEditBar searchAIInputEditBar2;
                NextLiveData<InputMode> nextLiveData;
                SearchAIInputEditBar searchAIInputEditBar3;
                C1203550hJe c1203550hJe;
                SearchAIInputEditBar searchAIInputEditBar4;
                SearchAIInputEditBar searchAIInputEditBar5;
                C1203550hJe c1203550hJe2;
                CreationAssistantPanel creationAssistantPanel = this.LIZIZ.LIZIZ;
                if (creationAssistantPanel != null) {
                    SearchAiViewModel viewModel2 = creationAssistantPanel.getViewModel();
                    if (viewModel2 != null && (searchAIInputEditBar5 = viewModel2.E) != null && (c1203550hJe2 = searchAIInputEditBar5.LJJIII) != null) {
                        c1203550hJe2.LJ(8);
                    }
                    SearchAiViewModel viewModel3 = creationAssistantPanel.getViewModel();
                    if (viewModel3 != null && (searchAIInputEditBar4 = viewModel3.E) != null) {
                        Integer numValueOf = Integer.valueOf((int) (UIUtils.getScreenHeight(creationAssistantPanel.b) * 0.08d));
                        if (numValueOf != null) {
                            searchAIInputEditBar4.LJIILL.setMaxHeight(numValueOf.intValue());
                        } else {
                            searchAIInputEditBar4.LJIILL.setMaxHeight(searchAIInputEditBar4.LJJJJ);
                        }
                    }
                    SearchAiViewModel viewModel4 = creationAssistantPanel.getViewModel();
                    if (viewModel4 != null && (searchAIInputEditBar3 = viewModel4.E) != null && (c1203550hJe = searchAIInputEditBar3.LJJIII) != null) {
                        c1203550hJe.LIZ();
                    }
                    SearchAiViewModel viewModel5 = creationAssistantPanel.getViewModel();
                    String str = null;
                    if (viewModel5 != null && (nextLiveData = viewModel5.r) != null) {
                        value = nextLiveData.getValue();
                    } else {
                        value = null;
                    }
                    if (value == InputMode.MANUAL && (viewModel = creationAssistantPanel.getViewModel()) != null && (searchAIInputEditBar2 = viewModel.E) != null) {
                        searchAIInputEditBar2.LJIILLIIL();
                    }
                    creationAssistantPanel.setVisibility(0);
                    SearchAiViewModel viewModel6 = creationAssistantPanel.getViewModel();
                    if (viewModel6 != null && (mutableLiveData2 = viewModel6.i) != null) {
                        mutableLiveData2.setValue(Boolean.TRUE);
                    }
                    SearchAiViewModel viewModel7 = creationAssistantPanel.getViewModel();
                    if (viewModel7 != null && (mutableLiveData = viewModel7.j) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                    C1263704qG c1263704qG = creationAssistantPanel.c;
                    if (c1263704qG != null && (pairLLLLIL = c1263704qG.LLLLIL()) != null) {
                        SearchAiViewModel viewModel8 = creationAssistantPanel.getViewModel();
                        if (viewModel8 != null) {
                            viewModel8.Q = pairLLLLIL.getSecond();
                        }
                        SearchAiViewModel viewModel9 = creationAssistantPanel.getViewModel();
                        if (viewModel9 != null && (searchAIInputEditBar = viewModel9.E) != null) {
                            searchAIInputEditBar.LJJII();
                        }
                        C1203200hJ5 c1203200hJ5 = creationAssistantPanel.d;
                        if (c1203200hJ5 != null) {
                            a3 second = pairLLLLIL.getSecond();
                            if (second != null) {
                                listLIZJ = second.LIZJ();
                            } else {
                                listLIZJ = null;
                            }
                            c1203200hJ5.LLLLIL(listLIZJ);
                        }
                    }
                    SearchAiModuleShowEvent searchAiModuleShowEvent = new SearchAiModuleShowEvent();
                    SearchAiViewModel viewModel10 = creationAssistantPanel.getViewModel();
                    if (viewModel10 != null && (c1202560hI3 = viewModel10.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                        enterFrom = enterMobParams.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    searchAiModuleShowEvent.LJJIJIIJI(enterFrom);
                    searchAiModuleShowEvent.LJLJL("help_me_write_panel");
                    if (creationAssistantPanel.getViewModel() != null) {
                        str = "ai_chat";
                    }
                    searchAiModuleShowEvent.LJLJLJ(str);
                    searchAiModuleShowEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c403345", creationAssistantPanel.getViewModel()));
                    searchAiModuleShowEvent.post();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
    public final void LIZ(d2 agent) {
        q2 q2VarLIZIZ;
        Intrinsics.checkNotNullParameter(agent, "agent");
        if (this.LIZIZ == null) {
            CreationAssistantPanel creationAssistantPanel = new CreationAssistantPanel(this.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(creationAssistantPanel, new FrameLayout.LayoutParams(-1, -1));
            this.LIZIZ = creationAssistantPanel;
            e2 e2VarLIZ = agent.LIZ();
            if (e2VarLIZ != null) {
                q2VarLIZIZ = e2VarLIZ.LIZIZ();
            } else {
                q2VarLIZIZ = null;
            }
            creationAssistantPanel.setData(q2VarLIZIZ);
        }
        AssistantPanel assistantPanel = (AssistantPanel) this.LIZ.findViewById(R.id.a5m);
        if (assistantPanel != null) {
            assistantPanel.LIZLLL(this.LIZJ);
        }
    }
}

package X;

import Y.AObserverS256S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.ShootExecutor;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import defpackage.d2;
import defpackage.e2;
import defpackage.q2;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202980hIj extends QFragmentPresenter implements InterfaceC1203140hIz {
    public C1203050hIq a;
    public final Set<ActionStrategy> b;

    @Override // X.InterfaceC1203140hIz
    public final C1201670hGc LJJZ() {
        C1202670hIE c1202670hIE = (C1202670hIE) getQContext().vmOfManager(C1202670hIE.class);
        if (c1202670hIE != null) {
            return c1202670hIE.a;
        }
        return null;
    }

    @Override // X.InterfaceC1203140hIz
    public final boolean LJLIIL() {
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null) {
            return c1202650hIC.Yk1();
        }
        return false;
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJZ() {
        NextLiveData<Boolean> nextLiveData;
        C1203040hIp c1203040hIp = (C1203040hIp) getQContext().vmOfManager(C1203040hIp.class);
        if (c1203040hIp != null && (nextLiveData = c1203040hIp.a) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LLIZ() {
        NextLiveData<Boolean> nextLiveData;
        C1203010hIm c1203010hIm = (C1203010hIm) getQContext().vmOfManager(C1203010hIm.class);
        if (c1203010hIm != null && (nextLiveData = c1203010hIm.b) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LLJJJJ() {
        NextLiveData<Boolean> nextLiveData;
        C1203010hIm c1203010hIm = (C1203010hIm) getQContext().vmOfManager(C1203010hIm.class);
        if (c1203010hIm != null && (nextLiveData = c1203010hIm.b) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void hideKeyBoard() {
        NextLiveData<Unit> nextLiveData;
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null && (nextLiveData = c1202650hIC.p) != null) {
            nextLiveData.setValue(Unit.INSTANCE);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        C1203050hIq c1203050hIq = this.a;
        if (c1203050hIq != null) {
            c1203050hIq.b = null;
            Set<? extends ActionStrategy> actionStrategies = SetsKt__SetsKt.emptySet();
            Intrinsics.checkNotNullParameter(actionStrategies, "actionStrategies");
            c1203050hIq.a = actionStrategies;
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJJLIIIJLLLLLLLZ() {
        NextLiveData<Unit> nextLiveData;
        C1201820hGr c1201820hGr = (C1201820hGr) getQContext().vmOfManager(C1201820hGr.class);
        if (c1201820hGr != null) {
            c1201820hGr.Yk1(InputMode.MANUAL, false);
        }
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null && (nextLiveData = c1202650hIC.q) != null) {
            nextLiveData.postValue(Unit.INSTANCE);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final String LLJILJIL() {
        MutableLiveData<C1201590hGU> mutableLiveData;
        C1201590hGU value;
        C1197360h9f c1197360h9f;
        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(getQContext().activity());
        if (c1201570hGSLIZ != null && (mutableLiveData = c1201570hGSLIZ.a) != null && (value = mutableLiveData.getValue()) != null && (c1197360h9f = value.LIZ) != null) {
            return c1197360h9f.LJIILJJIL;
        }
        return null;
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJJJI(String id) {
        NextLiveData<String> nextLiveData;
        Intrinsics.checkNotNullParameter(id, "id");
        C1203010hIm c1203010hIm = (C1203010hIm) getQContext().vmOfManager(C1203010hIm.class);
        if (c1203010hIm != null && (nextLiveData = c1203010hIm.c) != null) {
            nextLiveData.setValue(id);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJJLIIIJJIZ(String str) {
        MutableLiveData<String> mutableLiveData;
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null && (mutableLiveData = c1202650hIC.n) != null) {
            mutableLiveData.setValue(str);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJLIL(C1202310hHe c1202310hHe) {
        MutableLiveData<C1202310hHe> mutableLiveData;
        C1203040hIp c1203040hIp = (C1203040hIp) getQContext().vmOfManager(C1203040hIp.class);
        if (c1203040hIp != null && (mutableLiveData = c1203040hIp.d) != null) {
            mutableLiveData.setValue(c1202310hHe);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LL(q2 q2Var) {
        NextLiveData<q2> nextLiveData;
        C1203040hIp c1203040hIp = (C1203040hIp) getQContext().vmOfManager(C1203040hIp.class);
        if (c1203040hIp != null && (nextLiveData = c1203040hIp.b) != null && nextLiveData.getValue() == null && nextLiveData != null) {
            nextLiveData.setValue(q2Var);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LLILII(String content) {
        InterfaceC1202820hIT interfaceC1202820hIT;
        Intrinsics.checkNotNullParameter(content, "content");
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null && (interfaceC1202820hIT = c1202650hIC.a) != null) {
            interfaceC1202820hIT.setText(content);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LLILZLL(boolean z) {
        NextLiveData<Boolean> nextLiveData;
        C1203010hIm c1203010hIm = (C1203010hIm) getQContext().vmOfManager(C1203010hIm.class);
        if (c1203010hIm != null && (nextLiveData = c1203010hIm.e) != null) {
            nextLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C1203050hIq c1203050hIqLIZ = C1201920hH1.LIZ(getQContext().activity());
        this.a = c1203050hIqLIZ;
        if (c1203050hIqLIZ != null) {
            Set<ActionStrategy> actionStrategies = this.b;
            Intrinsics.checkNotNullParameter(actionStrategies, "actionStrategies");
            c1203050hIqLIZ.a = actionStrategies;
        }
        C1203050hIq c1203050hIq = this.a;
        if (c1203050hIq != null) {
            c1203050hIq.b = this;
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJJJJL(AObserverS256S0100000_26 observer) {
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1201500hGL c1201500hGL = (C1201500hGL) getQContext().vmOfManager(C1201500hGL.class);
        if (c1201500hGL != null && (nextLiveData = c1201500hGL.a) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C859803Hl(new ALambdaS899S0100000_15(observer, (Observer<Boolean>) 785)));
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJJJJZI(AObserverS256S0100000_26 observer) {
        NextLiveData<Unit> nextLiveData;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1202650hIC c1202650hIC = (C1202650hIC) getQContext().vmOfManager(C1202650hIC.class);
        if (c1202650hIC != null && (nextLiveData = c1202650hIC.b) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C859803Hl(new ALambdaS899S0100000_15(observer, (Observer<Boolean>) 787)));
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJJLIL(AObserverS256S0100000_26 observer) {
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1203010hIm c1203010hIm = (C1203010hIm) getQContext().vmOfManager(C1203010hIm.class);
        if (c1203010hIm != null && (nextLiveData = c1203010hIm.f) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C859803Hl(new ALambdaS899S0100000_15(observer, (Observer<Boolean>) 786)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1202980hIj(Fragment fragment) {
        Set<ActionStrategy> setEmptySet;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            final FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            FragmentActivity fragmentActivityRequireActivity2 = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            FragmentActivity fragmentActivityRequireActivity3 = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
            FragmentActivity fragmentActivityRequireActivity4 = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
            setEmptySet = SetsKt__SetsKt.setOf((Object[]) new ActionStrategy[]{new ActionStrategy(fragmentActivityRequireActivity) { // from class: X.0hJN
                public final C1203050hIq LIZ;

                @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
                public final ActionStrategy.ActionType getActionType() {
                    return ActionStrategy.ActionType.CreationAssistant;
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivityRequireActivity, "activity");
                    this.LIZ = C1201920hH1.LIZ(fragmentActivityRequireActivity);
                }

                @Override // com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy
                public final void LIZ(d2 agent) {
                    InterfaceC1203140hIz interfaceC1203140hIz;
                    InterfaceC1203140hIz interfaceC1203140hIz2;
                    q2 q2VarLIZIZ;
                    Intrinsics.checkNotNullParameter(agent, "agent");
                    C1203050hIq c1203050hIq = this.LIZ;
                    if (c1203050hIq != null && (interfaceC1203140hIz2 = c1203050hIq.b) != null) {
                        e2 e2VarLIZ = agent.LIZ();
                        if (e2VarLIZ != null) {
                            q2VarLIZIZ = e2VarLIZ.LIZIZ();
                        } else {
                            q2VarLIZIZ = null;
                        }
                        interfaceC1203140hIz2.LL(q2VarLIZIZ);
                    }
                    C1203050hIq c1203050hIq2 = this.LIZ;
                    if (c1203050hIq2 != null && (interfaceC1203140hIz = c1203050hIq2.b) != null) {
                        interfaceC1203140hIz.LJZ();
                    }
                }
            }, new C1203670hJq(new ShootExecutor(fragmentActivityRequireActivity2)), new C1203680hJr(new ShootExecutor(fragmentActivityRequireActivity3)), new C1203510hJa(fragmentActivityRequireActivity4)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.pre.AiInputProviderPresenter", "<i", "java/lang/Exception", ProfileManager.VERSION);
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        this.b = setEmptySet;
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJZI(InputMode inputMode, boolean z) {
        Intrinsics.checkNotNullParameter(inputMode, "inputMode");
        C1201820hGr c1201820hGr = (C1201820hGr) getQContext().vmOfManager(C1201820hGr.class);
        if (c1201820hGr != null) {
            c1201820hGr.Yk1(inputMode, z);
        }
    }

    @Override // X.InterfaceC1203140hIz
    public final void LJJIJLIJ(int i, String str) {
        NextLiveData<String> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        C1203010hIm c1203010hIm = (C1203010hIm) getQContext().vmOfManager(C1203010hIm.class);
        if (c1203010hIm != null && (nextLiveData2 = c1203010hIm.d) != null) {
            nextLiveData2.setValue(Integer.valueOf(i));
        }
        C1203010hIm c1203010hIm2 = (C1203010hIm) getQContext().vmOfManager(C1203010hIm.class);
        if (c1203010hIm2 != null && (nextLiveData = c1203010hIm2.a) != null) {
            nextLiveData.setValue(str);
        }
    }
}

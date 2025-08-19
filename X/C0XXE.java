package X;

import Y.ACListenerS33S0200000_20;
import Y.ACallableS407S0100000_20;
import Y.AContinuationS669S0100000_20;
import Y.AObjectS158S0100000_20;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXE extends AbstractC854350XWs {
    public C0XX8 d;
    public C0XXG<C0XX8> e;
    public final AObjectS158S0100000_20 f;
    public final ACListenerS33S0200000_20 g;
    public final ACListenerS33S0200000_20 h;

    @Override // X.AbstractC854350XWs
    public final void LIZIZ() {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.removeObserver(this.f);
        }
    }

    @Override // X.AbstractC854350XWs
    public final void LJ() {
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(this.a.LIZ.requireActivity(), this.f);
        }
    }

    @Override // X.AbstractC854350XWs
    public final void LJFF() {
        Task.call(new ACallableS407S0100000_20(this, 14), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS669S0100000_20(this, 4), Task.UI_THREAD_EXECUTOR);
        C0XXG<C0XX8> c0xxg = this.e;
        if (c0xxg != null) {
            c0xxg.LIZ(this.g, this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XXE(C0XX2 cContext) {
        super(cContext);
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        this.f = new AObjectS158S0100000_20(this, 52);
        this.g = new ACListenerS33S0200000_20(cContext, this, 67);
        this.h = new ACListenerS33S0200000_20(cContext, this, 68);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC854350XWs
    public final View LIZLLL(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("module_type", "");
        C854460XXd c854460XXd = C854460XXd.LIZIZ;
        Intrinsics.checkNotNull(string);
        C0XXG<C0XX8> c0xxgLJIIIIZZ = c854460XXd.LJIIIIZZ(string, this.a);
        this.e = c0xxgLJIIIIZZ;
        if (c0xxgLJIIIIZZ instanceof View) {
            return (View) c0xxgLJIIIIZZ;
        }
        return null;
    }
}

package X;

import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* renamed from: X.09FV, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09FV extends OBasePlayerPresenter {
    public C2383509Fm b;
    public final TrackUtils.Module c = TrackUtils.Module.Recommend;

    public void Y(C2383509Fm model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public C09FV() {
        TrackUtils.Module module = TrackUtils.Module.Banner;
    }

    public final LVTPlayerViewModel V() {
        return (LVTPlayerViewModel) a0(LVTPlayerViewModel.class);
    }

    public final C09HI W() {
        return (C09HI) a0(C09HI.class);
    }

    public final HolderRootVM U() {
        C2383109Fi c2383109Fi;
        C2383509Fm c2383509Fm = this.b;
        ViewModel viewModel = null;
        if (c2383509Fm != null && (c2383109Fi = c2383509Fm.h) != null) {
            try {
                viewModel = (QViewModel) new ViewModelProvider(c2383109Fi, c2383109Fi.c).get(HolderRootVM.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.fac.blo.rec2.sub4.bas61", "vmofhol", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return (HolderRootVM) viewModel;
    }

    public final <T extends View> T T(int i) {
        return (T) getQuery().find(i).viewNullable();
    }

    public final <T extends ViewModel> T a0(Class<T> clazz) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C2383509Fm c2383509Fm = this.b;
        T t2 = null;
        if (c2383509Fm != null) {
            fragment = c2383509Fm.i;
        } else {
            fragment = null;
        }
        if (fragment == null) {
            return null;
        }
        try {
            t2 = (T) new ViewModelProvider(fragment).get(clazz);
            return t2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.th.new5.fac.blo.rec2.sub4.bas61", "vmoffr", "java/lang/Throwable", ProfileManager.VERSION);
            return t2;
        }
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C2383509Fm c2383509Fm;
        super.onBind(qModel);
        boolean z = qModel instanceof C2383509Fm;
        MutableLiveData mutableLiveData = null;
        if (z) {
            c2383509Fm = (C2383509Fm) qModel;
        } else {
            c2383509Fm = null;
        }
        this.b = c2383509Fm;
        HolderRootVM holderRootVMU = U();
        if (holderRootVMU != null) {
            mutableLiveData = holderRootVMU.b;
        }
        X(mutableLiveData, new AObjectS144S0100000_4(this, 214));
        if (z) {
            Y((C2383509Fm) qModel);
        }
    }

    public final void X(MutableLiveData mutableLiveData, Observer observer) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C2383509Fm c2383509Fm = this.b;
        if (c2383509Fm != null && (lifecycleOwner = c2383509Fm.j) != null && mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, observer);
        }
    }

    public final void Z(StateFlow stateFlow, Function2 action) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        Flow flowOnEach;
        Intrinsics.checkNotNullParameter(action, "action");
        C2383509Fm c2383509Fm = this.b;
        if (c2383509Fm != null && (lifecycleOwner = c2383509Fm.j) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null && stateFlow != null && (flowOnEach = FlowKt.onEach(stateFlow, action)) != null) {
            CoroutinesUitlsKt.LIZ(flowOnEach, lifecycleScope);
        }
    }
}

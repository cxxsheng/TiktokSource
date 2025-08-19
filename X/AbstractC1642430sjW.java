package X;

import Y.AActionS415S0200000_32;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.livesdk.gift.framework.base.GiftMVITraceListener;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIPanelView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1642430sjW<STATE extends MVIState<?>> extends AbstractC1639740sfB {
    public MVIBindingImpl b;
    public Disposable c;

    public abstract GiftMVIPanelView Ig();

    public abstract Class<? extends BaseMVIViewModel<STATE, GiftAction>> Jg();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public AbstractC1642430sjW() {
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.c = emptyDisposable;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        this.c.dispose();
        MVIBindingImpl mVIBindingImpl = this.b;
        if (mVIBindingImpl != null) {
            mVIBindingImpl.unbind();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        MVIBindingImpl mVIBindingImplLIZIZ = null;
        if (((Boolean) C1641430shu.LIZJ.getValue(null, C1641430shu.LIZ[1])).booleanValue()) {
            C1642470sja c1642470sja = C1642470sja.LIZIZ;
            InterfaceC21115517dO interfaceC21115517dO = new InterfaceC21115517dO() { // from class: X.17dL
                @Override // X.InterfaceC21115517dO
                public final GiftMVITraceListener LIZ(AbstractC21113717d6 facade, MVIBindingImpl binding) {
                    Intrinsics.checkNotNullParameter(facade, "facade");
                    Intrinsics.checkNotNullParameter(binding, "binding");
                    return new GiftMVITraceListener();
                }
            };
            c1642470sja.LIZ.add(interfaceC21115517dO);
            Disposable disposableLIZ = Disposables.LIZ(new AActionS415S0200000_32(c1642470sja, interfaceC21115517dO, 22));
            Intrinsics.checkExpressionValueIsNotNull(disposableLIZ, "Disposables.fromAction {…teners.remove(listener) }");
            this.c = disposableLIZ;
        }
        InterfaceC1530005s7 interfaceC1530005s7 = this.a;
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            AbstractC21113717d6 abstractC21113717d6 = (AbstractC21113717d6) ScopeManager.LJFF(interfaceC1530005s7, C1642720sjz.class);
            if (abstractC21113717d6 != null) {
                mVIBindingImplLIZIZ = abstractC21113717d6.LIZIZ(Ig(), Jg());
            }
        }
        this.b = mVIBindingImplLIZIZ;
        if (mVIBindingImplLIZIZ != null) {
            mVIBindingImplLIZIZ.LJFF();
        }
    }
}

package X;

import com.bytedance.android.ec.hybrid.data.ECHybridDataEngine;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedState;
import com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener;
import com.bytedance.android.shopping.mall.feed.ECMallFeedComponent;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587920Mux implements IECMallFeedStateListener {
    public IECMallFeedStateListener LIZ = null;
    public final /* synthetic */ ECMallFeedComponent LIZIZ;

    public C587920Mux(ECMallFeedComponent eCMallFeedComponent) {
        this.LIZIZ = eCMallFeedComponent;
    }

    @Override // com.bytedance.android.shopping.api.mall.feed.IECMallFeedStateListener
    public final void onFeedStateChanged(ECMallFeedState state) {
        DataEngineWrapper dataEngineWrapper;
        ECHybridDataEngine eCHybridDataEngine;
        Intrinsics.checkNotNullParameter(state, "state");
        ECMallFeedComponent eCMallFeedComponent = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFeedStateChanged, state = ");
        sb.append(state);
        StringBuilderCache.release(sb);
        eCMallFeedComponent.getClass();
        switch (C588310Mva.LIZ[state.ordinal()]) {
            case 1:
                DataEngineWrapper dataEngineWrapper2 = this.LIZIZ.r;
                if (dataEngineWrapper2 != null) {
                    dataEngineWrapper2.onOpenTime(System.currentTimeMillis());
                    break;
                }
                break;
            case 2:
                this.LIZIZ.LJIIL(1, null);
                InterfaceC588170MvM interfaceC588170MvMLJII = this.LIZIZ.LJII();
                if (interfaceC588170MvMLJII != null) {
                    interfaceC588170MvMLJII.LIZ(true, true);
                }
                if (ECHybridDataEngine.LJIJI.getValue().booleanValue() && (dataEngineWrapper = this.LIZIZ.r) != null && (eCHybridDataEngine = dataEngineWrapper.LIZ) != null) {
                    eCHybridDataEngine.LJIJ();
                    break;
                }
                break;
            case 3:
            case 4:
                this.LIZIZ.LJIIL(2, null);
                break;
            case 5:
                InterfaceC588170MvM interfaceC588170MvMLJII2 = this.LIZIZ.LJII();
                if (interfaceC588170MvMLJII2 != null) {
                    interfaceC588170MvMLJII2.onRefresh();
                    break;
                }
                break;
            case 6:
                ECMallFeedComponent eCMallFeedComponent2 = this.LIZIZ;
                eCMallFeedComponent2.v = false;
                if (eCMallFeedComponent2.f7158Y) {
                    eCMallFeedComponent2.LJIIL(1, null);
                    break;
                }
                break;
        }
        IECMallFeedStateListener iECMallFeedStateListener = this.LIZ;
        if (iECMallFeedStateListener != null) {
            iECMallFeedStateListener.onFeedStateChanged(state);
        }
    }
}

package X;

import Y.AActionS204S0300000_30;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategyConfig;
import com.bytedance.android.live.broadcast.stability.dispatch.NewResultDispatcherCenter;
import com.bytedance.android.live.broadcast.stability.dispatch.ResultDispatcherCenter;
import com.bytedance.android.live.broadcast.stability.factor.AnchorNormalFactorCenter;
import com.bytedance.android.live.broadcast.stability.strategy.AnchorStrategyCalcCenter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456020nsr extends ViewModel implements InterfaceC1455860nsb {
    public final DataCenter a;
    public final C1438830nR8 b;
    public final HashMap<AnchorStrategy, InterfaceC1456030nss> c;
    public final HashMap<AnchorStrategy, InterfaceC1456040nst> d;
    public final HashMap<AnchorStrategy, InterfaceC1456050nsu> e;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator<Map.Entry<AnchorStrategy, InterfaceC1456050nsu>> it = this.e.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onClear();
        }
        Iterator<Map.Entry<AnchorStrategy, InterfaceC1456030nss>> it2 = this.c.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().onClear();
        }
        Iterator<Map.Entry<AnchorStrategy, InterfaceC1456040nst>> it3 = this.d.entrySet().iterator();
        while (it3.hasNext()) {
            it3.next().getValue().onClear();
        }
    }

    @Override // X.InterfaceC1455860nsb
    public final boolean Yt0(AnchorStrategy name) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC1456030nss interfaceC1456030nss = this.c.get(name);
        if (interfaceC1456030nss != null) {
            return interfaceC1456030nss.LJ();
        }
        return false;
    }

    @Override // X.InterfaceC1455860nsb
    public final Integer tQ(AnchorStrategy name) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC1456050nsu interfaceC1456050nsu = this.e.get(name);
        if (interfaceC1456050nsu != null) {
            return interfaceC1456050nsu.getLastStatus();
        }
        return null;
    }

    public C1456020nsr(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = new C1438830nR8();
        this.c = new HashMap<>();
        this.d = new HashMap<>();
        this.e = new HashMap<>();
    }

    public final InterfaceC1456030nss Yk1(AnchorStrategy anchorStrategy) {
        InterfaceC1456030nss resultDispatcherCenter = this.c.get(anchorStrategy);
        if (resultDispatcherCenter == null) {
            Integer value = C06Q3.LIZ.getValue();
            if (value != null && value.intValue() == 2) {
                resultDispatcherCenter = new NewResultDispatcherCenter();
            } else {
                resultDispatcherCenter = new ResultDispatcherCenter();
            }
            this.c.put(anchorStrategy, resultDispatcherCenter);
        }
        return resultDispatcherCenter;
    }

    @Override // X.InterfaceC1455860nsb
    public final void ki0(AnchorStrategyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AnchorStrategy anchorStrategy = config.LIZ;
        InterfaceC1456030nss dispatcher = Yk1(anchorStrategy);
        InterfaceC1456040nst anchorNormalFactorCenter = this.d.get(anchorStrategy);
        if (anchorNormalFactorCenter == null) {
            anchorNormalFactorCenter = new AnchorNormalFactorCenter(this.a, this.b);
            this.d.put(anchorStrategy, anchorNormalFactorCenter);
        }
        anchorNormalFactorCenter.LIZIZ(config);
        AnchorStrategyCalcCenter anchorStrategyCalcCenter = new AnchorStrategyCalcCenter(this.a);
        this.e.put(anchorStrategy, anchorStrategyCalcCenter);
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        anchorStrategyCalcCenter.LIZJ = dispatcher;
        anchorStrategyCalcCenter.LIZLLL = anchorNormalFactorCenter;
        config.LJFF.invoke(this.a, this);
        dispatcher.LIZIZ(this.a, config);
        anchorStrategyCalcCenter.LIZ(config);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init by config ");
        sb.append(anchorStrategy.name());
        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1455860nsb
    public final Disposable MO0(AnchorStrategy name, InterfaceC1456010nsq task) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(task, "task");
        Yk1(name).LIZLLL(task);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerTask ");
        sb.append(name.name());
        sb.append(' ');
        sb.append(task.LJJII().LIZ);
        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
        Disposable disposableLIZ = Disposables.LIZ(new AActionS204S0300000_30(name, task, this, 1));
        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
        return disposableLIZ;
    }
}

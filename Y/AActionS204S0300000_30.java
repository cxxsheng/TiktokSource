package Y;

import X.AbstractC1419370mvk;
import X.C1456020nsr;
import X.InterfaceC1421980mzx;
import X.InterfaceC1456010nsq;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategy;
import com.bytedance.android.live.browser.jsbridge.JsBridgeAssistService;
import com.bytedance.android.live.browser.jsbridge.JsBridgeManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Action;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AActionS204S0300000_30 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS204S0300000_30 aActionS204S0300000_30) {
        ((InterfaceC1421980mzx) AnnieEnv.LIZIZ(InterfaceC1421980mzx.class)).LJZI((BaseJSBridgeMethodFactory) aActionS204S0300000_30.l0);
        Collection<JsBridgeManager> collection = ((JsBridgeAssistService) aActionS204S0300000_30.l1).managerCollection;
        AbstractC1419370mvk factory = (AbstractC1419370mvk) aActionS204S0300000_30.l2;
        for (JsBridgeManager jsBridgeManager : collection) {
            jsBridgeManager.getClass();
            Intrinsics.checkNotNullParameter(factory, "factory");
            if (jsBridgeManager.LJ.remove(factory)) {
                Iterator it = SetsKt___SetsKt.plus(SetsKt___SetsKt.plus((Set) factory.LIZIZ(jsBridgeManager).keySet(), (Iterable) factory.LJII(jsBridgeManager).keySet()), (Iterable) factory.LJ(jsBridgeManager).keySet()).iterator();
                while (it.hasNext()) {
                    jsBridgeManager.LIZ().LJII((String) it.next());
                }
            }
        }
        ((JsBridgeAssistService) aActionS204S0300000_30.l1).mFactoryCollection.remove((AbstractC1419370mvk) aActionS204S0300000_30.l2);
    }

    public static final void run$1(AActionS204S0300000_30 aActionS204S0300000_30) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeTask ");
        sb.append(((AnchorStrategy) aActionS204S0300000_30.l0).name());
        sb.append(' ');
        sb.append(((InterfaceC1456010nsq) aActionS204S0300000_30.l1).LJJII().LIZ);
        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
        ((C1456020nsr) aActionS204S0300000_30.l2).Yk1((AnchorStrategy) aActionS204S0300000_30.l0).LIZ(((InterfaceC1456010nsq) aActionS204S0300000_30.l1).LJJII());
    }

    public AActionS204S0300000_30(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}

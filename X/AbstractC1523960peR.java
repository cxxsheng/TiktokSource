package X;

import android.view.View;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.strategy.ContainerStrategyEngine;
import com.bytedance.ies.argus.strategy.StrategyCalculateHandler;
import com.bytedance.ies.argus.strategy.a;
import com.bytedance.ies.argus.util.CommonUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0peR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1523960peR<T extends View> {
    public ArgusContainerDelegate LIZ;

    public abstract AbstractC1522570pcC<T> LIZLLL();

    public abstract void LJFF(T t2);

    public final BaseEventCenter LIZJ() {
        ArgusContainerDelegate argusContainerDelegate = this.LIZ;
        if (argusContainerDelegate == null) {
            argusContainerDelegate = new ArgusContainerDelegate();
        }
        return argusContainerDelegate.LIZ.LIZLLL;
    }

    public final void LIZ(T t2) {
        if (LIZLLL().LIZLLL == null && t2 != null) {
            AbstractC1522570pcC<T> abstractC1522570pcCLIZLLL = LIZLLL();
            abstractC1522570pcCLIZLLL.getClass();
            abstractC1522570pcCLIZLLL.LIZLLL = new WeakReference<>(t2);
            CommonUtils.LIZ.getClass();
            abstractC1522570pcCLIZLLL.LJ = CommonUtils.LIZJ(t2);
            LJFF(t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(AspectContext<?, ?> context) {
        StrategyCalculateHandler strategyCalculateHandler;
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(context, "context");
        ArgusContainerDelegate argusContainerDelegate = this.LIZ;
        if (argusContainerDelegate == null) {
            argusContainerDelegate = new ArgusContainerDelegate();
        }
        ContainerStrategyEngine containerStrategyEngine = (ContainerStrategyEngine) argusContainerDelegate.LIZJ.getValue();
        AbstractC1522570pcC<T> viewContext = LIZLLL();
        containerStrategyEngine.getClass();
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        Object value = viewContext.LIZ.getValue();
        if (value == null) {
            strategyCalculateHandler = (StrategyCalculateHandler) containerStrategyEngine.LIZJ.getValue();
        } else {
            ConcurrentHashMap<String, StrategyCalculateHandler> concurrentHashMap = containerStrategyEngine.LIZIZ;
            Object objLIZ = concurrentHashMap.get(value);
            if (objLIZ == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(value, (objLIZ = ContainerStrategyEngine.LIZ()))) != null) {
                objLIZ = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(objLIZ, "viewHandlerCacheStorage.…nitHandler(viewContext) }");
            strategyCalculateHandler = (StrategyCalculateHandler) objLIZ;
        }
        strategyCalculateHandler.LIZ(context);
    }

    public final <PARAMS extends BaseAspectParams<REWRITE_PAYLOAD>, REWRITE_PAYLOAD extends a> BaseEventCenter.VerifyHandler<PARAMS, REWRITE_PAYLOAD> LJ(InterfaceC1524380pf7 aspect, PARAMS params) {
        Intrinsics.checkNotNullParameter(aspect, "aspect");
        Intrinsics.checkNotNullParameter(params, "params");
        BaseEventCenter.VerifyHandler<PARAMS, REWRITE_PAYLOAD> verifyHandler = new BaseEventCenter.VerifyHandler<>(LIZJ(), aspect, params);
        AbstractC1522570pcC<T> viewContext = LIZLLL();
        Intrinsics.checkNotNullParameter(viewContext, "viewContext");
        verifyHandler.LIZIZ.LJI = viewContext;
        return verifyHandler;
    }
}

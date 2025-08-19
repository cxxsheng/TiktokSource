package Y;

import X.C1421100myX;
import X.C1467060oAf;
import X.C1467260oAz;
import X.C1467400oBD;
import X.C1476200oPP;
import X.C1477720oRr;
import X.C1538380q1h;
import X.C1538420q1l;
import X.C647930PMu;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayErrorCode;
import com.bytedance.android.live.broadcastgame.xplay.XplayException;
import com.bytedance.android.live.broadcastgame.xplay.XplayPanelService;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import com.bytedance.android.live.xplay.basic.engine.XplayLaunchService;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ACallableS417S0100000_30 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$4(ACallableS417S0100000_30 aCallableS417S0100000_30) {
        return ((Function0) aCallableS417S0100000_30.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            default:
                return null;
        }
    }

    public static final Object call$3(ACallableS417S0100000_30 aCallableS417S0100000_30) {
        return ((CalendarManager) aCallableS417S0100000_30.l0).LJII("announced_broadcast_event", "");
    }

    public static final Object call$0(ACallableS417S0100000_30 aCallableS417S0100000_30) {
        C1538420q1l c1538420q1l;
        ((JSBridgeManager) aCallableS417S0100000_30.l0).LJ();
        ((JSBridgeManager) aCallableS417S0100000_30.l0).LJIILL = true;
        JSBridgeManager jSBridgeManager = (JSBridgeManager) aCallableS417S0100000_30.l0;
        C1538380q1h c1538380q1h = jSBridgeManager.LIZ;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            String str = jSBridgeManager.LJIIZILJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===JSB futureTask end:url:");
            sb.append(((JSBridgeManager) aCallableS417S0100000_30.l0).LJIIL);
            sb.append("===");
            c1538420q1l.LJ(str, StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$1(ACallableS417S0100000_30 aCallableS417S0100000_30) {
        XplayPanelService xplayPanelService = (XplayPanelService) aCallableS417S0100000_30.l0;
        xplayPanelService.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IXplayCoreService.State state = xplayPanelService.c.getState();
        int i = C1467400oBD.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    Completable completableError = Completable.error(new XplayException(C1467260oAz.LIZ(XplayErrorCode.GAME_LOADED_FAILED, -1, String.valueOf(state), null), true, ""));
                    Intrinsics.checkNotNullExpressionValue(completableError, "error(...)");
                    return completableError;
                }
            } else {
                return C1467060oAf.LIZIZ(xplayPanelService.LJIIJJI(IXplayCoreService.State.Running), new ALambdaS555S0200000_30(objectRef, (Ref.ObjectRef<Disposable>) xplayPanelService, (XplayPanelService) 69));
            }
        }
        Disposable disposable = (Disposable) objectRef.element;
        if (disposable != null) {
            disposable.dispose();
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNull(completableComplete);
        return completableComplete;
    }

    public static final Object call$2(ACallableS417S0100000_30 aCallableS417S0100000_30) {
        XplayLaunchService xplayLaunchService = (XplayLaunchService) aCallableS417S0100000_30.l0;
        XplayBasicState state = xplayLaunchService.b.getState();
        int i = C647930PMu.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                Completable completableError = Completable.error(new com.bytedance.android.live.xplay.basic.api.XplayException(C1477720oRr.LIZ(com.bytedance.android.live.xplay.basic.api.XplayErrorCode.GAME_LOADED_FAILED, -1, String.valueOf(state), null), true, ""));
                Intrinsics.checkNotNullExpressionValue(completableError, "error(...)");
                return completableError;
            }
            return C1476200oPP.LIZ(xplayLaunchService.LIZ(XplayBasicState.Running), new ALambdaS861S0100000_30(xplayLaunchService, 637));
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNull(completableComplete);
        return completableComplete;
    }

    public ACallableS417S0100000_30(C1421100myX function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS417S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}

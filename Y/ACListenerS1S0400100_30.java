package Y;

import X.C1460160nzX;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1888507Lc;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1460300nzl;
import android.content.DialogInterface;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.business.stateservice.api.StateServiceApi;
import com.bytedance.android.livesdk.business.stateservice.api.ToolBarComponentSwitchResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ButtonReplaceDialogManager;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.ALambdaS8S0300100_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS1S0400100_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS1S0400100_30 aCListenerS1S0400100_30, DialogInterface dialogInterface, int i) {
        ((ButtonReplaceDialogManager) aCListenerS1S0400100_30.l0).LIZIZ(aCListenerS1S0400100_30.j4, (C1888507Lc) aCListenerS1S0400100_30.l1, (C1888507Lc) aCListenerS1S0400100_30.l2, (InterfaceC1460300nzl) aCListenerS1S0400100_30.l3);
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS1S0400100_30 aCListenerS1S0400100_30, DialogInterface dialogInterface, int i) {
        ((ButtonReplaceDialogManager) aCListenerS1S0400100_30.l0).LIZIZ(aCListenerS1S0400100_30.j4, (C1888507Lc) aCListenerS1S0400100_30.l1, (C1888507Lc) aCListenerS1S0400100_30.l2, (InterfaceC1460300nzl) aCListenerS1S0400100_30.l3);
        InterfaceC1460300nzl interfaceC1460300nzl = (InterfaceC1460300nzl) aCListenerS1S0400100_30.l3;
        if (interfaceC1460300nzl != null) {
            interfaceC1460300nzl.onConfirmClick();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS1S0400100_30 aCListenerS1S0400100_30, DialogInterface dialogInterface, int i) {
        long j = aCListenerS1S0400100_30.j4;
        ToolbarBroadcastFunction from = (ToolbarBroadcastFunction) aCListenerS1S0400100_30.l0;
        ToolbarBroadcastFunction to = (ToolbarBroadcastFunction) aCListenerS1S0400100_30.l1;
        Function1 switchAction = (Function1) aCListenerS1S0400100_30.l2;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(switchAction, "switchAction");
        C1713006gX.LIZLLL().getClass();
        Observable<C941030aUE<ToolBarComponentSwitchResponse>> observableSwitchFunction = ((StateServiceApi) LiveClient.get().getService(StateServiceApi.class)).switchFunction("", j, C1460160nzX.LIZIZ(from), C1460160nzX.LIZIZ(to));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableSwitchFunction.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30(switchAction, (Function1<? super Boolean, Unit>) from, (ToolbarBroadcastFunction) j, 10L), 489), new AConsumerS117S0100000_30((Function1) new ALambdaS8S0300100_6(switchAction, (Function1<? super Boolean, Unit>) j, (long) from, to, (ToolbarBroadcastFunction) 2), 489));
        dialogInterface.dismiss();
        ((Function0) aCListenerS1S0400100_30.l3).invoke();
        ToolbarBroadcastFunction toolbarBroadcastFunction = (ToolbarBroadcastFunction) aCListenerS1S0400100_30.l0;
        Intrinsics.checkNotNullParameter(toolbarBroadcastFunction, "<this>");
        if (toolbarBroadcastFunction == ToolbarBroadcastFunction.MIX_MINI_APP || toolbarBroadcastFunction == ToolbarBroadcastFunction.MINI_GAME) {
            ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).stopRunningPlugin("user switch");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0003: IPUT (r2 I:long), (r0 I:Y.ACListenerS1S0400100_30) (LINE:100859907) Y.ACListenerS1S0400100_30.j4 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0005: IPUT (r4 I:java.lang.Object), (r0 I:Y.ACListenerS1S0400100_30) (LINE:100859909) Y.ACListenerS1S0400100_30.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.ACListenerS1S0400100_30, java.lang.Object] */
    public ACListenerS1S0400100_30(long j, long j2, ToolbarBroadcastFunction toolbarBroadcastFunction, ToolbarBroadcastFunction toolbarBroadcastFunction2, Function1<? super Boolean, Unit> function1, Function0<Unit> function0) {
        long j3;
        Object obj;
        obj.$t = function0;
        obj.j4 = j3;
        obj.l0 = obj;
        obj.l1 = toolbarBroadcastFunction;
        obj.l2 = toolbarBroadcastFunction2;
        obj.l3 = function1;
        ?? obj2 = new Object();
    }
}

package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1389905Pi;
import X.C1428370nAG;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1465560o8F;
import X.C1466570o9s;
import X.C1466580o9t;
import X.C1466600o9v;
import X.C1475170oNk;
import X.C1476240oPT;
import X.C267360ATb;
import X.InterfaceC1466200o9H;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466690oA4;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.view.RewardMsgContainer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CommercialService implements InterfaceC1466690oA4, InterfaceC1466590o9u {
    public final PluginContext a;
    public PanelType b;
    public C1466580o9t c;
    public C1476240oPT d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public Function1<? super Boolean, Unit> g;
    public C1466570o9s h;
    public RewardMsgContainer i;
    public Function1<? super RewardMsgContainer, Unit> j;

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
    }

    public final boolean LIZ() {
        C1464280o6B c1464280o6BLIZ;
        Integer numValueOf;
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        if (!this.a.isAnchor()) {
            return false;
        }
        C1465560o8F c1465560o8FLIZJ = ((BootInfoService) this.a.getService(BootInfoService.class)).LIZJ();
        if (c1465560o8FLIZJ != null && (c1466600o9v = c1465560o8FLIZJ.LIZIZ) != null && (list = c1466600o9v.LIZ) != null) {
            for (C1475170oNk c1475170oNk : list) {
                if (Intrinsics.areEqual(c1475170oNk.LIZ, "payDiamonds") || Intrinsics.areEqual(c1475170oNk.LIZ, "payDiamondsV3")) {
                    return true;
                }
            }
        }
        C1463530o4y c1463530o4yLJ = this.a.getPluginInfo().LJ();
        if (c1463530o4yLJ == null || (c1464280o6BLIZ = c1463530o4yLJ.LIZ()) == null || (numValueOf = Integer.valueOf(c1464280o6BLIZ.LJI())) == null || (numValueOf.intValue() != 1 && numValueOf.intValue() != 2)) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        Integer num;
        C1466600o9v c1466600o9v;
        List<C1475170oNk> list;
        if (this.a.isAnchor()) {
            return false;
        }
        C1465560o8F c1465560o8FLIZJ = ((BootInfoService) this.a.getService(BootInfoService.class)).LIZJ();
        if (c1465560o8FLIZJ != null && (c1466600o9v = c1465560o8FLIZJ.LIZIZ) != null && (list = c1466600o9v.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C1475170oNk) it.next()).LIZ, "propRewardMsgNotifyCenter")) {
                    return true;
                }
            }
        }
        Object obj = this.a.getPluginInfo().LIZLLL.get("business_type");
        if (!(obj instanceof Integer) || (num = (Integer) obj) == null || num.intValue() != 2) {
            return false;
        }
        return true;
    }

    public CommercialService(PluginContext pluginContext) {
        Observable observableLIZ;
        Disposable disposableSubscribe;
        Observable observableLIZ2;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        C1428370nAG c1428370nAG = new C1428370nAG();
        this.a = pluginContext;
        this.b = PanelType.PANEL_TYPE_X_SCREEN_LOW;
        InterfaceC1466200o9H messageChannel = pluginContext.getMessageChannel();
        if (messageChannel != null && (observableLIZ2 = messageChannel.LIZ(C267360ATb.class)) != null && (disposableSubscribe2 = observableLIZ2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 636), 293), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(66), 293))) != null) {
            c1428370nAG.LIZ(disposableSubscribe2);
        }
        InterfaceC1466200o9H messageChannel2 = pluginContext.getMessageChannel();
        if (messageChannel2 != null && (observableLIZ = messageChannel2.LIZ(C1389905Pi.class)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 637), 293), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(67), 293))) != null) {
            c1428370nAG.LIZ(disposableSubscribe);
        }
    }
}

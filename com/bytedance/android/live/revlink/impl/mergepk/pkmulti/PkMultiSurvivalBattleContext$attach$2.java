package com.bytedance.android.live.revlink.impl.mergepk.pkmulti;

import X.AbstractC20975816vx;
import X.C0PH7;
import X.C20975516vu;
import X.C20975716vw;
import X.C21223317um;
import X.InterfaceC1638720sdX;
import com.bytedance.android.livesdk.link.model.IBattleStateSyncMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleStateSyncMessageBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class PkMultiSurvivalBattleContext$attach$2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public PkMultiSurvivalBattleContext$attach$2(Object obj) {
        super(1, obj, PkMultiSurvivalBattleContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        PkMultiSurvivalBattleContext pkMultiSurvivalBattleContext = (PkMultiSurvivalBattleContext) this.receiver;
        pkMultiSurvivalBattleContext.getClass();
        if (p0 instanceof IBattleStateSyncMessageBridge) {
            IBattleStateSyncMessage iBattleStateSyncMessage = (IBattleStateSyncMessage) ((FlexModel) p0).castTo(IBattleStateSyncMessage.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive BattleStatsSyncMessage ");
            sb.append(C0PH7.LIZ(iBattleStateSyncMessage));
            final C20975716vw c20975716vwLIZ = null;
            C21223317um.LIZJ(4, "PkMultiSurvivalBattleContext", StringBuilderCache.release(sb), null);
            C20975516vu c20975516vu = pkMultiSurvivalBattleContext.LJIJI;
            C20975716vw c20975716vw = pkMultiSurvivalBattleContext.LJIIJ;
            if (c20975716vw != null) {
                c20975716vwLIZ = C20975716vw.LIZ(c20975716vw, iBattleStateSyncMessage.getSurvivalInfo());
            }
            c20975516vu.LIZ(new AbstractC20975816vx(c20975716vwLIZ) { // from class: X.16wN
            });
            if (!pkMultiSurvivalBattleContext.LIZJ) {
                if (pkMultiSurvivalBattleContext.LJIJ) {
                    C21223317um.LIZLLL("PkMultiSurvivalBattleContext", "receive BattleStatsSyncMessage dispose audience backup");
                    Disposable disposable = pkMultiSurvivalBattleContext.LJIILL;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    pkMultiSurvivalBattleContext.LJIJ = false;
                    return;
                }
                pkMultiSurvivalBattleContext.LJIIZILJ = true;
            }
        }
    }
}

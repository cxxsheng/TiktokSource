package com.bytedance.android.gamecp_business_impl.service.ws;

import X.C19762212Dp;
import X.InterfaceC19762112Do;
import com.ss.android.ugc.aweme.frontier.ws.IWsListenerRegister;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import kotlin.Lazy;
import kotlin.Pair;

/* loaded from: classes35.dex */
public final class GameWsInitListenerImpl implements IWsListenerRegister {
    public static volatile GameWsInitListenerImpl LIZ;

    public static GameWsInitListenerImpl LIZ() {
        if (LIZ == null) {
            synchronized (GameWsInitListenerImpl.class) {
                if (LIZ == null) {
                    LIZ = new GameWsInitListenerImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.IWsListenerRegister
    public final void beforeConnect() {
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.IWsListenerRegister
    public final Pair<PsmIdentifier, WsDataReceiveListener> getWsListener() {
        Lazy lazy = GameWsManager.LIZ;
        if (C19762212Dp.LIZ.LJFF()) {
            return ((InterfaceC19762112Do) GameWsManager.LIZ.getValue()).LIZ();
        }
        return null;
    }
}

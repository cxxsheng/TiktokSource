package com.bytedance.android.gamecp_business_impl.service.ws.cache;

import X.C19762212Dp;
import X.C19762312Dq;
import X.InterfaceC19762012Dn;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameWsMessageCacheImpl implements InterfaceC19762012Dn {
    public static final GameWsMessageCacheImpl LIZ = new GameWsMessageCacheImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(177));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(176));

    @Override // X.InterfaceC19762012Dn
    public final ConcurrentHashMap<Long, GameCPWsMessage> getAll() {
        ConcurrentHashMap<Long, GameCPWsMessage> all;
        ConcurrentHashMap<Long, GameCPWsMessage> all2;
        try {
            C19762312Dq c19762312Dq = C19762212Dp.LIZ;
            if (c19762312Dq.LJ()) {
                all = ((InterfaceC19762012Dn) LIZIZ.getValue()).getAll();
            } else {
                all = null;
            }
            if (c19762312Dq.LIZLLL()) {
                all2 = ((InterfaceC19762012Dn) LIZJ.getValue()).getAll();
            } else {
                all2 = null;
            }
            if (all == null && all2 == null) {
                return null;
            }
            ConcurrentHashMap<Long, GameCPWsMessage> concurrentHashMap = new ConcurrentHashMap<>();
            if (all2 != null) {
                concurrentHashMap.putAll(all2);
            }
            if (all != null) {
                concurrentHashMap.putAll(all);
            }
            return concurrentHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageCacheImpl", "gal", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "GameWsMessageCacheImpl e = " + e);
            return null;
        }
    }

    @Override // X.InterfaceC19762012Dn
    public final void LIZ(ConcurrentHashMap<Long, GameCPWsMessage> messageMap) {
        Intrinsics.checkNotNullParameter(messageMap, "messageMap");
        C19762312Dq c19762312Dq = C19762212Dp.LIZ;
        if (c19762312Dq.LJ()) {
            ((InterfaceC19762012Dn) LIZIZ.getValue()).LIZ(messageMap);
        }
        if (c19762312Dq.LIZLLL()) {
            ((InterfaceC19762012Dn) LIZJ.getValue()).LIZ(messageMap);
        }
    }

    @Override // X.InterfaceC19762012Dn
    public final void LIZIZ(GameCPWsMessage gameCPWsMessage) {
        Intrinsics.checkNotNullParameter(gameCPWsMessage, "gameCPWsMessage");
        C19762312Dq c19762312Dq = C19762212Dp.LIZ;
        if (c19762312Dq.LJ()) {
            ((InterfaceC19762012Dn) LIZIZ.getValue()).LIZIZ(gameCPWsMessage);
        }
        if (c19762312Dq.LIZLLL()) {
            ((InterfaceC19762012Dn) LIZJ.getValue()).LIZIZ(gameCPWsMessage);
        }
    }
}

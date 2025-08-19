package com.bytedance.android.gamecp_business_impl.service.ws.cache;

import X.C19762212Dp;
import X.C19762312Dq;
import X.InterfaceC19762012Dn;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameCPWsMessage;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp_business_impl.service.ws.GameWsMessageHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameWsMessageDiskCache implements InterfaceC19762012Dn {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(70));

    public final Keva LIZJ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @Override // X.InterfaceC19762012Dn
    public final ConcurrentHashMap<Long, GameCPWsMessage> getAll() {
        String str;
        try {
            Map<String, ?> all = LIZJ().getAll();
            if (all != null) {
                ConcurrentHashMap<Long, GameCPWsMessage> concurrentHashMap = new ConcurrentHashMap<>();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        str = (String) value;
                    } else {
                        str = null;
                    }
                    GameCPWsMessage gameCPWsMessageLIZ = GameWsMessageHelper.LIZ(str);
                    if (gameCPWsMessageLIZ != null) {
                        gameCPWsMessageLIZ.LJFF = 2;
                        concurrentHashMap.put(Long.valueOf(IMExtKt.LJIJ(key)), gameCPWsMessageLIZ);
                    }
                }
                return concurrentHashMap;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageDiskCache", "gal", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "GameWsMessageDiskCache getAll e = " + e);
        }
        return null;
    }

    public final void LIZLLL(GameCPWsMessage gameCPWsMessage) {
        Intrinsics.checkNotNullParameter(gameCPWsMessage, "gameCPWsMessage");
        try {
            LIZJ().erase(String.valueOf(gameCPWsMessage.LIZLLL));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageDiskCache", "rem", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "GameWsMessageDiskCache remove e = " + e);
        }
    }

    @Override // X.InterfaceC19762012Dn
    public final void LIZ(ConcurrentHashMap<Long, GameCPWsMessage> messageMap) {
        Intrinsics.checkNotNullParameter(messageMap, "messageMap");
        try {
            if (messageMap.size() != 0) {
                Iterator<Map.Entry<Long, GameCPWsMessage>> it = messageMap.entrySet().iterator();
                while (it.hasNext()) {
                    LIZJ().erase(String.valueOf(it.next().getKey().longValue()));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageDiskCache", "removeMessageMap", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "GameWsMessageDiskCache removeMessageMap e = " + e);
        }
    }

    @Override // X.InterfaceC19762012Dn
    public final void LIZIZ(GameCPWsMessage gameCPWsMessage) {
        Intrinsics.checkNotNullParameter(gameCPWsMessage, "gameCPWsMessage");
        try {
            C19762312Dq c19762312Dq = C19762212Dp.LIZ;
            if (c19762312Dq.LIZ() <= 0) {
                GameCPLogger.LIZ("WebSocket", "最大消息缓存数小于等于0，不进行磁盘缓存");
                return;
            }
            GameCPLogger.LIZ("WebSocket", "开始磁盘缓存 gameCPWsMessage = " + gameCPWsMessage);
            String strValueOf = String.valueOf(gameCPWsMessage.LIZLLL);
            if (!LIZJ().contains(strValueOf)) {
                LJ(c19762312Dq.LIZ());
                LIZJ().storeString(strValueOf, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(gameCPWsMessage.toJsonObject()));
            } else {
                GameCPLogger.LIZ("WebSocket", "磁盘缓存已包含相同的key gameCPWsMessage = " + gameCPWsMessage);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageDiskCache", "sa", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "GameWsMessageDiskCache save e = " + e);
        }
    }

    public final void LJ(int i) {
        try {
            ConcurrentHashMap<Long, GameCPWsMessage> all = getAll();
            if (all != null && all.size() >= i) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<Map.Entry<Long, GameCPWsMessage>> it = all.entrySet().iterator();
                GameCPWsMessage gameCPWsMessage = null;
                while (it.hasNext()) {
                    GameCPWsMessage value = it.next().getValue();
                    long j = value.LJ;
                    if (j <= jCurrentTimeMillis) {
                        gameCPWsMessage = value;
                        jCurrentTimeMillis = j;
                    }
                }
                if (gameCPWsMessage != null) {
                    GameCPLogger.LIZIZ("WebSocket", "超过最大磁盘缓存数，开始清理最早缓存的消息--gameCpWsMessage = " + gameCPWsMessage);
                    LIZLLL(gameCPWsMessage);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.ws.ca.GameWsMessageDiskCache", "trimToSize", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("WebSocket", "GameWsMessageDiskCache trimToSize e = " + e);
        }
    }
}

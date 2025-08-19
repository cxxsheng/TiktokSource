package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LIVE_WRDS_CONFIG;
import com.bytedance.android.livesdk.config.setting.LiveWRDSConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.wrsc.WRDSConfig;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1461740o25 {
    @JvmStatic
    public static final IMessageManager LIZIZ() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ == null || (interfaceC1702406epLJIIL = middlewareRoomContextLIZ.LJIIL()) == null) {
            return null;
        }
        return interfaceC1702406epLJIIL.getValue();
    }

    @JvmStatic
    public static final boolean LJII() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        C1DLE c1dle;
        C1DGM c1dgm;
        C1DGE c1dge;
        IMessageManagerV2 iMessageManagerV2;
        C1DHL messageConfig = null;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
        if (middlewareRoomContextLIZ == null || (interfaceC1702406epLJIIL = middlewareRoomContextLIZ.LJIIL()) == null || (value = interfaceC1702406epLJIIL.getValue()) == null) {
            return false;
        }
        if ((value instanceof IMessageManagerV2) && (iMessageManagerV2 = (IMessageManagerV2) value) != null) {
            messageConfig = iMessageManagerV2.getMessageConfig();
        }
        if (!(messageConfig instanceof C1DLE) || (c1dle = (C1DLE) messageConfig) == null) {
            return false;
        }
        C1DGI c1dgi = c1dle.LJIJJ;
        if (!(c1dgi instanceof C1DGI) || c1dgi == null || (c1dgm = c1dgi.LJIIIZ) == null || (c1dge = c1dgm.LIZ.LJI) == null || !c1dge.isConnected()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final IMessageManager LJ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return null;
        }
        return (IMessageManager) dataCenter.get("data_message_manager", (String) null);
    }

    @JvmStatic
    public static final IMessageManager LIZJ(long j) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(j, null);
        if (middlewareRoomContextLIZ == null || (interfaceC1702406epLJIIL = middlewareRoomContextLIZ.LJIIL()) == null) {
            return null;
        }
        return interfaceC1702406epLJIIL.getValue();
    }

    @JvmStatic
    public static final IMessageManager LIZLLL(MiddlewareRoomContext middlewareRoomContext) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        if (middlewareRoomContext != null && (interfaceC1702406epLJIIL = middlewareRoomContext.LJIIL()) != null) {
            return interfaceC1702406epLJIIL.getValue();
        }
        return null;
    }

    @JvmStatic
    public static final WRDSManager LIZ(long j) {
        LiveWRDSConfig value = LIVE_WRDS_CONFIG.INSTANCE.getValue();
        return new WRDSManager(j, new WRDSConfig(value.getHeartbeatKeyCountLimit(), CollectionsKt___CollectionsKt.toSet(value.getHeartbeatKeyWhiteList())), new C937390aOM());
    }

    @JvmStatic
    public static final WRDSManager LJFF(long j, MiddlewareRoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        WRDSManager wrdsManager = roomContext.tn1().getValue();
        if (wrdsManager == null) {
            wrdsManager = LIZ(j);
            Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
            if (!roomContext.isCleared()) {
                roomContext.tn1().LIZLLL(wrdsManager);
            }
        }
        return wrdsManager;
    }
}

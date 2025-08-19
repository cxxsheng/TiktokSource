package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1724406iN {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LIZ(DataCenter dataCenter) {
        InterfaceC1669606Yx interfaceC1669606YxLJ;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        Long currentTimeInContext;
        if (dataCenter == null || (interfaceC1669606YxLJ = C1704906fE.LJ()) == null || (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(dataCenter)) == null || (currentTimeInContext = iReplayInnerProgressServiceProvideVSProgressService.getCurrentTimeInContext()) == null) {
            return 0L;
        }
        return currentTimeInContext.longValue();
    }

    @JvmStatic
    public static final void LIZIZ(DataCenter dataCenter) {
        InterfaceC1669606Yx interfaceC1669606YxLJ;
        C06YM c06ymProvideVSPlayerViewControlService;
        if (dataCenter != null && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.setVisibilityStatus(false);
        }
    }

    @JvmStatic
    public static final void LIZLLL(DataCenter dataCenter) {
        InterfaceC1669606Yx interfaceC1669606YxLJ;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        if (dataCenter == null) {
            return;
        }
        ReplayDataContext.Q.getClass();
        if (C1704406f9.LIZIZ(dataCenter) != null && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(dataCenter)) != null) {
            iReplayInnerProgressServiceProvideVSProgressService.pause();
        }
    }

    @JvmStatic
    public static final void LJ(DataCenter dataCenter) {
        InterfaceC1669606Yx interfaceC1669606YxLJ;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        if (dataCenter == null) {
            return;
        }
        ReplayDataContext.Q.getClass();
        if (C1704406f9.LIZIZ(dataCenter) != null && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(dataCenter)) != null) {
            iReplayInnerProgressServiceProvideVSProgressService.resume();
        }
    }

    @JvmStatic
    public static final boolean LIZJ(DataCenter dataCenter) {
        InterfaceC1669606Yx interfaceC1669606YxLJ;
        C06YM c06ymProvideVSPlayerViewControlService;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        if (dataCenter == null || (interfaceC1669606YxLJ = C1704906fE.LJ()) == null || (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(dataCenter)) == null || (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) == null || (interfaceC1162204ZtCl1 = c06ybProvideContext.cl1()) == null) {
            return false;
        }
        return interfaceC1162204ZtCl1.getValue().booleanValue();
    }
}

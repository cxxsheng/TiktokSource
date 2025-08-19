package X;

import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06fE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1704906fE {
    public static final C072I LIZIZ() {
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(C072I.class);
        Intrinsics.checkNotNull(objProvideService);
        return (C072I) objProvideService;
    }

    public static final InterfaceC1819206xf LIZJ() {
        return (InterfaceC1819206xf) VSScopeUtil.INSTANCE.provideService(InterfaceC1819206xf.class);
    }

    public static final InterfaceC1669606Yx LJ() {
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1669606Yx.class);
        Intrinsics.checkNotNull(objProvideService);
        return (InterfaceC1669606Yx) objProvideService;
    }

    public static final C070K LJFF() {
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(C070K.class);
        Intrinsics.checkNotNull(objProvideService);
        return (C070K) objProvideService;
    }

    public static final InterfaceC1876707Go LJI() {
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1876707Go.class);
        Intrinsics.checkNotNull(objProvideService);
        return (InterfaceC1876707Go) objProvideService;
    }

    public static final InterfaceC1815206x1 LJII() {
        return (InterfaceC1815206x1) VSScopeUtil.INSTANCE.provideService(InterfaceC1815206x1.class);
    }

    public static final InterfaceC1754706nG LJIIIIZZ() {
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1754706nG.class);
        Intrinsics.checkNotNull(objProvideService);
        return (InterfaceC1754706nG) objProvideService;
    }

    public static final InterfaceC1726106ie LIZ() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (replayFragmentScope != null) {
            ScopeManager.LIZ.getClass();
            return (InterfaceC1726106ie) ScopeManager.LJFF(replayFragmentScope, InterfaceC1726106ie.class);
        }
        return null;
    }

    public static final InterfaceC1818206xV LIZLLL() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (replayFragmentScope != null) {
            ScopeManager.LIZ.getClass();
            return (InterfaceC1818206xV) ScopeManager.LJFF(replayFragmentScope, InterfaceC1818206xV.class);
        }
        return null;
    }
}

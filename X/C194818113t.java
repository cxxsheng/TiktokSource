package X;

import Y.AObjectS175S0100000_38;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.UserCallbackType;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.userservice.api.IUserService;

/* renamed from: X.113t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194818113t implements InterfaceC194819113u {
    public final InterfaceC194819113u LIZ;

    @Override // X.InterfaceC194819113u
    public final User LIZ(String str) {
        return this.LIZ.LIZ(str);
    }

    @Override // X.InterfaceC194819113u
    public final void LIZIZ(User user, UserCallbackType userCallbackType) {
        this.LIZ.LIZIZ(user, userCallbackType);
    }

    public C194818113t(C08CQ c08cq, InterfaceC194819113u interfaceC194819113u) {
        this.LIZ = interfaceC194819113u;
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(c08cq, new AObjectS175S0100000_38(this, CameraPositionSearchWaitTime.DEFAULT));
        iUserService.LJIIZILJ(c08cq, new AObjectS175S0100000_38(this, 201));
        iUserService.LJIJI(c08cq, new AObjectS175S0100000_38(this, 202));
        iUserService.LJJIIJ(c08cq, new AObjectS175S0100000_38(this, 203));
        iUserService.LJJIZ(c08cq, new AObjectS175S0100000_38(this, 204));
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.interest.IInterestSquareTabFactory;
import com.ss.android.ugc.aweme.interest.model.InterestPageParam;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268951Dkg extends AbstractC2268961Dkh<C1231630i2w, IInterestSquareTabFactory> {
    public final InterestPageParam LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC1231600i2t
    public final String getProcessId() {
        return this.LJ;
    }

    @Override // X.InterfaceC1231600i2t
    public final String LIZJ() {
        return LJ(this.LIZLLL.getDefaultLandingTab()).LIZLLL;
    }

    public C2268951Dkg(InterestPageParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZLLL = param;
        User curUser = AccountProxyService.userService().getCurUser();
        String uid = (curUser == null || (uid = curUser.getUid()) == null) ? "" : uid;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String deviceId = DeviceRegisterManager.getDeviceId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uid);
        sb.append('_');
        sb.append(strValueOf);
        sb.append('_');
        sb.append(deviceId);
        this.LJ = StringBuilderCache.release(sb);
    }
}

package X;

import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZO, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XZO {
    public static boolean LJ;
    public final AbsFragment LIZ;
    public final C0XZP LIZIZ;
    public InterfaceC535510Ksc LIZJ;
    public C0XZQ LIZLLL;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0XZP] */
    public C0XZO(AbsFragment mainPageFragment) {
        Intrinsics.checkNotNullParameter(mainPageFragment, "mainPageFragment");
        this.LIZ = mainPageFragment;
        this.LIZIZ = new IAccountService.ILoginOrLogoutListener() { // from class: X.0XZP
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "ProfileLoginGuideManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                IHomeBottomTabAbility bottomTabAbility;
                InterfaceC2265571DfE bubbleManager;
                C13EV c13evLIZ;
                C13EV c13evLIZ2;
                if (z && i == 1) {
                    if (this.a.LIZ.isViewValid() && (c13evLIZ2 = C854870XYs.LIZ()) != null) {
                        c13evLIZ2.J10(false);
                    }
                    if (this.a.LIZ.isViewValid() && (c13evLIZ = C854870XYs.LIZ()) != null) {
                        c13evLIZ.qR0();
                    }
                    if (this.a.LIZ.isViewValid() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (bubbleManager = bottomTabAbility.getBubbleManager()) != null) {
                        bubbleManager.LIZ();
                    }
                }
                C0XZO.LJ = false;
            }
        };
    }
}

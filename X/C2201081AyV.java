package X;

import Y.AObserverS273S0100000_46;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.tetris.page.manager.ObserveManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201081AyV extends C1B6Z {
    public String b;

    @Override // X.C1B6Z
    public final void onResume() {
        LJJ();
    }

    @Override // X.C1B6Z
    public final void onCreate() {
        C2209221BRt c2209221BRtLIZ;
        ObserveManager observeManager;
        FragmentActivity fragmentActivityLIZIZ = LIZIZ();
        if (fragmentActivityLIZIZ != null && (c2209221BRtLIZ = C2209211BRs.LIZ(fragmentActivityLIZIZ)) != null && (observeManager = c2209221BRtLIZ.c) != null) {
            observeManager.LIZIZ(LJI(), new AObserverS273S0100000_46(this, 37));
        }
    }

    public final void LJJ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!Intrinsics.areEqual(curUserId, this.b)) {
            ((IAwemeJingxuanService) ServiceManager.get().getService(IAwemeJingxuanService.class)).LIZIZ();
            this.b = curUserId;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2201081AyV(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

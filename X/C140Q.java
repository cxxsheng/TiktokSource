package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140Q, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C140Q implements IUnwatchStateMachine<String>, IAccountService.ILoginOrLogoutListener {
    public static final C140Q b;
    public final /* synthetic */ C140V a;

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final void LIZ(LifecycleOwner lifecycleOwner, C140W<String> listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.LIZ(lifecycleOwner, listener);
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final void LIZJ(C140W<String> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.LIZJ(listener);
    }

    public final List<String> LIZLLL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.a.LJIIJ(uid);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "FollowingListGlobalUnwatchStatusMachine";
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public void onPlayEvent(IUnwatchStateMachine.WatchedScene scene, Aweme aweme) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a.onPlayEvent(scene, aweme);
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public void onPlayEvent(IUnwatchStateMachine.WatchedScene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a.onPlayEvent(scene, str);
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final Set<C19470910zo<String>> query(String str) {
        return this.a.query(str);
    }

    static {
        C140Q c140q = new C140Q();
        b = c140q;
        AccountService.LIZLLL().addLoginOrLogoutListener(c140q);
    }

    public C140Q() {
        IUnwatchStateMachine.K1.getClass();
        this.a = new C140V();
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final boolean LIZIZ(Object obj, String str) {
        return this.a.LIZIZ(obj, str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (!z) {
            return;
        }
        if (i != 2 && i != 3) {
            return;
        }
        this.a.LJI();
    }
}

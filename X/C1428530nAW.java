package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseObservableState;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428530nAW extends BaseObservableState<IBaseUser> {
    public DataCenter e;
    public final Lazy f;

    public C1428530nAW() {
        this(0);
    }

    @Override // X.AbstractC1428660nAj
    public final InterfaceC1428390nAI LJ() {
        return IStateObservingService.ObservableState.CurrentUser.LIZIZ;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseObservableState
    public final void LJIIIZ() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Disposable) value).dispose();
    }

    @Override // X.AbstractC1428660nAj
    public final Object LIZIZ() {
        Object obj;
        DataCenter dataCenter = this.e;
        if (dataCenter == null || (obj = dataCenter.get("data_user_in_room", (String) null)) == null) {
            IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
            if (!(currentUser instanceof User)) {
                return null;
            }
            return currentUser;
        }
        return obj;
    }

    public C1428530nAW(int i) {
        super(false);
        this.e = null;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 452));
    }
}

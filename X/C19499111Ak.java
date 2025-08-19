package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19499111Ak implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public AvatarPresenter d;
    public Activity e;
    public boolean f;
    public final String b = "personal_homepage";
    public final String c = "homepage_task_card";
    public final C19499011Aj g = new InterfaceC539680KzL() { // from class: X.11Aj
        @Override // X.InterfaceC539680KzL
        public final void onAvatarUploadFailed(Exception exc) {
            if (exc == null) {
                return;
            }
            C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f1101c1);
        }

        @Override // X.InterfaceC539680KzL
        public final void onChooseAvatarSuccess(String str) {
            AvatarPresenter avatarPresenter = this.a.d;
            if (avatarPresenter != null) {
                avatarPresenter.uploadAvatar();
            }
        }

        @Override // X.InterfaceC539680KzL
        public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
            if (avatarUri == null) {
                this.a.getClass();
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1101c1);
            } else {
                ((UserPresenter) this.a.j.getValue()).updateAvatar(avatarUri);
                ((C19498411Ad) this.a.h.getValue()).LIZ = avatarUri;
            }
        }
    };
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 753));
    public final C19498911Ai i = new C108Q() { // from class: X.11Ai
        @Override // X.C108Q
        public final /* synthetic */ void onAllUpdateFinish(boolean z) {
        }

        @Override // X.C108Q
        public final void onHitIllegalMsg(String str, boolean z) {
        }

        @Override // X.C108Q
        public final void onUserUpdateFailed(Exception exc, int i) {
            if (i == 4) {
                final C19499111Ak c19499111Ak = this.a;
                SingleObserver<String> singleObserver = new SingleObserver<String>() { // from class: X.11Ah
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        c19499111Ak.getClass();
                        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1170f7);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(String o) {
                        Intrinsics.checkNotNullParameter(o, "o");
                        C19498411Ad c19498411Ad = (C19498411Ad) c19499111Ak.h.getValue();
                        AvatarUri avatarUri = c19498411Ad.LIZ;
                        if (avatarUri != null) {
                            c19498411Ad.LIZIZ.onAvatarUploadSuccess(avatarUri);
                            c19498411Ad.LIZ = null;
                        }
                    }
                };
                Activity activity = c19499111Ak.e;
                if (exc != null && activity != null && !activity.isFinishing() && !TwiceVerifyManager.LIZIZ().LIZ(activity, exc, singleObserver)) {
                    this.a.getClass();
                    C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f1170f7);
                }
            }
        }

        @Override // X.C108Q
        public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
            if (i2 == 4) {
                UserProfileTaskManager.LJI();
            }
        }
    };
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 754));

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        AvatarPresenter avatarPresenter = this.d;
        if (avatarPresenter != null) {
            avatarPresenter.bindView(null);
        }
        ((UserPresenter) this.j.getValue()).bindView(null);
        this.e = null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11Aj] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.11Ai] */
    public C19499111Ak(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }
}
